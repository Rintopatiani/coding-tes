public class Main {
    public static void main(String[] args) {

        // === 1. CREATE STUDENTS ===
        Student s1 = new Student("Emarson", "Informatika", 2021); // default constructor
        Student s2 = new Student("Gerrard", "Informatika", 2020);
        Student s3 = new Student("Very", "Sistem Informasi", 2019);

        // update GPA for testing
        s1.updateGPA(3.2);
        s2.updateGPA(3.8);
        s3.updateGPA(2.4);

        // === 2. CREATE COURSES ===
        Course c1 = new Course("CS101", "Pemrograman Dasar", 3, "Dr. Joko");
        Course c2 = new Course("MTK201", "Kalkulus", 4, "Prof. Lina");
        Course c3 = new Course("ENG110", "Bahasa Inggris", 2, "Mr. Alex");
        Course c4 = new Course("DB300", "Basis Data", 3, "Dr. Rina");

        // === 3. CREATE GRADES ===
        Grade g1 = new Grade(s1, c1, 82);
        Grade g2 = new Grade(s1, c2, 76);
        Grade g3 = new Grade(s2, c3, 88);
        Grade g4 = new Grade(s2, c4, 67);
        Grade g5 = new Grade(s3, c1, 58);
        Grade g6 = new Grade(s3, c4, 45);

        // === 4. DEMONSTRATE ENCAPSULATION ===
        System.out.println("=== Encapsulation Test ===");
        s1.setName("Updated Name");
        System.out.println("Student 1 new name via getter: " + s1.getName());
        c1.setCredits(3);
        System.out.println("Course 1 credits via getter: " + c1.getCredits());

        // === 5. STATIC VARIABLES ===
        System.out.println("Total Students: " + Student.getTotalStudents());
        System.out.println("Total Courses: " + Course.getTotalCourses());
        System.out.println();

        // === 6. VALIDATION TEST ===
        System.out.println("=== Validation Test ===");
        try {
            Student invalidStudent = new Student("", "TES", 2030);
        } catch (Exception e) {
            System.out.println("Error Student: " + e.getMessage());
        }

        try {
            Course invalidCourse = new Course("", "Nama", 10, "Lect");
        } catch (Exception e) {
            System.out.println("Error Course: " + e.getMessage());
        }

        try {
            Grade invalidGrade = new Grade(s1, c1, 150);
        } catch (Exception e) {
            System.out.println("Error Grade: " + e.getMessage());
        }

        System.out.println();

        // === 7. REPORTS ===
        System.out.println("=== STUDENT REPORT ===");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        System.out.println("=== COURSE REPORT ===");
        c1.displayCourseInfo();
        c2.displayCourseInfo();
        c3.displayCourseInfo();
        c4.displayCourseInfo();

        System.out.println("=== GRADE REPORT ===");
        g1.displayGrade();
        g2.displayGrade();
        g3.displayGrade();
        g4.displayGrade();
        g5.displayGrade();
        g6.displayGrade();

        // === FIND HIGHEST GPA ===
        Student highest = s1;
        if (s2.getGpa() > highest.getGpa()) highest = s2;
        if (s3.getGpa() > highest.getGpa()) highest = s3;

        System.out.println("=== HIGHEST GPA STUDENT ===");
        highest.displayInfo();
    }
}