import java.util.Scanner;
enum Department{
	CSE, ISE, ECE, MECH
}
public class DepartmentDemo{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Available Departments: ");
System.out.println("CSE");
System.out.println("ISE");
System.out.println("ECE");
System.out.println("MECH");
System.out.println("Enter Department: ");
String input=sc.nextLine();
try{
	Department dept=Department.valueOf(input.toUpperCase());
	System.out.println("Selected Department: "+dept);
}
catch(IllegalArgumentException e){
System.out.println("Invalid Department!");
}
sc.close();
}
}
