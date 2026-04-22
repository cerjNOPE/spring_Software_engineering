package Controllers;

import Services.CoursesService;
import Services.TeacherService;
import Entities.TeacherEntity;
import Entities.CoursesEntity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private TeacherService TeacherService;

    @Autowired
    private CoursesService CoursesService;

    @GetMapping("/")
    public String index(Model model) {
        List<TeacherEntity> teachers = TeacherService.getAllTeachers();
        List<CoursesEntity> onlineCourses = CoursesService.getAllOnlineCourses();

        model.addAttribute("teachers", teachers);
        model.addAttribute("onlineCourses", onlineCourses);

        return "index";
    }
}