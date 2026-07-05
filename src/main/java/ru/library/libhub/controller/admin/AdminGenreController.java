package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Genre;
import ru.library.libhub.service.GenreService;

@Controller
@RequestMapping("/admin/genres")
public class AdminGenreController {

    private final GenreService genreService;

    public AdminGenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) throw new RuntimeException("Unauthorized");
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("genres", genreService.findAll());
        return "admin/genres";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("genre", new Genre());
        return "admin/genre-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Genre genre, HttpSession session) {
        checkAdmin(session);
        genreService.save(genre);
        return "redirect:/admin/genres";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Genre genre = genreService.findById(id).orElseThrow(() -> new RuntimeException("Genre not found"));
        model.addAttribute("genre", genre);
        return "admin/genre-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Genre genre, HttpSession session) {
        checkAdmin(session);
        genre.setId(id);
        genreService.save(genre);
        return "redirect:/admin/genres";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        genreService.deleteById(id);
        return "redirect:/admin/genres";
    }
}
