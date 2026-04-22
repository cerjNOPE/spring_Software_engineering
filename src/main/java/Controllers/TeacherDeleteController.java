package Controllers;

import Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teachers")
class TeacherDeleteController {

    @Autowired
    private TeacherService teacherService;

    ///удаление
    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            if (teacherService.existsById(id)) {
                teacherService.deleteTeacher(id);
                redirectAttributes.addFlashAttribute("success", "Преподаватель успешно удален!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Преподаватель с таким ID не найден");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении: " + e.getMessage());
        }
        return "redirect:/teachers";
    }

}
