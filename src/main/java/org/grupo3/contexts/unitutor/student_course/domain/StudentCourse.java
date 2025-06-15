package org.grupo3.contexts.unitutor.student_course.domain;
import java.time.LocalDateTime;

public class StudentCourse {
    private final int studentId; //podrían ser final
    private final int courseId;
    private final LocalDateTime registrationDateTime;

    private StudentCourse(int studentId, int courseId, LocalDateTime registrationDateTime) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.registrationDateTime = registrationDateTime;
    }

    public static StudentCourse create(int studentId, int courseId, LocalDateTime registrationDateTime) {
        return new StudentCourse(studentId, courseId, registrationDateTime);
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public LocalDateTime getRegistrationDateTime() {
        return registrationDateTime;
    }

    @Override
    public String toString() {
        return "StudentCourse{" +
                "studentId=" + studentId +
                ", courseId=" + courseId +
                ", registrationDateTime=" + registrationDateTime +
                '}';
    }

}
