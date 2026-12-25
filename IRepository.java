package finalAd;

import java.util.List;

public interface IRepository {
    //Employee
    Employee findEmployeeById(String id);
    void createEmployee(Employee e);
    void updateEmployee(Employee e);
    List<Employee> getAllEmployees();

    //Department
    List<Department> getAllDepartments();

    //Leave Request
    void addLeaveRequest(LeaveRequest lr);
    List<LeaveRequest> getLeaveRequests();   
    List<LeaveRequest> getAllLeaveRequests();  

    //Payroll
    void addPayroll(Payroll p);
    List<Payroll> getAllPayrolls();
    void updateLeaveRequest(LeaveRequest lr);

}
