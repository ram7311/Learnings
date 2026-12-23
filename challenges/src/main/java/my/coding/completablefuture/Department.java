package my.coding.completablefuture;

public class Department {
    private int deptId;
    private String deptName;
    private int deptStrength;

    // Constructor
    public Department(int deptId, String deptName, int deptStrength) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.deptStrength = deptStrength;
    }

    // Getters and Setters
    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public int getDeptStrength() {
        return deptStrength;
    }

    public void setDeptStrength(int deptStrength) {
        this.deptStrength = deptStrength;
    }

    @Override
    public String toString() {
        return "Department{deptId=" + deptId + ", deptName='" + deptName + "', deptStrength=" + deptStrength + "}";
    }
}
