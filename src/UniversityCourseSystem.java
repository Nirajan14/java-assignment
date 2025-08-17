// Custom Exception
class InvalidCourseDataException extends Exception {
    public InvalidCourseDataException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) throws InvalidCourseDataException {
        if (courseCode == null || courseCode.trim().isEmpty())
            throw new InvalidCourseDataException("Course code cannot be empty!");
        if (credits <= 0)
            throw new InvalidCourseDataException("Credits must be positive!");
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    // Abstract method
    public abstract int calculateWorkload();

    public void displayInfo() {
        System.out.println("Course: " + courseCode + ", Credits: " + credits +
                ", Workload: " + calculateWorkload() + " hrs/week");
    }
}

// TheoryCourse Class
class TheoryCourse extends Course {
    public TheoryCourse(String code, int credits) throws InvalidCourseDataException {
        super(code, credits);
    }
    public int calculateWorkload() {
        return getCredits() * 3;  // e.g. 3 hrs/week per credit
    }
}

// LabCourse Class
class LabCourse extends Course {
    public LabCourse(String code, int credits) throws InvalidCourseDataException {
        super(code, credits);
    }
    public int calculateWorkload() {
        return getCredits() * 4;  // e.g. labs take more time
    }
}

// Main
public class UniversityCourseSystem {
    public static void main(String[] args) {
        try {
            Course theory = new TheoryCourse("CS101", 3);
            Course lab = new LabCourse("CS102L", 2);

            theory.displayInfo();
            lab.displayInfo();

        } catch (InvalidCourseDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
