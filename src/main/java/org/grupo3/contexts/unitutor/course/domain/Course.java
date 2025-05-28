package org.grupo3.contexts.unitutor.course.domain;

public class Course {
    private Integer id;
    private String name;
    private String code;
    private Integer year;
    private Integer module;
    private Integer semester;
    private Integer credits;

    private Course(Integer id, String name, String code, Integer year, Integer module, Integer semester, Integer credits) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.year = year;
        this.module = module;
        this.semester = semester;
        this.credits = credits;
    }

    public static Course createWithId(Integer id, String name, String code, Integer year, Integer module, Integer semester, Integer credits) {
        return new Course(id, name, code, year, module, semester, credits);
    }

    public static Course createWithoutId(String name, String code, Integer year, Integer module, Integer semester, Integer credits) {
        return new Course(null, name, code, year, module, semester, credits);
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

    public Integer getModule() {
        return module;
    }

    public Integer getSemester() {
        return semester;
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

    public void setModule(Integer module) {
        this.module = module;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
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
                ", module=" + module +
                ", semester=" + semester +
                ", credits=" + credits +
                '}';
    }
}
