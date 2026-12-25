package finalAd;

public class Department {
    private String departmentId;
    private String departmentName;
    private String headOfDepartmentId; 
    private double budget;             
    private String location;

    public Department(String departmentId, String departmentName,
                      String headOfDepartmentId, double budget, String location) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.headOfDepartmentId = headOfDepartmentId;
        this.budget = budget;
        this.location = location;
    } 

    public String getDepartmentId() { return departmentId; }
    public String getDepartmentName() { return departmentName; }
    public String getHeadOfDepartmentId() { return headOfDepartmentId; }
    public double getBudget() { return budget; }
    public String getLocation() { return location; }
}
