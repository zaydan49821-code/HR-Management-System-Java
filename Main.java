package finalAd;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File folder = new File("C:\\Users\\Home\\OneDrive\\Attachments\\dataset\\");
        if (folder.exists()) {
            System.out.println("Listing files inside dataset folder:");
            for (File f : folder.listFiles()) {
                System.out.println(" - " + f.getName());
            }
        } else {
            System.out.println("Folder not found!");
        }

        FileStorage fs = new FileStorage();
        SystemFacade system = new SystemFacade(fs);
        AuthService auth = new AuthService(system.getRepository());

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Password: ");
        String pw = sc.nextLine();

        Employee emp = auth.login(id, pw);
        if (emp == null) {
            System.out.println("Login failed!");
            return;
        }

        System.out.println("\nWelcome " + emp.getFullName() + " (" + emp.getJobTitle() + ")");

        // HR OFFICER 
        if (emp.getJobTitle().toLowerCase().contains("hr")) {
            while (true) {
                System.out.println("\n--- HR Officer Menu ---");
                System.out.println("1. Create Employee");
                System.out.println("2. Update Employee Info");
                System.out.println("3. Process Payroll");
                System.out.println("4. Promote Employee");
                System.out.println("0. Logout");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 0) break;

                switch (choice) {
                    case 1 -> {
                        System.out.print("Employee ID: ");
                        String eid = sc.nextLine();
                        System.out.print("Full Name: ");
                        String name = sc.nextLine();
                        System.out.print("Date of Birth (yyyy-mm-dd): ");
                        String dob = sc.nextLine();

                        System.out.println("Choose Gender (MALE/FEMALE): ");
                        Gender gender = Gender.valueOf(sc.nextLine().toUpperCase());

                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Phone Number: ");
                        String phone = sc.nextLine();
                        System.out.print("Hire Date (yyyy-mm-dd): ");
                        String hireDate = sc.nextLine();
                        System.out.print("Job Title: ");
                        String jobTitle = sc.nextLine();

                        System.out.print("Department ID: ");
                        String depId = sc.nextLine();

                        System.out.println("Choose Status (ACTIVE/ON_LEAVE/TERMINATED): ");
                        EmployeeStatus status = EmployeeStatus.valueOf(sc.nextLine().toUpperCase());

                        System.out.print("Last Promotion Date (yyyy-mm-dd): ");
                        String promoDate = sc.nextLine();
                        System.out.print("Password: ");
                        String pass = sc.nextLine();

                        System.out.println("Choose Employee Type (1=FullTime, 2=PartTime, 3=Contract): ");
                        int type = sc.nextInt();
                        sc.nextLine();

                        Employee newEmp = null;
                        if (type == 1) {
                            System.out.print("Base Salary: ");
                            double salary = sc.nextDouble();
                            sc.nextLine();
                            newEmp = new FullTime(eid, name, dob, gender, email, phone, hireDate,
                                    jobTitle, depId, status, promoDate, pass, salary);
                        } else if (type == 2) {
                            System.out.print("Working Hours/Month: ");
                            int hours = sc.nextInt();
                            System.out.print("Rate per Hour: ");
                            double rate = sc.nextDouble();
                            sc.nextLine();
                            newEmp = new PartTime(eid, name, dob, gender, email, phone, hireDate,
                                    jobTitle, depId, status, promoDate, pass, hours, rate);
                        } else if (type == 3) {
                            System.out.print("Contract Duration (months): ");
                            int duration = sc.nextInt();
                            System.out.print("Overall Payment: ");
                            double overall = sc.nextDouble();
                            sc.nextLine();
                            newEmp = new ContractEmployee(eid, name, dob, gender, email, phone, hireDate,
                                    jobTitle, depId, status, promoDate, pass, duration, overall);
                        }

                        if (newEmp != null) {
                            system.createEmployee(newEmp);
                            System.out.println("Employee created successfully!");
                        }
                    }
                    case 2 -> {
                        System.out.print("Enter Employee ID: ");
                        String eid = sc.nextLine();
                        Employee e = system.getRepository().findEmployeeById(eid);
                        if (e != null) {
                            System.out.print("New Email: ");
                            String email = sc.nextLine();
                            System.out.print("New Phone: ");
                            String phone = sc.nextLine();
                            System.out.print("New Job Title: ");
                            String job = sc.nextLine();
                            system.updateEmployee(e, email, phone, job);
                        } else {
                            System.out.println("Employee not found.");
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter Employee ID: ");
                        String eid = sc.nextLine();
                        System.out.print("Enter Month (e.g., Sep-2025): ");
                        String month = sc.nextLine();
                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();
                        System.out.print("Enter Deduction: "); 
                        double deduction = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Processed Date (yyyy-mm-dd): ");
                        String processedDate = sc.nextLine();
                        system.processPayrollForEmployee(eid, month, bonus, deduction, processedDate);
                    }
                    case 4 -> {
                        System.out.print("Enter Employee ID: ");
                        String eid = sc.nextLine();
                        Employee e = system.getRepository().findEmployeeById(eid);
                        if (e != null) {
                            System.out.print("New Job Title: ");
                            String job = sc.nextLine();
                            System.out.print("Promotion Date (yyyy-mm-dd): ");
                            String promoDate = sc.nextLine();
                            system.promoteEmployee(e, job, promoDate);
                        } else {
                            System.out.println("Employee not found.");
                        }
                    }
                }
            }
        }

        // ===================== MANAGER =====================
        else if (emp.getJobTitle().toLowerCase().contains("manager")) {
            while (true) {
                System.out.println("\n--- Manager Menu ---");
                System.out.println("1. Approve Leave");
                System.out.println("2. Reject Leave");
                System.out.println("3. Generate Salary Report");
                System.out.println("4. Generate Tax Summary");
                System.out.println("5. Generate Payroll Logs");
                System.out.println("0. Logout");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 0) break;

                switch (choice) {
                    case 1 -> {
                        System.out.print("Leave ID: ");
                        String lid = sc.nextLine();
                        system.approveLeave(lid, emp.getEmployeeId());
                    }
                    case 2 -> {
                        System.out.print("Leave ID: ");
                        String lid = sc.nextLine();
                        system.rejectLeave(lid, emp.getEmployeeId());
                    }
                    case 3 -> system.generateSalaryReport();
                    case 4 -> system.generateTaxSummary();
                    case 5 -> system.generatePayrollLogs();
                }
            }
        }

        // EMPLOYEE
        else {
            while (true) {
                System.out.println("\n--- Employee Menu ---");
                System.out.println("1. Request Leave");
                System.out.println("2. View Personal Data");
                System.out.println("3. Update Personal Data");
                System.out.println("0. Logout");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 0) break;

                switch (choice) {
                    case 1 -> {
                        System.out.println("Choose Leave Type (SICK, VACATION, MATERNITY, PATERNITY, UNPAID): ");
                        LeaveType type = LeaveType.valueOf(sc.nextLine().toUpperCase());
                        System.out.print("Start Date: ");
                        String start = sc.nextLine();
                        System.out.print("End Date: ");
                        String end = sc.nextLine();
                        system.requestLeave(emp.getEmployeeId(), type, start, end);
                    }
                    case 2 -> system.viewPersonalData(emp);
                    case 3 -> {
                        System.out.print("New Email: ");
                        String email = sc.nextLine();
                        System.out.print("New Phone: ");
                        String phone = sc.nextLine();
                        system.updatePersonalData(emp, email, phone);
                    }
                }
            }
        }

        System.out.println("\nLogged out...");
    }
}
