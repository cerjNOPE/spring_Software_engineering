package Controllers;

import Entities.TeacherEntity;
import Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/teachers")
public class TeacherRestController {

    @Autowired
    private TeacherService teacherService;

    //всех
    @GetMapping
    public List<TeacherEntity> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    //по id
    @GetMapping("/{id}")
    public ResponseEntity<TeacherEntity> getTeacherById(@PathVariable int id) {
        Optional<TeacherEntity> teacher = teacherService.getTeacherById(id);
        return teacher.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //создание нового
    @PostMapping
    public ResponseEntity<?> createTeacher(@RequestBody TeacherEntity teacher) {
        if (teacherService.existsById(teacher.getIdTeacher())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Преподаватель с таким ID уже существует");
        }
        TeacherEntity saved = teacherService.saveTeacher(teacher);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //изменение существующего
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable int id,
                                           @RequestBody TeacherEntity teacherDetails) {
        try {
            TeacherEntity updated = teacherService.updateTeacher(id, teacherDetails);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //удаление
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable int id) {
        try {
            teacherService.deleteTeacher(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


}
