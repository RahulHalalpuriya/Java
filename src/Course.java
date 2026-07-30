 class Course {
    static int maxCapacity = 100;
    String courseName;
    int enrollments;
    String[] enrolledStudent;

    Course(String courseName){
        this.courseName = courseName;
        this.enrollments = 0;
        this.enrolledStudents = new String[maxCapacity];
    }

    String [] enrolledStudents = new String[maxCapacity];

     static void setMaxCapacity(int maxCapacity){
        Course.maxCapacity = maxCapacity;
    }
    void EnrolledStudents(String studentName){
         enrolledStudents[enrollments] = studentName;
         enrollments++;
    }
    void unenrolledStudents(String studentNames){
        System.out.println("Student removed");
        enrollments--;
    }
}
