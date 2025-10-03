class Employee {
    String name, designation, department;
    int salaryCode;
    double salary;

    Employee(String name, String designation, String department, int salaryCode, double salary) {// Constructor to initialize the employee's details
        this.name = name;// Initialize the employee's name
        this.designation = designation;// Initialize the employee's designation
        this.department = department;// Initialize the employee's department
        this.salaryCode = salaryCode;// Initialize the employee's salary code
        this.salary = salary;// Initialize the employee's salary
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Department: " + department);
        System.out.println("Salary Code: " + salaryCode);
        System.out.println("Salary: ₹" + salary);
    }
}

public class question39 {
    public static void main(String[] args) {
        Employee e = new Employee("Ayush", "Developer", "IT", 101, 65000000);
        e.display();
    }
}
