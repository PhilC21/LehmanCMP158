/*
Phillip Casimir
CMP158
Project 01
*/

import java.io.*;
import java.util.*;

public class Driver_SchoolDB {

    static ArrayList<Course> allCourses = new ArrayList<>();
    static ArrayList<Person> allPersons = new ArrayList<>();
    static ArrayList<Employee> allEmployees = new ArrayList<>();
    static ArrayList<GeneralStaff> allGeneralStaff = new ArrayList<>();
    static ArrayList<Faculty> allFaculty = new ArrayList<>();
    static ArrayList<Student> allStudents = new ArrayList<>();

    public static void main(String[] args) {

        String inputPath = "SchoolDB_Initial.txt";
        String outputPath = "SchoolDB_Updated.txt";

        printFileToConsoleRaw(inputPath);

        readFileMakeObjects(inputPath);

        String report = buildFancyOutput();
        System.out.println(report);

//        Scanner keyboard = new Scanner(System.in);
//        int num, idx;
//
//        pause(keyboard);
//
//        // Display all Courses
//        for (Course course : allCourses) {
//            System.out.println(course);
//        }
//
//        pause(keyboard);
//
//        // -------- Creating and Storing Objects --------
//        // Create and store 3 Course objects
//        makeCourseObject("true,205,MAT,4");
//        makeCourseObject("false,210,CSC,3");
//        makeCourseObject("true,495,CIS,4");
//        for (Course course : allCourses) {
//            System.out.println(course);
//        }
//
//        pause(keyboard);
//
//        // Display all Faculty
//        for (Faculty faculty : allFaculty) {
//            System.out.println(faculty);
//        }
//
//        pause(keyboard);
//
//        // create and store 3 Faculty objects
//        makeFacultyObject("true");
//        makeFacultyObject("Computer Science,false");
//        makeFacultyObject("Paul Walker, 1973, Math, true");
//        for (Faculty faculty : allFaculty) {
//            System.out.println(faculty);
//        }
//
//        pause(keyboard);
//
//        // create and store 3 GeneralStaff objects
//        makeGeneralStaffObject("Guard");
//        makeGeneralStaffObject("Security,Inspection");
//        makeGeneralStaffObject("Gary Oak, 1990, Sanitation, Cleaning");
//        System.out.println("Created 3 General Staff");
//
//        pause(keyboard);
//
//        for (Student student : allStudents) {
//            System.out.println(student);
//        }
//
//        pause(keyboard);
//
//        // create and store 3 Student objects
//        makeStudentObject("Phillip Casimir, 1992, CIS, false");
//        makeStudentObject("Harleen Quinzel, 1990, PSY, true");
//        makeStudentObject("Wade Wilson, 1995, PHY, true");
//        for (Student student : allStudents) {
//            System.out.println(student);
//        }
//
//        pause(keyboard);
//
//        // -------- Add courses to a Faculty/Student --------
//        // Display all courses with corresponding indexes
//        for (int i = 0; i < allCourses.size(); i++) {
//            System.out.println("[" + i + "] " + allCourses.get(i));
//        }
//
//        System.out.print("\nEnter a Course index: ");
//        idx = keyboard.nextInt();
//        Course c1 = allCourses.get(idx);
//        System.out.println("c1: " + c1.toString());
//
//        System.out.print("\nEnter a Course index: ");
//        idx = keyboard.nextInt();
//        Course c2 = allCourses.get(idx);
//        System.out.println("c2: " + c2.toString());
//
//        pause(keyboard);
//
//        // Display all faculty with corresponding indexes
//        for (int i = 0; i < allFaculty.size(); i++) {
//            System.out.println("[" + i + "] " + allFaculty.get(i));
//        }
//
//        System.out.print("\nEnter a Faculty index: ");
//        idx = keyboard.nextInt();
//        Faculty f1 = allFaculty.get(idx);
//        System.out.println(f1.getName() + " has taught: " + f1.getAllCoursesTaughtAsString());
//
//        pause(keyboard);
//
//        f1.addCourseTaught(c1);
//        f1.addCourseTaught(c2);
//        System.out.println(f1.getName() + " has taught: " + f1.getAllCoursesTaughtAsString());
//
//        pause(keyboard);
//
//        for (int i = 0; i < allCourses.size(); i++) {
//            System.out.println("[" + i + "] " + allCourses.get(i));
//        }
//
//        System.out.print("\nHow many courses to bundle?: ");
//        num = keyboard.nextInt();
//        Course[] bundle = new Course[num];
//        for (int i = 0; i < num; i++) {
//            System.out.print("Enter Course index to add to bundle: ");
//            idx = keyboard.nextInt();
//            bundle[i] = allCourses.get(idx);
//        }
//
//        for (int i = 0; i < allStudents.size(); i++) {
//            System.out.println("[" + i + "] " + allStudents.get(i));
//        }
//
//        System.out.println("\nEnter a Student index: ");
//        idx = keyboard.nextInt();
//        Student s1 = allStudents.get(idx);
//        System.out.println(s1.getName() + " has taken: " + s1.getAllCoursesTakenAsString());
//
//        pause(keyboard);
//
//        s1.addCoursesTaken(bundle);
//        System.out.println(s1.getName() + " has taken: " + s1.getAllCoursesTakenAsString());
//
//        pause(keyboard);
//
//        // -------- Get Course by index (Faculty/Student) --------
//        // Faculty
//        int fMax = f1.getNumCoursesTaught();
//        String fVal;
//        System.out.println(f1.getName() + " -> No. of Courses taught: " + fMax);
//        do {
//            System.out.print("Enter an index between 0 and " + (fMax-1) + ": ");
//            idx = keyboard.nextInt();
//            if (idx < 0 || idx >= fMax) {
//                System.out.println("Invalid index.Try again");
//                fVal = f1.getCourseTaughtAsString(idx);
//                System.out.println(f1.getName() + " -> Course at index [" + idx + "]: " + fVal);
//            }
//        } while (idx < 0 || idx >= fMax);
//        System.out.println("Valid index");
//        fVal = f1.getCourseTaughtAsString(idx);
//        System.out.println(f1.getName() + " -> Course at index [" + idx + "]: " + fVal);
//
//        pause(keyboard);
//
//        // Student
//        int sMax = s1.getNumCoursesTaken();
//        String sVal;
//        System.out.println(s1.getName() + " -> No. of Courses taken: " + sMax);
//        do {
//            System.out.print("Enter an index between 0 and " + (sMax-1) + ": ");
//            idx = keyboard.nextInt();
//            if (idx < 0 || idx >= sMax) {
//                System.out.println("Invalid index. Try again.");
//                sVal = s1.getCourseTakenAsString(idx);
//                System.out.println(s1.getName() + " -> Course at index [" + idx + "]: " + sVal);
//            }
//        } while (idx < 0 || idx >= sMax);
//        System.out.println("Valid index");
//        sVal = s1.getCourseTakenAsString(idx);
//        System.out.println(s1.getName() + " -> Course at index [" + idx + "]: " + sVal);
//
//        pause(keyboard);
//
//        // -------- Do they teach it? --------
//        for (int i = 0; i < allFaculty.size(); i++) {
//            System.out.println("[" + i + "] " + allFaculty.get(i));
//        }
//        System.out.print("Enter a Faculty index: ");
//        idx = keyboard.nextInt();
//        Faculty f2 = allFaculty.get(idx);
//
//        for (int i = 0; i < allCourses.size(); i++) {
//            System.out.println("[" + i + "] " + allCourses.get(i));
//        }
//        System.out.print("Enter a Course index: ");
//        idx = keyboard.nextInt();
//        Course cComp = allCourses.get(idx);
//
//        System.out.println("Does " + f2.getName() + " teach " + cComp.getCourseName() + "?");
//
//        pause(keyboard);
//
//        boolean teaches = false;
//        fMax = f2.getNumCoursesTaught();
//        for (int i = 0; i < fMax; i++) {
//            Course tempC = f2.getCourseTaught(i);
//            if (cComp.equals(tempC)) {
//                teaches = true;
//                break;
//            };
//        }
//
//        System.out.println(teaches ? "YES" : "NO");
//
//        pause(keyboard);
//
//        // -------- Which Faculty teaches the most/least --------
//        Faculty fMost = allFaculty.get(0);
//        Faculty fLeast = allFaculty.get(0);
//
//        for (int i = 1; i < allFaculty.size(); i++) {
//            Faculty faculty = allFaculty.get(i);
//            if (faculty.compareTo(fMost) > 0) {
//                fMost = faculty;
//            }
//            if (faculty.compareTo(fLeast) < 0) {
//                fLeast = faculty;
//            }
//        }
//
//        System.out.println(fMost.getName() + " (ID#: " + fMost.getEmployeeID() + ") teaches the most. -> " + fMost.getNumCoursesTaught());
//        System.out.println(fLeast.getName() + " (ID#: " + fLeast.getEmployeeID() + ") teaches the least. -> " + fLeast.getNumCoursesTaught());
//
//        pause(keyboard);
//
//        // -------- Max/Min Course --------
//        Course maxCourse = allCourses.get(0);
//        Course minCourse = allCourses.get(0);
//
//        for (int i = 1; i < allCourses.size(); i++) {
//            Course course = allCourses.get(i);
//            if (course.compareTo(maxCourse) > 0) {
//                maxCourse = course;
//            }
//            if (course.compareTo(minCourse) < 0) {
//                minCourse = course;
//            }
//        }
//
//        System.out.println("Maximum Course -> " + maxCourse.getCourseName());
//        System.out.println("Minimum Course -> " + minCourse.getCourseName());
//
//        pause(keyboard);
//
//        // -------- Student with most/least credits --------
//        Student sMost = allStudents.get(0);
//        Student sLeast = allStudents.get(0);
//
//        for (int i = 1; i < allStudents.size(); i++) {
//            Student student = allStudents.get(i);
//            if (student.compareTo(sMost) > 0) {
//                sMost = student;
//            }
//            if (student.compareTo(sLeast) < 0) {
//                sLeast = student;
//            }
//        }
//
//        System.out.println("Most Credits -> " + sMost.getName() + " | ID#: " + sMost.getStudentID());
//        System.out.println("Most Credits -> " + sLeast.getName() + " | ID#: " + sLeast.getStudentID());
//
//        pause(keyboard);
//
//        report = buildFancyOutput();
//        System.out.println(report);
//
//        pause(keyboard);
//
//        writeToFile(outputPath);
//
//        keyboard.close();
    }

