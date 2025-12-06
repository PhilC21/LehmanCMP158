/*
Phillip Casimir
CMP158
Project 01
*/

public class GeneralStaff extends Employee {

    // ----- Field -----
    private String duty;

    // ----- Constructors -----
    // Default: duty = ""
    public GeneralStaff() {
        super();
        this.duty = "";
    }

    // Overloaded: duty only
    public GeneralStaff(String duty) {
        super();
        this.duty = duty;
    }

    // Overloaded: deptName, duty
    public GeneralStaff(String deptName, String duty) {
        super();
        setDeptName(deptName);
        this.duty = duty;
    }

    // Fully overloaded
    public GeneralStaff(String name, int birthYear, String deptName, String duty) {
        super(name, birthYear, deptName);
        this.duty = duty;
    }

    // ----- Getter/Accessors -----
    public String getDuty() {
        return duty;
    }

    // ----- equals(Object) -----
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof GeneralStaff) {
            GeneralStaff otherGS = (GeneralStaff) obj;

            if (this.duty.equalsIgnoreCase(otherGS.duty)) {
                return true;
            }
        }
        return false;
    }

    // ----- toString() -----
    @Override
    public String toString() {
        // "<content of Employee> GeneralStaff: Duty: %10s"
        return String.format("%s GeneralStaff: Duty: %10s",
                super.toString(), duty);
    }

}
