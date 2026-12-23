CREATE TABLE if not exists public.site (
    id character varying(36) NOT NULL CONSTRAINT sites_pkey PRIMARY KEY,
    name character varying(255) NOT NULL,
    location_name character varying(255) NOT NULL,
    latitude double precision,
    longitude double precision
);

CREATE OR REPLACE FUNCTION public.notify_apex_site_replica_changes()
RETURNS TRIGGER AS $$
BEGIN
PERFORM pg_notify('site_changes','public.site or public.subnet Table Updated');
RETURN NULL;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS apex_site_changes_trigger ON public.site;


CREATE TRIGGER apex_site_changes_trigger
AFTER INSERT OR UPDATE OR DELETE ON public.site
FOR EACH ROW
EXECUTE FUNCTION public.notify_apex_site_replica_changes();


ALTER TABLE public.site ENABLE ALWAYS TRIGGER apex_site_changes_trigger;



=============================

@Component
public class PGNotificationListenerImpl implements PGNotificationListener {
    private static final Logger log = LoggerFactory.get(PGNotificationListenerImpl.class);

    @Autowired
    private ApexSubscriptionRepository apexSubscriptionRepository;

    @Autowired
    private SiteRepository siteRepository;
    @Autowired
    private SiteApiDelegateImpl siteApiDelegateImpl;

    private static final String CHANNEL="site_changes";
    @Override
    public void notification(int processId, String channelName, String payload) {
        log.info("Received notification: "+payload);
        try {
            if (CHANNEL.equalsIgnoreCase(channelName)) {
                long start = System.currentTimeMillis();
                List<Site> siteSyncList = apexSubscriptionRepository.getAllSites();

                Map<String, Site> siteMap = new HashMap<>();
                for (Site siteEntry : siteSyncList) {
                    String siteName = siteEntry.getName();
                    if (siteMap.containsKey(siteName)) {
                        Site site = siteMap.get(siteName);
                        List<PartialSiteSubnets> mergedSubnets = new ArrayList<>(site.getSubnets());
                        mergedSubnets.add(siteEntry.getSubnets().get(0));
                        site.setSubnets(mergedSubnets);
                    } else {
                        siteMap.put(siteName, siteEntry);
                    }
                }
                List<Site> siteList = new ArrayList<>(siteMap.values());
                boolean processed = processSites(siteList);
                if(processed) {
                    log.info("Site sync with Apex took " + (System.currentTimeMillis() - start) + " milliseconds");
                    return;
                }
                log.error("notification: processSites failed ");
            }
        } catch (Exception e) {
            log.error("Exception at PGNotificationListenerImpl while processing notification " + e);
        }
    }

    private boolean processSites(List<Site> siteList) {
        try{
        if (siteList != null && !siteList.isEmpty()) {
            siteApiDelegateImpl.internalUpdateSites(siteList, false);
        } else {
            List<SiteEntity> existingSites = siteRepository.findByDeleted(false);
            if (existingSites != null & !existingSites.isEmpty()) {
                List<Long> siteIdsToRemove = existingSites.stream().map(SiteEntity::getId).toList();
                siteApiDelegateImpl.removeSites(siteIdsToRemove);
            }
        }
        return true;
    }catch (Exception e){
            log.error("processSites: Exception while processing sites "+e);
            return false;
        }
    }

}

================================

@Repository
public class ApexSubscriptionRepository {
    private static final Logger log = LoggerFactory.get(ApexSubscriptionRepository.class);

    private static final int DEFAULT_POSTGRES_PORT = 5432;

    private static final String GET_ALL_REPLICA_SITES_QUERY = "  select site.id AS site_id, site.name,location_name," +
            "longitude,latitude, subnet.name AS subnet_name,address AS subnet,subnet.id AS subnet_id " +
            "from site full join subnet on site.id=subnet.site_id;";

    private final DataSource dataSource;
    private final JdbcTemplate jdbcTemplate;

    public ApexSubscriptionRepository(@Qualifier("secondaryDataSource") DataSource dataSource) {
        this.dataSource = dataSource;
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @PostConstruct
    public void init_replication_DB() {
        try (InputStream inputStream = getClass().getResourceAsStream("/apex_replication_script.sql");) {
            String sql = new String(Objects.requireNonNull(inputStream).readAllBytes());
            jdbcTemplate.execute(sql);
        } catch (Exception e) {
            log.info("Exception while initializing replication DB " + e);
        }
    }

    public void subscribeToApex(String dbname, String host, int port, String user, String password, String publication) {

        String SUBSCRIBE_QUERY = "CREATE SUBSCRIPTION apex_subscription CONNECTION 'dbname=:dbname host=:host port=:port" +
                " user=:user password=:password' PUBLICATION :publication";
        String query = SUBSCRIBE_QUERY.replace(":dbname", dbname).replace(":host", host)
                .replace(":port", String.valueOf(port == 0 ? DEFAULT_POSTGRES_PORT : port))
                .replace(":user", user).replace(":password", password)
                .replace(":publication", publication);
        try {
            execute(query);
        } catch (PSQLException e) {
            log.error("Unable to connect to Apex Host " + e);
            throw new BadRequestException(ErrorMessages.BAD_APEX_REQUEST);
        }
        try {
            unSubscribeToApex();
            execute("delete from public.subnet");
            execute("delete from public.site");
            execute(query);
        } catch (Exception e) {
            log.error("Exception while deleting site and subnet tables data " + e);
        }

    }

    public void unSubscribeToApex() {
        try {
            execute("DROP SUBSCRIPTION apex_subscription CASCADE");
        } catch (PSQLException e) {
            log.error("Failed to drop subscription apex_subscription " + e);
        }
    }

    public void execute(String query) throws PSQLException{
        jdbcTemplate.execute(query);
    }

    public List<Site> getAllSites() {
        return jdbcTemplate.query(GET_ALL_REPLICA_SITES_QUERY, new SiteRowMapper());
    }
===================================================

@Component
public class NotificationListener {
    private static final Logger log = LoggerFactory.get(NotificationListener.class);

    private static final String CHANNEL = "site_changes";
    @Autowired
    private PGConnection connection;
    @Autowired
    private PGNotificationListenerImpl listener;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() throws SQLException {
        connection.addNotificationListener(listener);
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("LISTEN "+CHANNEL);
        } catch (SQLException e) {
            log.error("Exception at NotificationListener while listening to Database notification " +
                    "from public.site, public.subnet tables " + e);
        }
    }

}
