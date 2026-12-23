package com.kafka.wikimedialiveproducer;

import com.launchdarkly.eventsource.EventSource;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.URI;
import java.net.URL;

@SpringBootApplication
public class WikimediaLiveProducerApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(WikimediaLiveProducerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("sssssssssssssssssssssss---->");
		String url = "https://stream.wikimedia.org/v2/stream/recentchange";
		EventSource.Builder builder = new EventSource.Builder(new URL(url));

		EventSource e = builder.build();
		e.start();
	}
}
