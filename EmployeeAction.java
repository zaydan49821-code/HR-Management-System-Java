package finalAd;

public class EmployeeAction {
    private IRepository repo;

    public EmployeeAction(IRepository repo) {
        this.repo = repo;
    }

    public void requestLeave(String empId, LeaveType type, String start, String end) {
        Employee emp = repo.findEmployeeById(empId);
        if (emp == null) {
            throw new IllegalArgumentException("Employee not found for leave request!");
        }
 
        for (LeaveRequest existing : repo.getAllLeaveRequests()) {
            if (existing.getEmployeeId().equals(empId)) {
                if (!(end.compareTo(existing.getStartDate()) < 0 ||
                      start.compareTo(existing.getEndDate()) > 0)) {
                    throw new IllegalArgumentException("Leave overlaps with another request!");
                }
            }
        }

        String leaveId = empId + "-" + start;
        LeaveRequest lr = new LeaveRequest(
                leaveId,
                empId,
                type,
                start,
                end,
                ApprovalStatus.PENDING
        );
        repo.addLeaveRequest(lr);
    }

    public void viewPersonalData(Employee emp) {
        if (emp == null) {
            throw new IllegalArgumentException("Employee not found!");
        }
        System.out.println("Employee Info:");
        System.out.println("ID: " + emp.getEmployeeId());
        System.out.println("Name: " + emp.getFullName());
        System.out.println("Job Title: " + emp.getJobTitle());
        System.out.println("Department: " + emp.getDepartmentId());
        System.out.println("Status: " + emp.getStatus());
        System.out.println("Email: " + emp.getEmail());
        System.out.println("Phone: " + emp.getPhoneNumber());
    }

    public void updatePersonalData(Employee emp, String email, String phone) {
        if (emp == null) {
            throw new IllegalArgumentException("Employee not found!");
        }
        emp.updateContactInfo(email, phone);
        repo.updateEmployee(emp);
    }
}
