package finalAd;

public class ContractEmployee extends Employee {
    private int duration;           
    private double overallPayment;  

    public ContractEmployee(String employeeId, String fullName, String dateOfBirth, Gender gender,
                            String email, String phoneNumber, String hireDate, String jobTitle,
                            String departmentId, EmployeeStatus status,
                            String lastPromotionDate, String password,
                            int duration, double overallPayment) {
        super(employeeId, fullName, dateOfBirth, gender, email, phoneNumber,
              hireDate, jobTitle, departmentId, status, lastPromotionDate, password);
        this.duration = duration;
        this.overallPayment = overallPayment;
    }

    @Override
    public double calculateMonthlySalary() {
        return overallPayment / duration;
    }

    public int getDuration() { return duration; }
    public double getOverallPayment() { return overallPayment; }

    @Override
    public void saveToRepo(DataRepository repo) {
        repo.contractEmployees.add(this);
    }

}
