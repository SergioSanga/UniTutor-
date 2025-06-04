package org.grupo3.contexts.unitutor.mentoring.domain;

public class Mentoring {
    private Integer mentoringId;
    private String name;
    private String modality;
    private Integer room;
    private String meetingLink;
    private Integer mentorId;
    private Integer courseId;

    private Mentoring(Integer mentoringId, String name, String modality, Integer room, String meetingLink, Integer mentorId, Integer courseId) {
        this.mentoringId = mentoringId;
        this.name = name;
        this.modality = modality;
        this.room = room;
        this.meetingLink = meetingLink;
        this.mentorId = mentorId;
        this.courseId = courseId;
    }

    public static Mentoring createWithId(Integer mentoringId, String name, String modality, Integer room, String meetingLink, Integer mentorId, Integer courseId) {
        return new Mentoring(mentoringId, name, modality, room, meetingLink, mentorId, courseId);
    }

    public static Mentoring createWithoutId(String name, String modality, Integer room, String meetingLink, Integer mentorId, Integer courseId) {
        return new Mentoring(null, name, modality, room, meetingLink, mentorId, courseId);
    }

    public Integer getMentoringId() {
        return mentoringId;
    }

    public String getName() {
        return name;
    }

    public String getModality() {
        return modality;
    }

    public Integer getRoom() {
        return room;
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    public Integer getMentorId() {
        return mentorId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setMentoringId(Integer mentoringId) {
        this.mentoringId = mentoringId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModality(String modality) {
        this.modality = modality;
    }

    public void setRoom(Integer room) {
        this.room = room;
    }

    public void setMeetingLink(String meetingLink) {
        this.meetingLink = meetingLink;
    }

    public void setMentorId(Integer mentorId) {
        this.mentorId = mentorId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    @Override
    public String toString() {
        return "Mentoring{" +
                "mentoringId=" + mentoringId +
                ", name='" + name + '\'' +
                ", modality='" + modality + '\'' +
                ", room=" + room +
                ", meetingLink='" + meetingLink + '\'' +
                ", mentorId=" + mentorId +
                ", courseId=" + courseId +
                '}';
    }
}
