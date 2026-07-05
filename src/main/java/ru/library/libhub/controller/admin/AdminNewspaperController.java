package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Newspaper;
import ru.library.libhub.service.GenreService;
import ru.library.libhub.service.NewspaperService;
import ru.library.libhub.service.PublisherService;
import ru.library.libhub.service.SubjectService;

@Controller
@RequestMapping("/admin/newspapers")
public class AdminNewspaperController {

    private final NewspaperService newspaperService;
    private final PublisherService publisherService;
    private final SubjectService subjectService;
    private final GenreService genreService;

    public AdminNewspaperController(NewspaperService newspaperService,
                                    PublisherService publisherService,
                                    SubjectService subjectService,
                                    GenreService genreService) {
        this.newspaperService = newspaperService;
        this.publisherService = publisherService;
        this.subjectService = subjectService;
        this.genreService = genreService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) throw new RuntimeException("Unauthorized");
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("newspapers", newspaperService.findAll());
        return "admin/newspapers";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("newspaper", new Newspaper());
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/newspaper-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Newspaper newspaper, HttpSession session) {
        checkAdmin(session);
        newspaperService.save(newspaper);
        return "redirect:/admin/newspapers";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Newspaper newspaper = newspaperService.findById(id).orElseThrow(() -> new RuntimeException("Newspaper not found"));
        model.addAttribute("newspaper", newspaper);
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/newspaper-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Newspaper newspaper, HttpSession session) {
        checkAdmin(session);
        newspaper.setId(id);
        newspaperService.save(newspaper);
        return "redirect:/admin/newspapers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        newspaperService.deleteById(id);
        return "redirect:/admin/newspapers";
    }
}
