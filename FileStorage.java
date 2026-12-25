package finalAd;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class FileStorage {
    private String basePath = "C:\\Users\\Home\\OneDrive\\Attachments\\dataset\\";

    
    public <T> List<T> loadData(AbstractFileLoader<T> loader, String fileName) {
        return loader.load(fileName);
    }

    // Save Methods
    public void saveFullTimeEmployees(List<FullTime> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "employees_full_time.txt"))) {
            pw.println("employee_id\tfull_name\tdate_of_birth\tgender\temail\tphone_number\thire_date\tjob_title\tdepartment_id\tstatus\tlast_promotion_date\tpassword\tsalary_base");
            for (FullTime f : list) {
                pw.println(f.getEmployeeId() + "\t" + f.getFullName() + "\t" + f.getDateOfBirth() + "\t"
                        + f.getGender().name() + "\t" + f.getEmail() + "\t" + f.getPhoneNumber() + "\t" + f.getHireDate() + "\t"
                        + f.getJobTitle() + "\t" + f.getDepartmentId() + "\t"
                        + f.getStatus().name() + "\t" + f.getLastPromotionDate() + "\t" + f.getPassword() + "\t"
                        + f.getSalaryBase());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void savePartTimeEmployees(List<PartTime> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "employees_part_time.txt"))) {
            pw.println("employee_id\tfull_name\tdate_of_birth\tgender\temail\tphone_number\thire_date\tjob_title\tdepartment_id\tstatus\tlast_promotion_date\tpassword\tworking_hours_per_month\trate_per_hour");
            for (PartTime p : list) {
                pw.println(p.getEmployeeId() + "\t" + p.getFullName() + "\t" + p.getDateOfBirth() + "\t"
                        + p.getGender().name() + "\t" + p.getEmail() + "\t" + p.getPhoneNumber() + "\t" + p.getHireDate() + "\t"
                        + p.getJobTitle() + "\t" + p.getDepartmentId() + "\t"
                        + p.getStatus().name() + "\t" + p.getLastPromotionDate() + "\t" + p.getPassword() + "\t"
                        + p.getWorkingHoursPerMonth() + "\t" + p.getRatePerHour());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void saveContractEmployees(List<ContractEmployee> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "employees_contract.txt"))) {
            pw.println("employee_id\tfull_name\tdate_of_birth\tgender\temail\tphone_number\thire_date\tjob_title\tdepartment_id\tstatus\tlast_promotion_date\tpassword\tduration\toverall_payment");
            for (ContractEmployee c : list) {
                pw.println(c.getEmployeeId() + "\t" + c.getFullName() + "\t" + c.getDateOfBirth() + "\t"
                        + c.getGender().name() + "\t" + c.getEmail() + "\t" + c.getPhoneNumber() + "\t" + c.getHireDate() + "\t"
                        + c.getJobTitle() + "\t" + c.getDepartmentId() + "\t"
                        + c.getStatus().name() + "\t" + c.getLastPromotionDate() + "\t" + c.getPassword() + "\t"
                        + c.getDuration() + "\t" + c.getOverallPayment());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void saveDepartments(List<Department> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "departments.txt"))) {
            pw.println("department_id\tdepartment_name\thead_of_department_id\tbudget\tlocation");
            for (Department d : list) {
                pw.println(d.getDepartmentId() + "\t" + d.getDepartmentName() + "\t"
                        + d.getHeadOfDepartmentId() + "\t" + d.getBudget() + "\t"
                        + d.getLocation());
            } 
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void saveLeaveRequests(List<LeaveRequest> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "leaves.txt"))) {
            pw.println("leave_id\temployee_id\tleave_type\tstart_date\tend_date\tapproval_status");
            for (LeaveRequest l : list) {
                pw.println(l.getLeaveId() + "\t" + l.getEmployeeId() + "\t"
                        + l.getLeaveType().name() + "\t" + l.getStartDate() + "\t"
                        + l.getEndDate() + "\t" + l.getApprovalStatus().name());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void savePayrolls(List<Payroll> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(basePath + "payroll.txt"))) {
            pw.println("payroll_id\temployee_id\tmonth\tbase_salary\tbonuses\tdeductions\ttax_withheld\tnet_salary\tprocessed_date");
            for (Payroll p : list) {
                pw.println(p.getPayrollId() + "\t" + p.getEmployeeId() + "\t" + p.getMonth() + "\t"
                        + p.getBaseSalary() + "\t" + p.getBonuses() + "\t"
                        + p.getDeductions() + "\t" + p.getTaxWithheld() + "\t"
                        + p.getNetSalary() + "\t" + p.getProcessedDate());
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
