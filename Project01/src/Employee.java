/*
Phillip Casimir
CMP158
Project 01
*/

public class Employee extends Person {

    // ----- Fields -----
    private String deptName;
    private static int numEmployees = 0;
    private int employeeID;

    // ----- Constructors -----
    // Default
    public Employee() {
        super();  // call parent default constructor
        this.deptName = "";
        this.employeeID = ++numEmployees; // generate (increment) employee ID
    }

    // Overloaded: deptName only
    public Employee(String deptName) {
        this();  // call to parent default constructor
        this.deptName = deptName;
    }
    
    // Fully overloaded
    public Employee(String name, int birthYear, String deptName) {
    	super(name, birthYear);
        this.deptName = deptName;
        this.employeeID = ++numEmployees;
    }

    // ----- Getter/Accessors -----
    public String getDeptName() {
        return deptName;
    }

    public static int getNumEmployees() {
        return numEmployees;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    // ----- Setters/Mutators -----
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    // ----- equals(Object) -----
    @Override
    public boolean equals(Object obj) {
        // check parent fields first
        if (!super.equals(obj)) {
            return false;
        }

        // check local fields if parent returns true
        if (obj instanceof Employee) {
            Employee otherEmployee = (Employee) obj;

            if (this.employeeID == otherEmployee.employeeID) {
                if (this.deptName.equalsIgnoreCase(otherEmployee.deptName)) {
                    return true;
                }
            }
        }
        return false;
    }

    // ----- toString() -----
    @Override
    public String toString() {
        return String.format("%s Employee: Department: %20s | Employee Number: %3d",
                super.toString(), deptName, employeeID);
    }

    // ----- compareTo (sort by employeeID) -----
    @Override
    public int compareTo(Person p) {
    	// if the other object is also an Employee, compare by employeeID
        if (p instanceof Employee) {
            Employee other = (Employee) p;
            return Integer.compare(this.employeeID, other.employeeID);
        }
        return super.compareTo(p); // fallback: birthYear
    }
}

