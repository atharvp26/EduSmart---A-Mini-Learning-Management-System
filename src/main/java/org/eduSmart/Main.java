package org.eduSmart;

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("AP", "ap@gmail.com", "123");
        Student s2 = new Student("SW", "SW@gmail.com", "345");

        Instructor i1 = new Instructor("Rehan", "rehan@yahoo.com", "A100");
        Instructor i2 = new Instructor("Ramesh", "ramesh@yahoo.com", "A101");

        Admin admin = new Admin("Unnati", "unnati@growskill.com", "G123");

        // Instructors create courses
        i1.createCourse("Automation Testing");
        i1.createCourse("Spring Boot");

        i2.createCourse("DevOps");
        i2.createCourse("Docker");

        // Students enroll
        s1.enrollCourse("Automation Testing");
        s1.enrollCourse("DevOps");

        s2.enrollCourse("Spring Boot");
        s2.enrollCourse("Docker");

        // View Profiles
        s1.viewProfile();
        s2.viewProfile();
        i1.viewProfile();
        admin.viewProfile();

        // Track Progress
        s1.trackProgress();
        s2.trackProgress();

        // Admin removes a user
        admin.removeUser(s1);

        // Course Details
        Course c1 = new Course("Automation Testing", 160, 50);
        c1.showCourseDetails();
    }
}
