package Services;

import Repos.CoursesRepo;
import Entities.CoursesEntity;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CoursesService {

    private final CoursesRepo CoursesRepo;

    public CoursesService(CoursesRepo coursesRepo) {
        CoursesRepo = coursesRepo;
    }


    public List<CoursesEntity> getAllOnlineCourses() {
        return CoursesRepo.findAll();
    }
}
