public class Grade {
    private Student student;
    private Course course;
    private double score;
    private String letterGrade;

    // Constructor
    public Grade(Student student, Course course, double score) {
        setStudent(student);
        setCourse(course);
        setScore(score);
        calculateLetterGrade();
    }

    // Getters & Setters
    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student tidak boleh null!");
        }
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course tidak boleh null!");
        }
        this.course = course;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score harus 0 - 100!");
        }
        this.score = score;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    // Calculate Letter Grade
    public void calculateLetterGrade() {
        if (score >= 85) letterGrade = "A";
        else if (score >= 80) letterGrade = "A-";
        else if (score >= 75) letterGrade = "B+";
        else if (score >= 70) letterGrade = "B";
        else if (score >= 65) letterGrade = "B-";
        else if (score >= 60) letterGrade = "C+";
        else if (score >= 55) letterGrade = "C";
        else if (score >= 50) letterGrade = "D";
        else letterGrade = "E";
    }

    // Grade Point
    public double getGradePoint() {
        switch (letterGrade) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    // Passing? (C ke atas)
    public boolean isPassing() {
        return score >= 55;
    }

    // Display Grade Info
    public void displayGrade() {
        System.out.println("=== Grade Info ===");
        System.out.println("Student: " + student.getName() + " (" + student.getStudentId() + ")");
        System.out.println("Course: " + course.getCourseName() + " (" + course.getCourseCode() + ")");
        System.out.println("Score: " + score);
        System.out.println("Letter Grade: " + letterGrade);
        System.out.println("Grade Point: " + getGradePoint());
        System.out.println("Passing: " + (isPassing() ? "Yes" : "No"));
        System.out.println("===================\n");
    }
}