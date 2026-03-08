public class Student {

    private String name;
    private String studentId;
    private Course enrolledCourse;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    public void assignCourse(Course course) {
        this.enrolledCourse = course;
    }

    public void displayStudentInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + studentId);

        if (enrolledCourse != null) {
            System.out.println("Enrolled Course: " + enrolledCourse.getCourseName());
        }
    }
}
