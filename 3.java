import java.util.Scanner;



public class MidtermLabAct1 {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);



    System.out.print("Enter Employee Name: ");

    String empName = scanner.nextLine();

     

    System.out.print("Enter Department: ");

    String empDept = scanner.nextLine();

     

    System.out.print("Enter Rate per Hour: ");

    double ratePerHour = scanner.nextDouble();

     

    System.out.print("Enter Number of Hours Worked: ");

    int noHrsWorked = scanner.nextInt();



    double grossPay = ratePerHour * noHrsWorked;

    double sssDeduction = grossPay * 0.05;

    double taxDeduction = grossPay * 0.10;

    double pagIbigDeduction = 100;

    double philHealthDeduction = 150;

    double totalDeduction = sssDeduction + taxDeduction + pagIbigDeduction + philHealthDeduction;

    double netSalary = grossPay - totalDeduction;



    System.out.println("\nEmployee Name: " + empName);

    System.out.println("Department: " + empDept);

    System.out.println("Rate per Hour: " + ratePerHour);

    System.out.println("NHW: " + noHrsWorked);

    System.out.println("Gross Pay: " + grossPay);

    System.out.println("SSS: " + sssDeduction);

    System.out.println("W/Tax: " + taxDeduction);

    System.out.println("Pag-Ibig: " + pagIbigDeduction);

    System.out.println("PH: " + philHealthDeduction);

    System.out.println("\nEmployee Net Salary: " + netSalary);



    scanner.close();

  }

}