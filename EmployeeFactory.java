package finalAd;

public class EmployeeFactory {
    public static Employee createEmployee(String type, String... params) {
        switch (type) {
            case "FullTime":
                return new FullTime(
                        params[0],  // employee_id
                        params[1],  // full_name
                        params[2],  // date_of_birth
                        Gender.valueOf(params[3].toUpperCase()),  // gender
                        params[4],  // email
                        params[5],  // phone_number
                        params[6],  // hire_date
                        params[7],  // job_title
                        params[8],  // department_id
                        EmployeeStatus.valueOf(params[9].toUpperCase()), // status
                        params[10], // last_promotion_date
                        params[11], // password
                        Double.parseDouble(params[12]) // salary_base
                );

            case "PartTime":
                return new PartTime(
                        params[0],  // employee_id
                        params[1],  // full_name
                        params[2],  // date_of_birth
                        Gender.valueOf(params[3].toUpperCase()),  // gender
                        params[4],  // email
                        params[5],  // phone_number
                        params[6],  // hire_date
                        params[7],  // job_title
                        params[8],  // department_id
                        EmployeeStatus.valueOf(params[9].toUpperCase()), // status
                        params[10], // last_promotion_date
                        params[11], // password
                        Integer.parseInt(params[12]),  // working_hours_per_month
                        Double.parseDouble(params[13]) // rate_per_hour
                );

            case "Contract":
                return new ContractEmployee(
                        params[0],  // employee_id
                        params[1],  // full_name
                        params[2],  // date_of_birth
                        Gender.valueOf(params[3].toUpperCase()),  // gender
                        params[4],  // email
                        params[5],  // phone_number
                        params[6],  // hire_date
                        params[7],  // job_title
                        params[8],  // department_id
                        EmployeeStatus.valueOf(params[9].toUpperCase()), // status
                        params[10], // last_promotion_date
                        params[11], // password
                        Integer.parseInt(params[12]),  // duration
                        Double.parseDouble(params[13]) // overall_payment
                );

            default:
                throw new IllegalArgumentException("Unknown employee type: " + type);
        }
    }
}
