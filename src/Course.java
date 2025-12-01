public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String lecturer;

    private static int totalCourses = 0;

    // Constructor
    public Course(String courseCode, String courseName, int credits, String lecturer) {
        setCourseCode(courseCode);
        setCourseName(courseName);
        setCredits(credits);
        setLecturer(lecturer);
        totalCourses++;
    }

    // Getters & Setters
    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code tidak boleh kosong!");
        }
        this.courseCode = courseCode.toUpperCase();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name tidak boleh kosong!");
        }
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 1 || credits > 4) {
            throw new IllegalArgumentException("Credits harus 1 - 4!");
        }
        this.credits = credits;
    }

    public String getLecturer() {
        return lecturer;
    }

    public void setLecturer(String lecturer) {
        if (lecturer == null || lecturer.trim().isEmpty()) {
            throw new IllegalArgumentException("Lecturer tidak boleh kosong!");
        }
        this.lecturer = lecturer;
    }

    // Static total courses
    public static int getTotalCourses() {
        return totalCourses;
    }

    // Check if heavy course
    public boolean isHeavyCourse() {
        return credits >= 3;
    }

    // Display info
    public void displayCourseInfo() {
        System.out.println("=== Course Info ===");
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Lecturer: " + lecturer);
        System.out.println("Heavy Course: " + (isHeavyCourse() ? "Yes" : "No"));
        System.out.println("===================\n");
    }
}