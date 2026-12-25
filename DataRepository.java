package finalAd;

import java.util.List;
import java.util.ArrayList;

public class DataRepository implements IRepository {
    private FileStorage fs;

    public List<FullTime> fullTimeEmployees;
    public List<PartTime> partTimeEmployees;
    public List<ContractEmployee> contractEmployees;
    public List<Department> departments;
    public List<LeaveRequest> leaveRequests;
    public List<Payroll> payrolls;

    public DataRepository(FileStorage fs) {
        this.fs = fs;
        fullTimeEmployees   = fs.loadData(new FullTimeLoader(), "employees_full_time.txt");
        partTimeEmployees   = fs.loadData(new PartTimeLoader(), "employees_part_time.txt");
        contractEmployees   = fs.loadData(new ContractEmployeeLoader(), "employees_contract.txt");
        departments         = fs.loadData(new DepartmentLoader(), "departments.txt");
        leaveRequests       = fs.loadData(new LeaveRequestLoader(), "leaves.txt");
        payrolls            = fs.loadData(new PayrollLoader(), "payroll.txt");
    }

    @Override
    public Employee findEmployeeById(String id) {
        for (FullTime f : fullTimeEmployees) {
            if (f.getEmployeeId().equals(id)) return f;
        }
        for (PartTime p : partTimeEmployees) {
            if (p.getEmployeeId().equals(id)) return p;
        }
        for (ContractEmployee c : contractEmployees) {
            if (c.getEmployeeId().equals(id)) return c;
        }
        return null;
    }

    @Override
    public void createEmployee(Employee e) {
        if (findEmployeeById(e.getEmployeeId()) != null) {
            throw new IllegalArgumentException("Employee ID already exists: " + e.getEmployeeId());
        }
        if (e.getEmail() == null || !e.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        e.saveToRepo(this);
    }

    @Override
    public void updateEmployee(Employee e) {
        boolean updated = false;

        if (e instanceof FullTime) {
            for (int i = 0; i < fullTimeEmployees.size(); i++) {
                if (fullTimeEmployees.get(i).getEmployeeId().equals(e.getEmployeeId())) {
                    fullTimeEmployees.set(i, (FullTime) e);
                    fs.saveFullTimeEmployees(fullTimeEmployees); // ✅ حفظ
                    updated = true;
                    break;
                }
            }
        } else if (e instanceof PartTime) {
            for (int i = 0; i < partTimeEmployees.size(); i++) {
                if (partTimeEmployees.get(i).getEmployeeId().equals(e.getEmployeeId())) {
                    partTimeEmployees.set(i, (PartTime) e);
                    fs.savePartTimeEmployees(partTimeEmployees); // ✅ حفظ
                    updated = true;
                    break;
                }
            }
        } else if (e instanceof ContractEmployee) {
            for (int i = 0; i < contractEmployees.size(); i++) {
                if (contractEmployees.get(i).getEmployeeId().equals(e.getEmployeeId())) {
                    contractEmployees.set(i, (ContractEmployee) e);
                    fs.saveContractEmployees(contractEmployees); // ✅ حفظ
                    updated = true;
                    break;
                }
            }
        }

        if (!updated) {
            throw new IllegalArgumentException(" Employee not found: " + e.getEmployeeId());
        }
    }

    @Override
    public void updateLeaveRequest(LeaveRequest lr) {
        for (int i = 0; i < leaveRequests.size(); i++) {
            if (leaveRequests.get(i).getLeaveId().equals(lr.getLeaveId())) {
                leaveRequests.set(i, lr); 
                fs.saveLeaveRequests(leaveRequests); // ✅ حفظ بعد التعديل
                return;
            }
        }
        throw new IllegalArgumentException("Leave request not found: " + lr.getLeaveId());
    }

    @Override
    public void addLeaveRequest(LeaveRequest lr) {
        leaveRequests.add(lr);
        fs.saveLeaveRequests(leaveRequests); // ✅ حفظ
    }

    @Override
    public List<LeaveRequest> getLeaveRequests() {
        return leaveRequests;
    }

    @Override
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequests;
    }

    @Override
    public void addPayroll(Payroll p) {
        payrolls.add(p);
        fs.savePayrolls(payrolls); // ✅ حفظ
    }

    @Override
    public List<Payroll> getAllPayrolls() {
        return payrolls;
    }

    @Override
    public List<Department> getAllDepartments() {
        return departments;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> all = new ArrayList<>();
        all.addAll(fullTimeEmployees);
        all.addAll(partTimeEmployees);
        all.addAll(contractEmployees);
        return all;
    }
}
