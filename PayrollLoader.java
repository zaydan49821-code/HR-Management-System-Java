package finalAd;

public class PayrollLoader extends AbstractFileLoader<Payroll> {
    @Override
    protected Payroll parseLine(String[] p) {
        try {
            return new Payroll(
                p[0],  // payrollId
                p[1],  // employeeId
                p[2],  // month
                Double.parseDouble(p[3]),
                Double.parseDouble(p[4]),
                Double.parseDouble(p[5]),
                Double.parseDouble(p[6]),
                p[7]   // processedDate
            );
        } catch (Exception e) {
            System.out.println("Can't read the line (Payroll): " + String.join(", ", p));
            return null;
        }
    }
}
