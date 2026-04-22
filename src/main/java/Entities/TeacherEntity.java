package Entities;


import jakarta.persistence.*;

@Entity
@Table (name="teacher")

public class TeacherEntity {
    @Basic
    @Column(name = "full_name")
    private String full_name;

    @Basic
    @Column(name = "email")
    private String email;

    @Id
    @Column(name = "id_teacher")
    private int id_teacher;



    public Integer getIdTeacher() {
        return id_teacher;
    }

    public void setIdTeacher(Integer idTeacher) {
        this.id_teacher = idTeacher;
    }

    public String getFullName() {
        return full_name;
    }

    public void setFullName(String fullName) {
        this.full_name = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
