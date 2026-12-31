// Q] Complete the definition of the given class by defining appropriate constructors and 
//    member functions such that it is in coherence with the given main method and produce the required output.
import java.util.Scanner;

class Employee{
	    String ename;
	    String eid;
	    String edept;
	    
	    public Employee(){
		        ename = "guest";
				edept = "";
				eid = "";
	    }
//Define the required methods
		public Employee(String name, String id, String dept){
			this.ename = name;
			this.eid = id;
			this.edept = dept;
		}

		public void copyDept(Employee obj){
			edept = obj.edept;
		}

		public void copyId(Employee obj){
			eid = obj.eid;
		}

		public void displayDetails(){
			System.out.println("Employee name:- " + ename);
			System.out.println("Employee id:- " + eid);
			System.out.println("Employee department:- " + edept);
		}
}
public class FClass 
{
	    public static void main(String args[]) 
	    {
		        Scanner sc = new Scanner(System.in);
		        Employee e1 = new Employee();
		
		        //Enter name of the employee
				System.out.println("Enter the name of the employee: ");
		        String name = sc.nextLine();
		
		        //Enter id of the employee
				System.out.println("Enter the id of the employee: ");
		        String id = sc.nextLine();
		
		        //Enter department of the employee
				System.out.println("Enter the department name of the employee: ");
		        String dept = sc.nextLine();
		
		        Employee e2 = new Employee(name,id,dept);
		
		        e1.copyDept(e2); 
		        //Copies the department name of e2 into e1's department name.

				// e1.copyId(e2);
		
		        e1.displayDetails();
				e2.displayDetails();

				sc.close();
	    }
}