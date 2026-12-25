package finalAd;

public class DepartmentLoader extends AbstractFileLoader<Department> {
    @Override
    protected Department parseLine(String[] p) {
        return new Department(
            p[0], // department_id
            p[1], // department_name
            p[2], // head_of_department_id
            Double.parseDouble(p[3]), // budget
            p[4]  // location
        );
    }
}
 