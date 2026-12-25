package finalAd;

public class PartTimeLoader extends AbstractFileLoader<PartTime> {
    @Override
    protected PartTime parseLine(String[] p) {
        try {
            if (p.length < 14) {
                System.out.println("the data was missing(PartTime) " + String.join(", ", p));
                return null;
            }


            int shift = (p.length == 15) ? 1 : 0;

            return new PartTime(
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
            System.out.println("Can't read the line  (PartTime): " + String.join(", ", p));
            return null;
        }
    }
}
