package finalAd;

public class PartTime extends Employee {
    private int workingHoursPerMonth;
    private double ratePerHour;

    public PartTime(String employeeId, String fullName, String dateOfBirth, Gender gender,
                    String email, String phoneNumber, String hireDate, String jobTitle,
                    String departmentId, EmployeeStatus status,
                    String lastPromotionDate, String password,
                    int workingHoursPerMonth, double ratePerHour) {
        super(employeeId, fullName, dateOfBirth, gender, email, phoneNumber,
              hireDate, jobTitle, departmentId, status, lastPromotionDate, password);
        this.workingHoursPerMonth = workingHoursPerMonth;
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculateMonthlySalary() {
        return ratePerHour * workingHoursPerMonth;
    }

    public int getWorkingHoursPerMonth() { return workingHoursPerMonth; }
    public double getRatePerHour() { return ratePerHour; }
    public void setWorkingHoursPerMonth(int h) { this.workingHoursPerMonth = h; }
    public void setRatePerHour(double r) { this.ratePerHour = r; }
  
    @Override
    public void saveToRepo(DataRepository repo) {
        repo.partTimeEmployees.add(this);
    }

}
