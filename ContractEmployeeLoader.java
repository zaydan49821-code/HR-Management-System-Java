package finalAd;

public class ContractEmployeeLoader extends AbstractFileLoader<ContractEmployee> {
    @Override
    protected ContractEmployee parseLine(String[] p) {
        try {
            if (p.length < 13) {
                System.out.println("the data was missin (Contract) " + String.join(", ", p));
                return null;
            }

            int shift = (p.length == 15) ? 1 : 0;

            return new ContractEmployee(
                p[0],
                p[1],
                p[2],
                Gender.valueOf(p[3].toUpperCase()),
                p[4],
                p[5],
                p[6],
                p[7],
                p[8 + shift],
                EmployeeStatus.valueOf(p[9 + shift].toUpperCase().replace(" ", "_")),
                p[10 + shift],
                p[11 + shift],
                Integer.parseInt(p[12 + shift]),
                Double.parseDouble(p[13 + shift])
            );
        } catch (Exception e) {
            System.out.println("Can't read the line (Contract): " + String.join(", ", p));
            return null;
        }
    }
}
