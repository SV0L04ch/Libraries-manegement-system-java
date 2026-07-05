package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Subject;
import ru.library.libhub.service.SubjectService;

@Controller
@RequestMapping("/admin/subjects")
public class AdminSubjectController {

    private final SubjectService subjectService;

    public AdminSubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) throw new RuntimeException("Unauthorized");
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("subjects", subjectService.findAll());
        return "admin/subjects";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("subject", new Subject());
        return "admin/subject-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Subject subject, HttpSession session) {
        checkAdmin(session);
        subjectService.save(subject);
        return "redirect:/admin/subjects";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Subject subject = subjectService.findById(id).orElseThrow(() -> new RuntimeException("Subject not found"));
        model.addAttribute("subject", subject);
        return "admin/subject-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Subject subject, HttpSession session) {
        checkAdmin(session);
        subject.setId(id);
        subjectService.save(subject);
        return "redirect:/admin/subjects";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        subjectService.deleteById(id);
        return "redirect:/admin/subjects";
    }
}
