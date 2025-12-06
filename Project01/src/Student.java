/*
Phillip Casimir
CMP158
Project 01
*/

public class Student extends Person {

    

    // ----- Fields -----
    private static int numStudents = 0;
    private int studentID; // generated
    private Course[] coursesTaken; // length 50
    private int numCoursesTaken; // controlled variable
    private boolean isGraduate;
    private String major; // default "undeclared"
  
    // Constant: maximum number of courses cannot exceed 50
    //private static final int MAX_COURSES = 50;

    // ----- Constructors -----
    // Default: coursesTaken = [], numCoursesTaken = 0, isGraduate = false
    public Student() {
        super(); // call parent Default Constructor
        this.studentID = ++numStudents; // generate (increment) student ID
        this.coursesTaken = new Course[50]; // max = constant
        this.numCoursesTaken = 0;
        this.isGraduate = false;
        this.major = "undeclared";
    }

    // Overloaded: isGraduate
    public Student(boolean isGraduate) {
        super();
        this.studentID = ++numStudents;
        this.coursesTaken = new Course[50];
        this.numCoursesTaken = 0;
        this.isGraduate = isGraduate;
        this.major = "undeclared";
    }

    // Overloaded: major, isGraduate
    public Student(String major, boolean isGraduate) {
        super();
        this.studentID = ++numStudents;
        this.coursesTaken = new Course[50];
        this.numCoursesTaken = 0;
        this.isGraduate = isGraduate;
        this.major = major;
    }
    
    // Fully Overloaded
    public Student(String name, int birthYear, String major, boolean isGraduate) {
        super(name, birthYear);
        this.studentID = ++numStudents;
        this.coursesTaken = new Course[50];
        this.numCoursesTaken = 0;
        this.isGraduate = isGraduate;
        this.major = major;
    }

    // ----- Getters/Accessors -----
    public boolean isGraduate() {
        return isGraduate;
    }

    public int getNumCoursesTaken() {
        return numCoursesTaken;
    }

    public static int getNumStudents() {
        return numStudents;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getMajor() {
        return major;
    }

    // ----- Setters/Mutators -----
    public void setIsGraduate(boolean isGraduate) {
        this.isGraduate = isGraduate;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // ----- Add courses -----
    // append course to the end of the existing array
    public void addCourseTaken(Course course) {
        if (course == null) {
            return; // do nothing if null
        }
        
        if (numCoursesTaken < coursesTaken.length) {
            coursesTaken[numCoursesTaken++] = course;
        }
        // if full, silently ignore
    }

    // append many courses to the end of the existing array
    public void addCoursesTaken(Course[] courses) {
        if (courses == null) {
        	return; // do nothing if null
        }
        
        for (Course c : courses) { //for (int i = 0; i < courses.length; i++)
            if (c == null) {
            	continue; // skip if entry is null
            }
            if (numCoursesTaken >= coursesTaken.length) {
            	break; // exit if max is reached
            }
            coursesTaken[numCoursesTaken++] = c; // add course into next open slot then increment numCoursesTaken
        }
    }

    // ----- Get by index -----
    // return null if invalid
    public Course getCourseTaken(int index) {
        if (index < 0 || index >= numCoursesTaken) {
            return null;
        }
        
        return coursesTaken[index];
    }

    // return "" if invalid; otherwise "courseDept-courseNum"
    public String getCourseTakenAsString(int index) {
        Course c = getCourseTaken(index);
        if (c == null) {
        	return "";
        }
        
        return c.getCourseDept() + "-" + c.getCourseNum();
    }

    // comma-separated list of all courses taken; use getCourseTakenAsString(int index) as a helper
    public String getAllCoursesTakenAsString() {
        if (numCoursesTaken == 0) {
        	return "";
        }
        
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < numCoursesTaken; i++) {
            String s = getCourseTakenAsString(i);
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
        // check parent fields first
        if (!super.equals(obj)) {
            return false;
        }

        if (obj instanceof Student) {
            Student otherStudent = (Student) obj;

            if (this.studentID == otherStudent.studentID) {
                if (this.isGraduate == otherStudent.isGraduate) {
                    if (this.major.equalsIgnoreCase(otherStudent.major)) {
                    	if (this.numCoursesTaken == otherStudent.numCoursesTaken) {
                        // compare course-by-course up to numCoursesTaken
                        for (int i = 0; i < this.numCoursesTaken; i++) {
                            Course a = this.coursesTaken[i];
                            Course b = otherStudent.coursesTaken[i];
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
            }
        }
        return false;
    }

    // ----- toString() -----
    @Override
    public String toString() {
        String level = isGraduate ? "Graduate" : "Undergraduate";
        // "<content of Person> Student: studentID: %04d | Major %20s | %14s | Number of Courses Taken: %3d | Courses Taken: %s"
        return String.format(
                "%s Student: studentID: %04d | Major %20s | %14s | Number of Courses Taken: %3d | Courses Taken: %s",
                super.toString(), studentID, major, level, numCoursesTaken, getAllCoursesTakenAsString()
        );
    }

    // ----- compareTo(Person p) -----
    // sort by total credits of courses taken; otherwise fallback to Person
    @Override
    public int compareTo(Person p) {
        if (p instanceof Student) {
            Student other = (Student) p;
            return Integer.compare(this.getTotalCredits(), other.getTotalCredits());
        }
        return super.compareTo(p);
    }

    // ----- Helpers -----
    private int getTotalCredits() {
        int total = 0;
        for (int i = 0; i < numCoursesTaken; i++) {
            total += coursesTaken[i].getNumCredits();
        }
        return total;
    }
    
}

