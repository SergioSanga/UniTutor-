package org.grupo3.contexts.unitutor.course.domain;

public class Course {
    private Integer id;
    private String name;
    private String code;
    private Integer year;
    private Integer semester;
    private Integer module;
    private Integer credits;

    private Course(Integer id, String name, String code, Integer year, Integer semester, Integer module, Integer credits) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.year = year;
        this.semester = semester;
        this.module = module;
        this.credits = credits;
    }

    public static Course createWithId(Integer id, String name, String code, Integer year, Integer semester, Integer module, Integer credits) {
        return new Course(id, name, code, year, semester, module, credits);
    }

    public static Course createWithoutId(String name, String code, Integer year, Integer semester, Integer module, Integer credits) {
        return new Course(null, name, code, year, semester, module, credits);
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Integer getYear() {
        return year;
    }

    public Integer getSemester() {
        return semester;
    }

    public Integer getModule() {
        return module;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public void setModule(Integer module) {
        this.module = module;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", year=" + year +
                ", semester=" + semester +
                ", module=" + module +
                ", credits=" + credits +
                '}';
    }
}
