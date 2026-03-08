public class Instructor {

    private String name;
    private String employeeId;
    private Course assignedCourse;


    public Instructor(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }


    public void assignCourse(Course course) {
        this.assignedCourse = course;
    }


    public void displayInstructorInfo() {
        System.out.println("Instructor Name: " + name);
        System.out.println("Employee ID: " + employeeId);

        if (assignedCourse != null) {
            System.out.println("Assigned Course: " + assignedCourse.getCourseName());
        } else {
            System.out.println("No course assigned.");
        }
    }
}