    // Write to file
    private static void writeToFile(String path) {
        PrintWriter outStream = null;
        try {
            System.out.println("Preparing file -> " + path);
            outStream = new PrintWriter(path);
            System.out.println("Writing fancy output to file -> " + path);
            outStream.println(buildFancyOutput());
        } catch (Exception e){
            System.out.println("Unable to write to file -> " + path);
        } finally {
            if (outStream != null) {
                outStream.close();
            }
            System.out.println("Done attempting to write to file -> " + path);
        }
    }

    // Read from file and print raw content
    private static void printFileToConsoleRaw(String path) {
        Scanner inStream = null;
        try {
            inStream = new Scanner(new File(path));
            while (inStream.hasNextLine()) {
                System.out.println(inStream.nextLine());
            }
        } catch(FileNotFoundException e) {
            System.out.println("Error: File not found -> " + path);
        } finally {
            if(inStream != null) {
                inStream.close();
            }
        }

    }

    // Read from file and create and store objects
    private static void readFileMakeObjects(String path) {
        Scanner inStream = null;

        try {
            inStream = new Scanner( new File(path));
            while (inStream.hasNextLine()) {
                String line = inStream.nextLine().trim(); // get next line and remove whitespace on ends
                if (line.isEmpty()) {
                    continue; // skip empty lines
                }

                String[] parts = line.split(":", 2);
                String type = parts[0].trim();
                String data = parts.length > 1 ? parts[1].trim() : "";

                switch (type) {
                    case "Course":
                        makeCourseObject(data);
                        break;
                    case "Person":
                        makePersonObject(data);
                        break;
                    case "Employee":
                        makeEmployeeObject(data);
                        break;
                    case "Faculty":
                        makeFacultyObject(data);
                        break;
                    case "GeneralStaff":
                        makeGeneralStaffObject(data);
                        break;
                    case "Student":
                        makeStudentObject(data);
                        break;
                    default:
                        System.out.println("Unknown type: " + type);
                }
            }
        } catch(FileNotFoundException e) {
            System.out.println("Error: File not found: " + path);
        } finally {
            System.out.println();
            if(inStream != null) {
                inStream.close();
            }
            //System.out.println("Done making and storing objects.");
        }
    }

