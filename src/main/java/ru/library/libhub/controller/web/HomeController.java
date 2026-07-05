package ru.library.libhub.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.library.libhub.service.BookService;
import ru.library.libhub.service.MagazineService;
import ru.library.libhub.service.NewspaperService;

@Controller
public class HomeController {

    private final BookService bookService;
    private final MagazineService magazineService;
    private final NewspaperService newspaperService;

    public HomeController(BookService bookService,
                          MagazineService magazineService,
                          NewspaperService newspaperService) {
        this.bookService = bookService;
        this.magazineService = magazineService;
        this.newspaperService = newspaperService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String type, Model model) {
        boolean showBooks = false;
        boolean showMagazines = false;
        boolean showNewspapers = false;
        boolean showAll = false;

        if (type == null || type.isEmpty() || "all".equals(type)) {
            showAll = true;
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("magazines", magazineService.findAll());
            model.addAttribute("newspapers", newspaperService.findAll());
        } else if ("books".equals(type)) {
            showBooks = true;
            model.addAttribute("books", bookService.findAll());
        } else if ("magazines".equals(type)) {
            showMagazines = true;
            model.addAttribute("magazines", magazineService.findAll());
        } else if ("newspapers".equals(type)) {
            showNewspapers = true;
            model.addAttribute("newspapers", newspaperService.findAll());
        }

        model.addAttribute("showBooks", showBooks);
        model.addAttribute("showMagazines", showMagazines);
        model.addAttribute("showNewspapers", showNewspapers);
        model.addAttribute("showAll", showAll);

        return "index";
    }
}
