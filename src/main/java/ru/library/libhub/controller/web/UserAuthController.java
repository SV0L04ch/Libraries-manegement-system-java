package ru.library.libhub.controller.web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.library.libhub.model.LibraryCard;
import ru.library.libhub.model.Reader;
import ru.library.libhub.service.FineService;
import ru.library.libhub.service.LibraryCardService;
import ru.library.libhub.service.LoanService;

@Controller
public class UserAuthController {

    private final LibraryCardService libraryCardService;
    private final LoanService loanService;
    private final FineService fineService;

    public UserAuthController(LibraryCardService libraryCardService,
                              LoanService loanService,
                              FineService fineService) {
        this.libraryCardService = libraryCardService;
        this.loanService = loanService;
        this.fineService = fineService;
    }

    @GetMapping("/user/login")
    public String loginForm() {
        return "user/login";
    }

    @PostMapping("/user/login")
    public String login(@RequestParam String cardNumber, HttpSession session, Model model) {
        LibraryCard card = libraryCardService.findByCardNumber(cardNumber);
        if (card == null || card.getReader() == null) {
            model.addAttribute("error", "Неверный номер читательского билета");
            return "user/login";
        }
        Reader reader = card.getReader();
        session.setAttribute("reader", reader);
        return "redirect:/user/dashboard";
    }

    @GetMapping("/user/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Reader reader = (Reader) session.getAttribute("reader");
        if (reader == null) {
            return "redirect:/user/login";
        }
        model.addAttribute("reader", reader);
        model.addAttribute("loans", loanService.getLoansByReader(reader.getId()));
        model.addAttribute("fines", fineService.getFinesByReaderId(reader.getId()));
        return "user/dashboard";
    }

    @GetMapping("/user/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
