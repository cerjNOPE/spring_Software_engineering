package Entities;


import jakarta.persistence.*;

@Entity
@Table (name="online_courses")

public class CoursesEntity {
    @Basic
    @Column(name = "name")
    private String name;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_teacher", nullable = false,
            foreignKey = @ForeignKey(name = "id_teacher"))
    private TeacherEntity teacher;

    @Id
    @Column(name = "id_online_courses")
    private int id_online_courses;


    public Integer getIdOnlineCourses() {
        return id_online_courses;
    }

    public void setIdOnlineCourses(Integer idOnlineCourses) {
        this.id_online_courses = idOnlineCourses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TeacherEntity getTeacher() {
        return teacher;
    }

    public void setTeacher(TeacherEntity teacher) {
        this.teacher = teacher;
    }

}