    // -------- Make Object Methods --------
    private static void makeStudentObject(String data) {
        Student stu = null;

        try {
            String[] tokens = splitAndTrimData(data);
            if (data.isEmpty()) {
                // No data provided -- use default constructor
                stu = new Student();
            } else if (tokens.length == 1) {
                stu = new Student(Boolean.parseBoolean(tokens[0]));
            } else if ( tokens.length == 2){
                stu = new Student(
                        tokens[0],
                        Boolean.parseBoolean(tokens[1])
                );
            } else {
                stu = new Student(
                        tokens[0],
                        Integer.parseInt(tokens[1]),
                        tokens[2],
                        Boolean.parseBoolean(tokens[3])
                );
            }
        } catch (Exception e) {
            System.out.println("Error creating Student -> " + data);
        } finally {
            if (stu != null) {
                allPersons.add(stu);
                allStudents.add(stu);
            }
        }
    }

    private static void makeGeneralStaffObject(String data) {
        GeneralStaff gs = null;

        try {
            String[] tokens = splitAndTrimData(data);
            if (data.isEmpty()) {
                // No data provided -- use default constructor
                gs = new GeneralStaff();
            } else if (tokens.length == 1) {
                gs = new GeneralStaff(tokens[0]);
            } else if ( tokens.length == 2){
                gs = new GeneralStaff(tokens[0],tokens[1]);
            } else {
                gs = new GeneralStaff(
                        tokens[0],
                        Integer.parseInt(tokens[1]),
                        tokens[2],
                        tokens[3]
                );
            }
        } catch (Exception e) {
            System.out.println("Error creating GeneralStaff -> " + data);
        } finally {
            if (gs != null) {
                allPersons.add(gs);
                allEmployees.add(gs);
                allGeneralStaff.add(gs);
            }
        }
    }

