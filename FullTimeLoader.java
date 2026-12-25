package finalAd;

public class FullTimeLoader extends AbstractFileLoader<FullTime> {
    @Override
    protected FullTime parseLine(String[] p) {
        try {
            if (p.length < 13) {
                System.out.println("it is not all the data (FullTime) " + String.join(", ", p));
                return null;
            }

            Gender gender = parseGender(p[3]);
            EmployeeStatus status = parseStatus(p[9]);


            int shift = (p.length == 14) ? 1 : 0;

            return new FullTime(
                p[0].trim(),   // employee_id
                p[1].trim(),   // full_name
                p[2].trim(),   // date_of_birth
                gender,
                p[4].trim(),   // email
                p[5].trim(),   // phone_number
                p[6].trim(),   // hire_date
                p[7].trim(),   // job_title
                p[8 + shift].trim(), // department_id
                status,
                p[10 + shift].trim(), // last_promotion_date
                p[11 + shift].trim(), // password
                Double.parseDouble(p[12 + shift].trim()) // salary_base
            );
        } catch (Exception e) {
            System.out.println("can't read the line (FullTime): " + String.join(", ", p));
            return null;
        }
    }

    private Gender parseGender(String g) {
        if (g == null) return Gender.MALE;
        g = g.trim().toLowerCase();
        if (g.startsWith("m")||g.startsWith("M")) return Gender.MALE;
        if (g.startsWith("f")||g.startsWith("F")) return Gender.FEMALE;
        return Gender.MALE;
    }
 
    private EmployeeStatus parseStatus(String s) {
        if (s == null) return EmployeeStatus.ACTIVE;
        s = s.trim().toLowerCase();
        switch (s) {
            case "active": return EmployeeStatus.ACTIVE;
            case "terminated": return EmployeeStatus.TERMINATED;
            case "on leave": return EmployeeStatus.ON_LEAVE;
            default: return EmployeeStatus.ACTIVE;
        }
    }
}
