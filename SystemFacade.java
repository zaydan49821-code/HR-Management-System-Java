package finalAd;

public class SystemFacade {
    private DataRepository repo;
    private HRAction hrAction;
    private ManagerAction managerAction;
    private EmployeeAction employeeAction;

    public SystemFacade(FileStorage fs) {
        this.repo = new DataRepository(fs);
        this.hrAction = new HRAction(repo);
        this.managerAction = new ManagerAction(repo);
        this.employeeAction = new EmployeeAction(repo);
    }

    // HR methods
    public void createEmployee(Employee e) { hrAction.createEmployee(e); }
    public void updateEmployee(Employee e, String email, String phone, String jobTitle) {
        hrAction.updateEmployee(e, email, phone, jobTitle); 
    }

    public void processPayroll(String month, double bonus, double deduction, String processedDate) {
        hrAction.processPayroll(month, bonus, deduction, processedDate);
    }
    public void promoteEmployee(Employee e, String newTitle, String promoDate) { 
        hrAction.promoteEmployee(e, newTitle, promoDate); 
    }

    public void processPayrollForEmployee(String empId, String month, double bonus, double deduction, String processedDate) {
        hrAction.processPayrollForEmployee(empId, month, bonus, deduction, processedDate);
    }

    // Manager methods
    public void approveLeave(String leaveId, String managerId) { managerAction.approveLeave(leaveId, managerId); }
    public void rejectLeave(String leaveId, String managerId) { managerAction.rejectLeave(leaveId, managerId); }
    public void generateSalaryReport() { managerAction.generateSalaryReport(); }
    public void generateTaxSummary() { managerAction.generateTaxSummary(); }
    public void generatePayrollLogs() { managerAction.generatePayrollLogs(); }

    // Employee methods 
    public void requestLeave(String empId, LeaveType type, String start, String end) {
        employeeAction.requestLeave(empId, type, start, end);
    }
    public void viewPersonalData(Employee emp) { employeeAction.viewPersonalData(emp); }
    public void updatePersonalData(Employee emp, String email, String phone) {
        employeeAction.updatePersonalData(emp, email, phone);
    }

    public DataRepository getRepository() { return repo; }
}
