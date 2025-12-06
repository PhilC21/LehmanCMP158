/*
Phillip Casimir
CMP158
Project 01
*/

public class Faculty extends Employee {
    
    // ----- Fields -----
    private Course[] coursesTaught;
    private int numCoursesTaught; // controlled variable
    private boolean isTenured;

    // Constant: maximum number of courses a faculty has taught cannot exceed 100
    // static final int MAX_COURSES = 100;
 

    
    // ----- Constructors -----
    // Default: coursesTaught = [], numCoursesTaught = 0, isTenured = false
    public Faculty() {
        super();
        this.coursesTaught = new Course[100];
        this.numCoursesTaught = 0;
        this.isTenured = false;
    }

    // Overloaded: coursesTaught = [], numCoursesTaught = 0, this.isTenured = isTenured
    public Faculty(boolean isTenured) {
        this();
        this.isTenured = isTenured;
    }

    // Overloaded: deptName, isTenured
    public Faculty(String deptName, boolean isTenured) {
    	this(isTenured); // keep ID generation in Employee, array + counter here
    	setDeptName(deptName);
    }

    // Fully Overloaded
    public Faculty(String name, int birthYear, String deptName, boolean isTenured) {
        this(isTenured);
        setName(name);
        setBirthYear(birthYear);
        setDeptName(deptName);
    }

    // ----- Getters/Accessors -----
    public boolean isTenured() {
        return isTenured;
    }

    public int getNumCoursesTaught() {
        return numCoursesTaught;
    }

    // ----- Setters/Mutators -----
    public void setIsTenured(boolean isTenured) {
        this.isTenured = isTenured;
    }

    // ----- Add courses -----
    // appends course to the end of the existing array
    public void addCourseTaught(Course course) {
        if (course == null) {
        	return; // do nothing if null
        }
        
        if (numCoursesTaught < coursesTaught.length) {
            coursesTaught[numCoursesTaught++] = course;
        }
        // if full, silently ignore
    }

    // appends many courses to the end of the existing array
    public void addCoursesTaught(Course[] courses) {
        if (courses == null) {
        	return; // do nothing if null
        }
        
        for (Course c : courses) { //for (int i = 0; i < courses.length; i++)
            if (c == null) {
            	continue; // skip if entry is null
            }
            if (numCoursesTaught >= coursesTaught.length) {
            	break; // exit if max is reached
            }
            coursesTaught[numCoursesTaught++] = c; // add course into next open slot then increment numCoursesTaught
        }
    }

    // ----- Get by index -----
    // return null if invalid
    public Course getCourseTaught(int index) {
        if (index < 0 || index >= numCoursesTaught) {
            return null;
        }
        
        return coursesTaught[index];
    }

    // return "" if invalid; otherwise "dept-courseNum"
    public String getCourseTaughtAsString(int index) {
        Course c = getCourseTaught(index);
        if (c == null) {
        	return "";
        }
        
        return c.getCourseDept() + "-" + c.getCourseNum();
    }

    // comma-separated list of all courses taught; use getCourseTaughtAsString(int index) as a helper
    public String getAllCoursesTaughtAsString() {
        if (numCoursesTaught == 0) {
        	return "";
        }
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < numCoursesTaught; i++) {
            String s = getCourseTaughtAsString(i);
            if (!s.isEmpty()) {
                if (sb.length() > 0) {
                	sb.append(",");
                }
                sb.append(s);
            }
        }
        return sb.toString();
    }

    // ----- equals(Object) -----
    @Override
    public boolean equals(Object obj) {
        // first check Person/Employee fields
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof Faculty) {
            Faculty otherFaculty = (Faculty) obj;

            if (this.isTenured == otherFaculty.isTenured) {
                if (this.numCoursesTaught == otherFaculty.numCoursesTaught) {
                    // compare course-by-course up to numCoursesTaught
                    for (int i = 0; i < this.numCoursesTaught; i++) {
                        Course a = this.coursesTaught[i];
                        Course b = otherFaculty.coursesTaught[i];
                        if (a == null && b == null) {
                        	continue;
                        }
                        if (a == null || b == null) {
                        	return false;
                        }
                        if (!a.equals(b)) {
                        	return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    // ----- toString() -----
    @Override
    public String toString() {
        String tenureStat = isTenured ? "Is Tenured" : "Not Tenured";
        
        return String.format(
                "%s Faculty: %11s | Number of Courses Taught: %3d | Courses Taught: %s",
                super.toString(), tenureStat, numCoursesTaught, getAllCoursesTaughtAsString());
    }

    // ----- compareTo(Person p) -----
    // sort by numCoursesTaught for Faculty; otherwise fallback to Employee/Person
    @Override
    public int compareTo(Person p) {
        if (p instanceof Faculty) {
            Faculty other = (Faculty) p;
            return Integer.compare(this.numCoursesTaught, other.numCoursesTaught);
        }
        return super.compareTo(p);
    }
}

