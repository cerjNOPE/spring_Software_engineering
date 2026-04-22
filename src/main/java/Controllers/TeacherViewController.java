package Controllers;

import Entities.TeacherEntity;
import Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
class TeacherViewController {

    @Autowired
    private TeacherService teacherService;

    ///информация о всех преподавателях
    @GetMapping
    public String listTeachers(Model model) {
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "TeachersList";
    }

    ///информация о 1 преподавателе
    @GetMapping("/view/{id}")
    public String viewTeacher(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        try {
            TeacherEntity teacher = teacherService.getTeacherById(id)
                    .orElseThrow(() -> new RuntimeException("Преподаватель не найден"));
            model.addAttribute("teacher", teacher);
            return "TeachersView";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Преподаватель не найден");
            return "redirect:/teachers";
        }
    }

}
