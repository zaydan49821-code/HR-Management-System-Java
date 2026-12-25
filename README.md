# HR-Management-System-Java
Developed a role-based console application (HR Officer, Manager, Employee) with login authentication. Built payroll with tax withholding, manager-approved leave requests and reports, with JUnit unit and integration tests. Applied OOP and Factory, Facade, Repository and Template Method patterns to reduce code duplication.

# Employee Management System 

A Java-based Employee Management System built with Object-Oriented Programming (OOP) principles and design patterns. It manages employees (full-time, part-time, and contract), departments, leave requests, and payroll records, with tab-delimited text file persistence.

## Features

- **Employee Management:**
  - Models multiple employment types from an abstract `Employee` base class (`FullTime`, `PartTime`, and `ContractEmployee`).
  - Supports viewing and updating employee contact details (email and phone number).
- **Department Management:**
  - Stores and exposes department ID, name, department head ID, budget, and location.
- **Leave Requests:**
  - Submits leave requests (`requestLeave`) with employee validation, overlap checks against existing requests, generated IDs (`empId-startDate`), and an initial `PENDING` status.
- **Payroll Support:**
  - Defines a polymorphic `calculateMonthlySalary()` contract on `Employee` and exports payroll records.
- **File Persistence:**
  - Loads data through generic loaders and exports tab-separated (`.txt`) datasets for employees, departments, leaves, and payroll.

## Architecture & Design Patterns

All provided classes live under the `finalAd` package:

- **Inheritance & Polymorphism:** `FullTime` extends the abstract `Employee` class and implements `calculateMonthlySalary()` and `saveToRepo(DataRepository)`.
- **Factory Pattern:** `EmployeeFactory.createEmployee(type, params)` instantiates `FullTime`, `PartTime`, or `ContractEmployee` objects based on the requested type.
- **Repository Pattern:** `EmployeeAction` operates against an `IRepository` abstraction to decouple business actions from storage details.
- **Loader / Template Pattern:** `DepartmentLoader` and `FullTimeLoader` extend `AbstractFileLoader<T>` to parse records from input files.

## Project Structure

| File | Description |
| :--- | :--- |
| `Employee.java` | Abstract base class holding shared employee fields, getters/setters, contact updates, and abstract salary/persistence methods. |
| `FullTime.java` | Full-time employee subclass using `salaryBase` for monthly salary calculation. |
| `EmployeeFactory.java` | Factory creating `FullTime`, `PartTime`, and `ContractEmployee` instances from string parameters. |
| `EmployeeAction.java` | Handles leave request submission (with overlap validation), personal info display, and contact updates. |
| `Department.java` | Entity representing a department and its budget/location metadata. |
| `FileStorage.java` | Wraps loader invocation and writes tab-delimited `.txt` files for employees, departments, leaves, and payroll. |
| `DepartmentLoader.java` | Parses department records into `Department` instances. |
| `FullTimeLoader.java` | Parses full-time employee rows with error handling, gender/status normalization, and optional column-shift support. |
| `EmployeeStatus.java` | Enum defining `ACTIVE`, `ON_LEAVE`, and `TERMINATED` states. |
| `Gender.java` | Enum defining `MALE` and `FEMALE`. |

## Dataset Format

`FileStorage` exports tab-separated files under `basePath`:

- `employees_full_time.txt`: `employee_id`, `full_name`, `date_of_birth`, `gender`, `email`, `phone_number`, `hire_date`, `job_title`, `department_id`, `status`, `last_promotion_date`, `password`, `salary_base`
- `employees_part_time.txt`: Base employee columns plus `working_hours_per_month` and `rate_per_hour`
- `employees_contract.txt`: Base employee columns plus `duration` and `overall_payment`
- `departments.txt`: `department_id`, `department_name`, `head_of_department_id`, `budget`, `location`
- `leaves.txt`: `leave_id`, `employee_id`, `leave_type`, `start_date`, `end_date`, `approval_status`
- `payroll.txt`: `payroll_id`, `employee_id`, `month`, `base_salary`, `bonuses`, `deductions`, `tax_withheld`, `net_salary`, `processed_date`

## Prerequisites & Setup

1. Install a Java JDK and your preferred IDE or build tool.
2. Update `basePath` in `FileStorage.java` from the hardcoded Windows path to a portable or environment-specific path before sharing the repository.
3. Ensure supporting classes referenced by the package (`AbstractFileLoader`, `IRepository`, `DataRepository`, `PartTime`, `ContractEmployee`, `LeaveRequest`, `LeaveType`, `ApprovalStatus`, `Payroll`, and your entry-point class) are present in `finalAd`.
4. Compile and run your application entry point.

## Notes & Caveats

- `FullTimeLoader` defaults unrecognized gender values to `Gender.MALE` and unrecognized status values to `EmployeeStatus.ACTIVE`.
- `FileStorage` catches and prints exceptions inside its save methods rather than propagating them to callers.
