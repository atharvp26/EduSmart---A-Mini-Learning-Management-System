package org.eduSmart;

public class Student extends User implements ProgressTrackable {

    private String enrolledCourse1;
    private String enrolledCourse2;

    public Student(String name, String email, String userId) {
        super(name, email, userId);
    }

    public void enrollCourse(String courseName) {
        if (enrolledCourse1 == null) {
            enrolledCourse1 = courseName;
        } else if (enrolledCourse2 == null) {
            enrolledCourse2 = courseName;
        } else {
            System.out.println("You cannot enroll in more than 2 courses!");
        }
    }

    public void enrollCourse(String c1, String c2) {
        enrollCourse(c1);
        enrollCourse(c2);
    }

    @Override
    void viewProfile() {
        System.out.println("Student: " + getName());
        System.out.println("Enrolled: " + enrolledCourse1 + ", " + enrolledCourse2);
    }

    @Override
    public void trackProgress() {
        System.out.println(getName() + " Progress: 40%");
    }
}
