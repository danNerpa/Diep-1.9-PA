public class Employee {
    //Class properties (instance variables)
    private String firstName;
    private String lastName;
    private double monthlySalary;

    //Constructor
    public Employee(String first_name, String last_name, double salary) {
        firstName = first_name;
        lastName = last_name;

        //Validates monthly salary if the providied salary is greater than or equal to 1000.
        if (salary >= 1000) {
            monthlySalary = salary;
        }
    }

    //setter and getter for first name and last name
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String first_name) {
        firstName = first_name;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String last_name) {
        lastName = last_name;
    }

    //getter and setter for monthly salary
    public double getSalary() {
        return monthlySalary;
    }

    public void setSalary(double salary) {
        monthlySalary = salary;
    }
}
