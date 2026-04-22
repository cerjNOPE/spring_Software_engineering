package Repos;

import Entities.CoursesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CoursesRepo extends JpaRepository<CoursesEntity, Integer> {
}
