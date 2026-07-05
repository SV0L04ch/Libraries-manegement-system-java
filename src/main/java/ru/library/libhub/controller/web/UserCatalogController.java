package ru.library.libhub.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.library.libhub.service.BookService;
import ru.library.libhub.service.MagazineService;
import ru.library.libhub.service.NewspaperService;

@Controller
@RequestMapping("/user")
public class UserCatalogController {

    private final BookService bookService;
    private final MagazineService magazineService;
    private final NewspaperService newspaperService;

    public UserCatalogController(BookService bookService,
                                 MagazineService magazineService,
                                 NewspaperService newspaperService) {
        this.bookService = bookService;
        this.magazineService = magazineService;
        this.newspaperService = newspaperService;
    }

    @GetMapping("/catalog")
    public String catalog(@RequestParam(required = false) String type,
                          Model model) {
        switch (type) {
            case "magazines" -> {
                model.addAttribute("magazines", magazineService.findAll());
                model.addAttribute("showMagazines", true);
            }
            case "newspapers" -> {
                model.addAttribute("newspapers", newspaperService.findAll());
                model.addAttribute("showNewspapers", true);
            }
            case null, default -> {
                model.addAttribute("books", bookService.findAll());
                model.addAttribute("showBooks", true);
            }
        }
        return "user/catalog";
    }
}
