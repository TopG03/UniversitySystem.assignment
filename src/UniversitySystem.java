public class UniversitySystem {

    public static void main(String[] args) {


        Course course1 = new Course("Programming", "CS101");
        Course course2 = new Course("Data Structures", "CS201");


        Student student1 = new Student("Alice", "S001");
        Student student2 = new Student("Bob", "S002");


        student1.assignCourse(course1);
        student2.assignCourse(course2);


        Instructor instructor1 = new Instructor("Dr. Smith", "I101");
        Instructor instructor2 = new Instructor("Dr. Johnson", "I102");


        instructor1.assignCourse(course1);
        instructor2.assignCourse(course2);

        System.out.println("Students:");
        student1.displayStudentInfo();
        student2.displayStudentInfo();

        System.out.println("\nInstructors:");
        instructor1.displayInstructorInfo();
        instructor2.displayInstructorInfo();
    }
}