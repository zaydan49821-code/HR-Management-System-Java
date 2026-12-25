package finalAd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SystemIntegrationTest {
    private DataRepository repo;
    private HRAction hr;
    private ManagerAction manager;
    private EmployeeAction empAction;
    private Employee baseEmp;

    @BeforeEach
    void setUp() {
      
        repo = new DataRepository(new FileStorage()) {
            {
                this.fullTimeEmployees = new ArrayList<>();
                this.partTimeEmployees = new ArrayList<>();
                this.contractEmployees = new ArrayList<>();
                this.departments = new ArrayList<>();
                this.leaveRequests = new ArrayList<>();
                this.payrolls = new ArrayList<>();
            }
        };

        hr = new HRAction(repo);
        manager = new ManagerAction(repo);
        empAction = new EmployeeAction(repo);

       
        baseEmp = new FullTime(
                "BASE1", "Omar", "1995-05-05", Gender.MALE,
                "omar@test.com", "0790000000", "2020-01-01", "Developer",
                "D05", EmployeeStatus.ACTIVE, "2021-01-01", "1234", 1000
        );
        hr.createEmployee(baseEmp);
    }

    
    @Test
    void testCreateEmployeeValid() {
        Employee newEmp = new FullTime(
                "NEW1", "Ali", "1990-01-01", Gender.MALE,
                "ali@test.com", "0799999999", "2020-01-01", "Engineer",
                "D01", EmployeeStatus.ACTIVE, "2021-01-01", "abcd", 1200
        );
        hr.createEmployee(newEmp);

        Employee found = repo.findEmployeeById("NEW1");
        assertNotNull(found);
        assertEquals("Ali", found.getFullName());
    }

    @Test
    void testCreateEmployeeInvalidEmail() {
        Employee invalid = new FullTime(
                "BAD1", "Salem", "1992-02-02", Gender.MALE,
                "badEmail", "0777777777", "2020-01-01", "Analyst",
                "D01", EmployeeStatus.ACTIVE, "2021-01-01", "xyz", 1100
        );
        assertThrows(IllegalArgumentException.class, () -> hr.createEmployee(invalid));
    }

    
    @Test
    void testUpdateEmployeeContact() {
        hr.updateEmployee(baseEmp, "omar.new@test.com", "0777777777", "Senior Developer");
        Employee updated = repo.findEmployeeById("BASE1");

        assertEquals("omar.new@test.com", updated.getEmail());
        assertEquals("0777777777", updated.getPhoneNumber());
        assertEquals("Senior Developer", updated.getJobTitle());
    }

    // Payroll
    @Test
    void testPayrollWithBonus() {
        hr.processPayrollForEmployee("BASE1", "Jan-2025", 100, 0, "2025-01-31");
        Payroll p = repo.getAllPayrolls().get(0);

        assertEquals("BASE1-Jan-2025", p.getPayrollId());
        assertEquals(1000, p.getBaseSalary(), 0.01);
        assertEquals(100, p.getBonuses(), 0.01);
        assertEquals(1000 + 100 - p.getTaxWithheld(), p.getNetSalary(), 0.01);
    }

    @Test
    void testPayrollWithDeduction() {
        hr.processPayrollForEmployee("BASE1", "Feb-2025", 0, 50, "2025-02-28");
        Payroll p = repo.getAllPayrolls().get(0);

        assertEquals("BASE1-Feb-2025", p.getPayrollId());
        assertEquals(50, p.getDeductions(), 0.01);
        assertEquals(1000 - 50 - p.getTaxWithheld(), p.getNetSalary(), 0.01);
    }

   
    @Test
    void testApproveLeaveRequest() {
        empAction.requestLeave("BASE1", LeaveType.VACATION, "2025-09-01", "2025-09-05");
        LeaveRequest lr = repo.getAllLeaveRequests().get(0);

        manager.approveLeave(lr.getLeaveId(), "M01");
        assertEquals(ApprovalStatus.APPROVED, lr.getApprovalStatus());
    }

    @Test
    void testRejectLeaveRequest() {
        empAction.requestLeave("BASE1", LeaveType.SICK, "2025-09-01", "2025-09-05");
        LeaveRequest lr = repo.getAllLeaveRequests().get(0);

        manager.rejectLeave(lr.getLeaveId(), "M01");
        assertEquals(ApprovalStatus.REJECTED, lr.getApprovalStatus());
    }

   
    @Test
    void testSubmitValidLeave() {
        empAction.requestLeave("BASE1", LeaveType.SICK, "2025-09-10", "2025-09-12");
        List<LeaveRequest> leaves = repo.getAllLeaveRequests();

        assertEquals(1, leaves.size());
        assertEquals(ApprovalStatus.PENDING, leaves.get(0).getApprovalStatus());
    }

    @Test
    void testSubmitOverlappingLeave() {
        empAction.requestLeave("BASE1", LeaveType.VACATION, "2025-09-01", "2025-09-05");

        assertThrows(IllegalArgumentException.class, () ->
                empAction.requestLeave("BASE1", LeaveType.VACATION, "2025-09-04", "2025-09-06"));
    }
}
