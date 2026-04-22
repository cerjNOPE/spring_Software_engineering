package Controllers;

import Entities.TeacherEntity;
import Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
class TeacherCreateController {

    @Autowired
    private TeacherService teacherService;

    ///заполнение нового преподавателя
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("teacher", new TeacherEntity());
        model.addAttribute("action", "create");
        return "TeachersForm";
    }

    ///сохранение нового преподавателя
    @PostMapping("/save")
    public String saveTeacher(@ModelAttribute TeacherEntity teacher, RedirectAttributes redirectAttributes) {
        if (teacherService.existsById(teacher.getIdTeacher())) {
            redirectAttributes.addFlashAttribute("error", "Преподаватель с таким ID уже существует");
            return "redirect:/teachers/new";
        }
        teacherService.saveTeacher(teacher);
        redirectAttributes.addFlashAttribute("success", "Преподаватель добавлен");
        return "redirect:/teachers";
    }
}
