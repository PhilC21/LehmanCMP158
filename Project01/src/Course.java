/*
Phillip Casimir
CMP158
Project 01
*/

public class Course implements Comparable<Course> {
	
	// ----- Fields -----
	private boolean isGraduateCourse;
    private int courseNum;
    private String courseDept;
    private int numCredits;
    
    // ----- Fully Overloaded Constructor -----
    public Course(boolean isGraduateCourse, int courseNum, String courseDept, int numCredits) {
    	this.isGraduateCourse = isGraduateCourse;
    	this.courseNum = courseNum;
    	this.courseDept = courseDept;
        this.numCredits = numCredits;
    }
    
    // ----- Getters/Accessors -----
    public boolean isGraduateCourse() {
        return isGraduateCourse;
    }
    
    public int getCourseNum() {
        return courseNum;
    }
    
    public String getCourseDept() {
        return courseDept;
    }

    public int getNumCredits() {
        return numCredits;
    }

    public String getCourseName() {
    	/*example:
    	  return "GCSCI200" for a graduate CSCI 200
    	  return "UMATH301" for an undergrad MATH 301
    	*/
        return (isGraduateCourse ? "G" : "U") + courseDept + courseNum;
    }

	// ----- equals(Object) -----
    @Override
    public boolean equals(Object obj) {
        if (obj == null) { 
            return false;
        }
        if (this == obj) { 
            return true;
        }
        
        if (obj instanceof Course) {
            Course otherCourse = (Course) obj;

            if (this.courseNum == otherCourse.courseNum) {
                if (this.numCredits == otherCourse.numCredits) {
                    if (this.isGraduateCourse == otherCourse.isGraduateCourse) {
                        if (this.courseDept.equalsIgnoreCase(otherCourse.courseDept)) {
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
    	String level = isGraduateCourse ? "Graduate" : "Undergraduate";
    	return String.format("Course: %3s-%3d | Number of Credits: %02d | %s", 
        		courseDept, courseNum, numCredits, level);
    	//e.g. "Course: CSCI-200 | Number of Credits: 03 | Graduate"
    }
    
    // ----- compareTo ----- (sort strictly by courseNum)
    @Override
    public int compareTo(Course c) {
        return Integer.compare(this.courseNum, c.courseNum);
    }
}
