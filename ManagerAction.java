package finalAd;

import java.util.List;

public class ManagerAction {
    private IRepository repo;

    public ManagerAction(IRepository repo) {
        this.repo = repo;
    }

    public void approveLeave(String leaveId, String managerId) {
        LeaveRequest found = null;

        for (LeaveRequest lr : repo.getAllLeaveRequests()) {
            if (lr.getLeaveId().equals(leaveId)) {
                found = lr;
                break;
            }
        }

        if (found == null) {
        	System.out.println(" Leave ID not found! Try again...");
            return;        }

        found.setApprovalStatus(ApprovalStatus.APPROVED);
        repo.updateLeaveRequest(found);
    }

    public void rejectLeave(String leaveId, String managerId) {
        LeaveRequest found = null;

        for (LeaveRequest lr : repo.getAllLeaveRequests()) {
            if (lr.getLeaveId().equals(leaveId)) {
                found = lr;
                break;
            }
        }

        if (found == null) {
        	System.out.println("Leave ID not found! Try again...");
            return;        }

        found.setApprovalStatus(ApprovalStatus.REJECTED);
        repo.updateLeaveRequest(found);
    }



    public void generateSalaryReport() {
        if (repo.getAllDepartments().isEmpty()) {
            throw new IllegalArgumentException("No departments found!");
        }

        System.out.println("\n--- Department-wise Salary Report ---");

        for (Department d : repo.getAllDepartments()) {
            double total = 0.0;

            
            for (Employee e : repo.getAllEmployees()) {
                if (e.getDepartmentId().equals(d.getDepartmentId())) {
                    total += e.calculateMonthlySalary();
                }
            }

            System.out.println("Dept: " + d.getDepartmentName() + " | Total Salary: " + total);
        }
    }


    public void generateTaxSummary() {
        if (repo.getAllPayrolls().isEmpty()) {
            throw new IllegalArgumentException("No payrolls found!");
        }

        double totalTax = 0.0;

        
        for (Payroll p : repo.getAllPayrolls()) {
            totalTax += p.getTaxWithheld();
        }

        System.out.println("\n--- Tax Summary ---");
        System.out.println("Total Tax Withheld: " + totalTax);
    }


    public void generatePayrollLogs() {
        List<Payroll> payrolls = repo.getAllPayrolls();
        System.out.println("===== Payroll Logs =====");
        for (Payroll p : payrolls) {
            System.out.println(
                "Payroll ID: " + p.getPayrollId() +
                ", Employee ID: " + p.getEmployeeId() +
                ", Month: " + p.getMonth() +
                ", Base: " + p.getBaseSalary() +
                ", Bonus: " + p.getBonuses() +
                ", Deduction: " + p.getDeductions() +
                ", Tax: " + p.getTaxWithheld() +
                ", Net: " + p.getNetSalary()
            );
        }
        System.out.println("========================");
    }  

}
