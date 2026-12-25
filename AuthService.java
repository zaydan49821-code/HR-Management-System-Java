package finalAd;

public class AuthService {
	private IRepository repo;
    public AuthService(IRepository repo) {
        this.repo = repo;
    }

    public Employee login(String id, String password) {
        Employee emp = repo.findEmployeeById(id);
        if (emp != null && emp.getPassword().equals(password)) {
            return emp;
        }
        return null;
    }
} 
 
