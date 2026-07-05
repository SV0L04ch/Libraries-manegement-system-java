package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Magazine;
import ru.library.libhub.model.Genre;
import ru.library.libhub.service.GenreService;
import ru.library.libhub.service.MagazineService;
import ru.library.libhub.service.PublisherService;
import ru.library.libhub.service.SubjectService;

import java.util.List;

@Controller
@RequestMapping("/admin/magazines")
public class AdminMagazineController {

    private final MagazineService magazineService;
    private final PublisherService publisherService;
    private final SubjectService subjectService;
    private final GenreService genreService;

    public AdminMagazineController(MagazineService magazineService,
                                   PublisherService publisherService,
                                   SubjectService subjectService,
                                   GenreService genreService) {
        this.magazineService = magazineService;
        this.publisherService = publisherService;
        this.subjectService = subjectService;
        this.genreService = genreService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("magazines", magazineService.findAll());
        return "admin/magazines";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("magazine", new Magazine());
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/magazine-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title,
                      @RequestParam Integer year,
                      @RequestParam Integer issueNumber,
                      @RequestParam(required = false) String month,
                      @RequestParam(required = false) String editor,
                      @RequestParam(required = false) Long publisherId,
                      @RequestParam(required = false) Long subjectId,
                      @RequestParam(required = false) List<Long> genreIds,
                      HttpSession session) {
        checkAdmin(session);
        Magazine magazine = new Magazine();
        magazine.setTitle(title);
        magazine.setYear(year);
        magazine.setIssueNumber(issueNumber);
        magazine.setMonth(month);
        magazine.setEditor(editor);
        if (publisherId != null) {
            publisherService.findById(publisherId).ifPresent(magazine::setPublisher);
        }
        if (subjectId != null) {
            subjectService.findById(subjectId).ifPresent(magazine::setSubject);
        }
        if (genreIds != null && !genreIds.isEmpty()) {
            List<Genre> genres = genreService.findAllById(genreIds);
            magazine.setGenres(genres);
        }
        magazineService.save(magazine);
        return "redirect:/admin/magazines";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Magazine magazine = magazineService.findById(id).orElseThrow(() -> new RuntimeException("Magazine not found"));
        model.addAttribute("magazine", magazine);
        model.addAttribute("publishers", publisherService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("genres", genreService.findAll());
        return "admin/magazine-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam Integer year,
                         @RequestParam Integer issueNumber,
                         @RequestParam(required = false) String month,
                         @RequestParam(required = false) String editor,
                         @RequestParam(required = false) Long publisherId,
                         @RequestParam(required = false) Long subjectId,
                         @RequestParam(required = false) List<Long> genreIds,
                         HttpSession session) {
        checkAdmin(session);
        Magazine magazine = magazineService.findById(id).orElseThrow(() -> new RuntimeException("Magazine not found"));
        magazine.setTitle(title);
        magazine.setYear(year);
        magazine.setIssueNumber(issueNumber);
        magazine.setMonth(month);
        magazine.setEditor(editor);
        if (publisherId != null) {
            publisherService.findById(publisherId).ifPresent(magazine::setPublisher);
        } else {
            magazine.setPublisher(null);
        }
        if (subjectId != null) {
            subjectService.findById(subjectId).ifPresent(magazine::setSubject);
        } else {
            magazine.setSubject(null);
        }
        if (genreIds != null && !genreIds.isEmpty()) {
            List<Genre> genres = genreService.findAllById(genreIds);
            magazine.setGenres(genres);
        } else {
            magazine.getGenres().clear();
        }
        magazineService.save(magazine);
        return "redirect:/admin/magazines";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        magazineService.deleteById(id);
        return "redirect:/admin/magazines";
    }
}