    private static void makeFacultyObject(String data) {
        Faculty f = null;

        try {
            String[] tokens = splitAndTrimData(data);
            if (data.isEmpty()) {
                // No data provided -- use default constructor
                f = new Faculty();
            } else if (tokens.length == 1) {
                f = new Faculty(Boolean.parseBoolean(tokens[0]));
            } else if ( tokens.length == 2){
                f = new Faculty(
                        tokens[0],
                        Boolean.parseBoolean(tokens[1])
                );
            } else {
                f = new Faculty(
                        tokens[0],
                        Integer.parseInt(tokens[1]),
                        tokens[2],
                        Boolean.parseBoolean(tokens[3])
                );
            }
        } catch (Exception e) {
            System.out.println("Error creating Faculty -> " + data);
        } finally {
            if (f != null) {
                allPersons.add(f);
                allEmployees.add(f);
                allFaculty.add(f);
            }
        }
    }

    private static void makeEmployeeObject(String data) {
        Employee emp = null;

        try {
            String[] tokens = splitAndTrimData(data);
            if (data.isEmpty()) {
                // No data provided -- use default constructor
                emp = new Employee();
            } else if (tokens.length == 1) {
                emp = new Employee(tokens[0]);
            } else {
                emp = new Employee(
                        tokens[0],
                        Integer.parseInt(tokens[1]),
                        tokens[2]
                );
            }
        } catch (Exception e) {
            System.out.println("Error creating Employee -> " + data);
        } finally {
            if (emp != null) {
                allPersons.add(emp);
                allEmployees.add(emp);
            }
        }
    }

    private static void makePersonObject(String data) {
        Person p = null;

        try {
            String[] tokens = splitAndTrimData(data);
            if (data.isEmpty()) {
                // No data provided -- use default constructor
                p = new Person();
            } else {
                p = new Person(
                        tokens[0], Integer.parseInt(tokens[1])
                );
            }
        } catch (Exception e) {
            System.out.println("Error creating Person -> " + data);
        } finally {
            if (p != null) {
                allPersons.add(p);
            }
        }
    }

    private static void makeCourseObject(String data) {
        Course c = null;
        try {
            String[] tokens = splitAndTrimData(data);
            c = new Course(
                    Boolean.parseBoolean(tokens[0]),
                    Integer.parseInt(tokens[1]),
                    tokens[2],
                    Integer.parseInt(tokens[3])
            );

        } catch (Exception e) {
            System.out.println("Error creating Course -> " + data);
        } finally {
            if (c != null) {
                allCourses.add(c);
            }
        }

    }

    // -------- Helper Methods --------
    private static String[] splitAndTrimData(String data) {
        String[] tokens = data.split(",");
        for (int i = 0; i < tokens.length; i++) {
            tokens[i] = tokens[i].trim();
        }
        return tokens;
    }

    private static String buildFancyOutput() {
        StringBuilder sb = new StringBuilder();

        sb.append("**************************************************************\n");
        sb.append("SCHOOL DATABASE INFO:\n");
        sb.append("\n");
        sb.append("************************************************\n");

        sb.append("COURSES:\n");
        for (Course c : allCourses) {
            sb.append(c.toString()).append("\n");
        }

        sb.append("************************************************\n");
        sb.append("************************************************\n");

        sb.append("PERSONS:\n");
        for (Person p : allPersons) {
            if (p.getClass() == Person.class) {
                sb.append(p.toString()).append("\n");
            }
        }

        sb.append("************************************************\n");
        sb.append("************************************************\n");

        sb.append("EMPLOYEES:\n");
        for (Employee emp : allEmployees) {
            if (emp.getClass() == Employee.class) {
                sb.append(emp.toString()).append("\n");
            }
        }

        sb.append("************************************************\n");
        sb.append("************************************************\n");

        sb.append("GENERAL STAFF:\n");
        for (GeneralStaff gs : allGeneralStaff) {
            sb.append(gs.toString()).append("\n");
        }

        sb.append("************************************************\n");
        sb.append("************************************************\n");

        sb.append("FACULTY:\n");
        for (Faculty f : allFaculty) {
            sb.append(f.toString()).append("\n");
        }

        sb.append("************************************************\n");
        sb.append("************************************************\n");

        sb.append("STUDENTS:\n");
        for (Student stu : allStudents) {
            sb.append(stu.toString()).append("\n");
        }

        sb.append("************************************************\n");
        sb.append("**************************************************************\n");

        return sb.toString();
    }

    private static void pause(Scanner kb) {
        System.out.print("\nPress Enter to continue...\n");
        kb.nextLine();
    }
}
