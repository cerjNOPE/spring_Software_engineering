package Services;

import Repos.TeacherRepo;
import Entities.TeacherEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
public class TeacherService {

    private final TeacherRepo TeacherRepo;

    public TeacherService(TeacherRepo teacherRepo) {
        TeacherRepo = teacherRepo;
    }

    ///все
    public List<TeacherEntity> getAllTeachers() {
        return TeacherRepo.findAll();
    }

    ///поиск по id
    public Optional<TeacherEntity> getTeacherById(int id) {
        return TeacherRepo.findById(id);
    }

    ///сохранение
    @Transactional
    public TeacherEntity saveTeacher(TeacherEntity teacher) {
        return TeacherRepo.save(teacher);
    }

    ///проверка существует с ID преподаватель
    public boolean existsById(int id) {
        return TeacherRepo.existsById(id);
    }

    ///удаление
    @Transactional
    public void deleteTeacher(int id) {
        if (TeacherRepo.existsById(id)) {
            TeacherRepo.deleteById(id);
        } else {
            throw new RuntimeException("Не найден учитель с таким ID: " + id);
        }
    }

    ///обновление информации о учителе
    @Transactional
    public TeacherEntity updateTeacher(int id, TeacherEntity teacherDetails) {
        TeacherEntity teacher = TeacherRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Не найден учитель с таким ID: " + id));
        teacher.setFullName(teacherDetails.getFullName());
        teacher.setEmail(teacherDetails.getEmail());
        return TeacherRepo.save(teacher);
    }


}
