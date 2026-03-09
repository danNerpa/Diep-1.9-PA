/*
 * Name: Dan D.
 * Date: 3/4/2026
 * Assignment SDC230 Week 1 GP - Account Class
 * 
*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println();
        System.out.println("Dan - Week 1 PA Classes");

        //Create 2 Employee class objects (instances).
        Employee emp1 = new Employee("Xavier", "Whitehead", 1500);
        Employee emp2 = new Employee("Dan", "Seal", 870);

        //Print the name and salary information for each employee with a header line above the information.
        System.out.println();
        System.out.println("Employee Salaries");
        System.out.printf("%s's Salary: %.2f", emp1.getFirstName(), emp1.getSalary());
        System.out.printf("%n%s's Salary: %.2f", emp2.getFirstName(), emp2.getSalary());

        Scanner input = new Scanner(System.in);

        //Update the last name of one employee.
        System.out.printf("%n%nEnter %s's updated last name: ", emp1.getFirstName());
        String newLastName = input.nextLine();
        emp1.setLastName(newLastName);

        //Update the first name of the other employee.
        System.out.printf("Enter %s's updated first name: ", emp2.getFirstName());
        String newFirstName = input.nextLine();
        emp2.setFirstName(newFirstName);

        //Update the salary information of both employees.
        System.out.printf("%nEnter %s %s's updated salary: $", emp1.getFirstName(), emp1.getLastName());
        double salary = input.nextDouble();
        emp1.setSalary(salary);
        System.out.printf("Enter %s %s's updated salary: $", emp2.getFirstName(), emp2.getLastName());
        salary = input.nextDouble();
        emp2.setSalary(salary);

        //Print the updated employee information for each employee with a header line above the information.
        System.out.printf("%n%s %s's Salary: %.2f", emp1.getFirstName(), emp1.getLastName(), emp1.getSalary());
        System.out.printf("%n%s %s's Salary: %.2f", emp2.getFirstName(), emp2.getLastName(), emp2.getSalary());
    }
}
