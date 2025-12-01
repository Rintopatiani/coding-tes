public class Student {
    private String studentId;
    private String name;
    private String major;
    private int enrollmentYear;
    private double gpa;

    private static int totalStudents = 0;

    // Auto-generate ID
    private static String generateStudentId() {
        totalStudents++;
        return String.format("STD%03d", totalStudents);
    }

    // Default constructor
    public Student() {
        this.studentId = generateStudentId();
        this.name = "Rinto";
        this.major = "Sistem Informasi";
        this.enrollmentYear = 2020;
        this.gpa = 4.0;
    }

    // Parameterized constructor
    public Student(String name, String major, int enrollmentYear) {
        this.studentId = generateStudentId();
        setName(name);
        setMajor(major);
        setEnrollmentYear(enrollmentYear);
        this.gpa = 0.0;
    }

    // Getters & Setters
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name tidak boleh kosong!");
        }
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        if (enrollmentYear < 2015 || enrollmentYear > 2025) {
            throw new IllegalArgumentException("Tahun masuk harus antara 2015 – 2025!");
        }
        this.enrollmentYear = enrollmentYear;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA harus antara 0.0 – 4.0!");
        }
        this.gpa = gpa;
    }

    public String getStudentStatus() {
        if (gpa >= 3.5) return "Cumlaude";
        if (gpa >= 3.0) return "Sangat Memuaskan";
        if (gpa >= 2.5) return "Memuaskan";
        return "Perlu Peningkatan";
    }

    public int getStudyDuration() {
        return 2025 - this.enrollmentYear;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public void displayInfo() {
        System.out.println("=== Student Info ===");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.println("GPA: " + gpa);
        System.out.println("Status: " + getStudentStatus());
        System.out.println("Study Duration: " + getStudyDuration() + " tahun");
        System.out.println("====================\n");
    }
}