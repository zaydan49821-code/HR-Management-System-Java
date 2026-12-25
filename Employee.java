package finalAd;

public abstract class Employee {
    protected String employeeId;
    protected String fullName;
    protected String dateOfBirth;
    protected Gender gender;                // Enum
    protected String email;
    protected String phoneNumber;
    protected String hireDate;
    protected String jobTitle;
    protected String departmentId;
    protected EmployeeStatus status;        // Enum
    protected String lastPromotionDate;
    protected String password;

    public Employee(String employeeId, String fullName, String dateOfBirth, Gender gender,
                    String email, String phoneNumber, String hireDate, String jobTitle,
                    String departmentId, EmployeeStatus status,
                    String lastPromotionDate, String password) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.hireDate = hireDate;
        this.jobTitle = jobTitle;
        this.departmentId = departmentId;
        this.status = status;
        this.lastPromotionDate = lastPromotionDate;
        this.password = password;
    }

    public abstract double calculateMonthlySalary();

    // Getters 
    public String getEmployeeId() { return employeeId; }
    public String getFullName() { return fullName; }
    public String getDateOfBirth() { return dateOfBirth; }
    public Gender getGender() { return gender; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getHireDate() { return hireDate; }
    public String getJobTitle() { return jobTitle; }
    public String getDepartmentId() { return departmentId; }
    public EmployeeStatus getStatus() { return status; }
    public String getLastPromotionDate() { return lastPromotionDate; }
    public String getPassword() { return password; }

    //  Setters 
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public void setStatus(EmployeeStatus status) { this.status = status; }
    public void setLastPromotionDate(String lastPromotionDate) { this.lastPromotionDate = lastPromotionDate; }

    public void updateContactInfo(String email, String phone) {
        this.email = email;
        this.phoneNumber = phone;
    }
    public abstract void saveToRepo(DataRepository repo);

}
