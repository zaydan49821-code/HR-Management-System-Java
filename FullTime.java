package finalAd;

public class FullTime extends Employee {
    private double salaryBase;

    public FullTime(String employeeId, String fullName, String dateOfBirth, Gender gender,
                    String email, String phoneNumber, String hireDate, String jobTitle,
                    String departmentId, EmployeeStatus status,
                    String lastPromotionDate, String password, double salaryBase) {
        super(employeeId, fullName, dateOfBirth, gender, email, phoneNumber,
              hireDate, jobTitle, departmentId, status, lastPromotionDate, password);
        this.salaryBase = salaryBase;
    }

    @Override
    public double calculateMonthlySalary() {
        return salaryBase;
    }

    public double getSalaryBase() { return salaryBase; }
    public void setSalaryBase(double salaryBase) { this.salaryBase = salaryBase; }
  
    @Override
    public void saveToRepo(DataRepository repo) {
        repo.fullTimeEmployees.add(this);
    }

}
