package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Publisher;
import ru.library.libhub.service.PublisherService;

@Controller
@RequestMapping("/admin/publishers")
public class AdminPublisherController {

    private final PublisherService publisherService;

    public AdminPublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("publishers", publisherService.findAll());
        return "admin/publishers";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("publisher", new Publisher());
        return "admin/publisher-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Publisher publisher, HttpSession session) {
        checkAdmin(session);
        publisherService.save(publisher);
        return "redirect:/admin/publishers";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Publisher publisher = publisherService.findById(id).orElseThrow(() -> new RuntimeException("Publisher not found"));
        model.addAttribute("publisher", publisher);
        return "admin/publisher-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Publisher publisher, HttpSession session) {
        checkAdmin(session);
        publisher.setId(id);
        publisherService.save(publisher);
        return "redirect:/admin/publishers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        publisherService.deleteById(id);
        return "redirect:/admin/publishers";
    }
}
