package org.grupo3.contexts.unitutor.studentcourse.domain;
import java.time.LocalDateTime;

public class StudentCourse {
    private final int studentId; //podrían ser final
    private final int courseId;
    private final LocalDateTime registrationDateTime;

    public StudentCourse(int studentId, int courseId, LocalDateTime registrationDateTime) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.registrationDateTime = LocalDateTime.now();;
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

}
