package Controllers;

import Entities.TeacherEntity;
import Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
class TeacherEditController {

    @Autowired
    private TeacherService teacherService;

    ///редактирование преподавателя
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        TeacherEntity teacher = teacherService.getTeacherById(id).orElse(null);
        if (teacher == null) {
            redirectAttributes.addFlashAttribute("error", "Преподаватель не найден");
            return "redirect:/teachers";
        }
        model.addAttribute("teacher", teacher);
        model.addAttribute("action", "edit");
        return "TeachersForm";
    }

    ///сохранение изменений о преподавателе
    @PostMapping("/update/{id}")
    public String updateTeacher(@PathVariable int id, @ModelAttribute TeacherEntity teacher,
                                RedirectAttributes redirectAttributes) {
        try {
            teacherService.updateTeacher(id, teacher);
            redirectAttributes.addFlashAttribute("success", "Преподаватель успешно обновлен");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении: " + e.getMessage());
        }
        return "redirect:/teachers";
    }

}
