import com.fullTimeEmployee.fullTimeEmployee;
import com.partTimeEmployee.partTimeEmployee;
import com.payroll.payRoll;

public class Main {

	public static void main(String[] args) {
		payRoll pr = new payRoll();
		fullTimeEmployee emp1 = new fullTimeEmployee("Amol",1,80000);
		fullTimeEmployee emp2 = new fullTimeEmployee("Akash",2,40000);
		partTimeEmployee emp3 = new partTimeEmployee("Ansh",3,40,500);
		
		pr.addEmployee(emp1);
		pr.addEmployee(emp2);
		pr.addEmployee(emp3);
		System.out.println("Initial Employee Detail");
		pr.displayEmployee();
		System.out.println("Removing Employee");
		pr.removeEmployee(2);
		System.out.println("Remaining Employee Detail");
		pr.displayEmployee();
	}

}
