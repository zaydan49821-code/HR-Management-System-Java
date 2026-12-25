package finalAd;

import java.time.LocalDate;

public class HRAction {
    private IRepository repo;

    public HRAction(IRepository repo) {
        this.repo = repo;
    }

    //METHODS
    public void createEmployee(Employee e) {
        if (e == null) {
            throw new IllegalArgumentException("Employee cannot be null!");
        }
        repo.createEmployee(e);
        System.out.println("Employee " + e.getEmployeeId() + " created & saved.");
    }

    public void updateEmployee(Employee e, String email, String phone, String jobTitle) {
        Employee existing = repo.findEmployeeById(e.getEmployeeId());
        if (existing == null) {
            throw new IllegalArgumentException("Employee does not exist!");
        }
        existing.updateContactInfo(email, phone);
        existing.setJobTitle(jobTitle);
        repo.updateEmployee(existing);
        System.out.println("Employee " + existing.getEmployeeId() + " info updated.");
    }

    public void processPayrollForEmployee(String empId, String month, double bonus, double deduction,String processedDate) {
        Employee emp = repo.findEmployeeById(empId);
        if (emp == null) {
            throw new IllegalArgumentException("Employee not found!");
        }

        double base = emp.calculateMonthlySalary();
        double tax = base * 0.1;

        Payroll p = new Payroll(
                emp.getEmployeeId() + "-" + month,
                emp.getEmployeeId(),
                month,
                base,
                bonus,
                deduction,
                tax,
                processedDate 
        );


        repo.addPayroll(p);
        System.out.println("Payroll processed for " + emp.getFullName() +
                           " | Net: " + p.getNetSalary());
    }

    public void processPayroll(String month, double bonus, double deduction ,String processedDate) {
        for (Employee emp : repo.getAllEmployees()) {
            double base = emp.calculateMonthlySalary();
            double tax = base * 0.1;

            Payroll p = new Payroll(
                    emp.getEmployeeId() + "-" + month,
                    emp.getEmployeeId(),
                    month,
                    base,
                    bonus,
                    deduction,
                    tax,
                    processedDate 
            );
 
            repo.addPayroll(p);
            System.out.println("Payroll processed for " + emp.getFullName() +
                    " | Net: " + p.getNetSalary());
        } 
    }

    public void promoteEmployee(Employee e, String newTitle, String promotionDate) {
        Employee existing = repo.findEmployeeById(e.getEmployeeId());
        if (existing == null) {
            throw new IllegalArgumentException("Employee does not exist!");
        }
        existing.setJobTitle(newTitle);
        existing.setLastPromotionDate(promotionDate);
        repo.updateEmployee(existing);
        System.out.println("Employee " + existing.getEmployeeId() + " promoted to " + newTitle +
                           " on " + promotionDate);
    }

}
