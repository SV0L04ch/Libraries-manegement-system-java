package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.LibraryCard;
import ru.library.libhub.service.LibraryCardService;
import ru.library.libhub.service.ReaderService;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/library-cards")
public class AdminLibraryCardController {

    private final LibraryCardService libraryCardService;
    private final ReaderService readerService;

    public AdminLibraryCardController(LibraryCardService libraryCardService, ReaderService readerService) {
        this.libraryCardService = libraryCardService;
        this.readerService = readerService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("libraryCards", libraryCardService.findAll());
        return "admin/library-cards";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("libraryCard", new LibraryCard());
        model.addAttribute("readers", readerService.findAll());
        return "admin/library-card-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String cardNumber,
                      @RequestParam Long readerId,
                      @RequestParam(required = false) String issuedDate,
                      @RequestParam(required = false) String expiryDate,
                      HttpSession session) {
        checkAdmin(session);
        LibraryCard card = new LibraryCard();
        card.setCardNumber(cardNumber);
        card.setReader(readerService.findById(readerId).orElseThrow(() -> new RuntimeException("Reader not found")));
        if (issuedDate != null && !issuedDate.isEmpty()) {
            card.setIssuedDate(LocalDate.parse(issuedDate));
        } else {
            card.setIssuedDate(LocalDate.now());
        }
        if (expiryDate != null && !expiryDate.isEmpty()) {
            card.setExpiryDate(LocalDate.parse(expiryDate));
        }
        libraryCardService.save(card);
        return "redirect:/admin/library-cards";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        LibraryCard card = libraryCardService.findById(id).orElseThrow(() -> new RuntimeException("Card not found"));
        model.addAttribute("libraryCard", card);
        model.addAttribute("readers", readerService.findAll());
        return "admin/library-card-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String cardNumber,
                         @RequestParam Long readerId,
                         @RequestParam(required = false) String issuedDate,
                         @RequestParam(required = false) String expiryDate,
                         HttpSession session) {
        checkAdmin(session);
        LibraryCard card = libraryCardService.findById(id).orElseThrow(() -> new RuntimeException("Card not found"));
        card.setCardNumber(cardNumber);
        card.setReader(readerService.findById(readerId).orElseThrow(() -> new RuntimeException("Reader not found")));
        if (issuedDate != null && !issuedDate.isEmpty()) {
            card.setIssuedDate(LocalDate.parse(issuedDate));
        }
        if (expiryDate != null && !expiryDate.isEmpty()) {
            card.setExpiryDate(LocalDate.parse(expiryDate));
        }
        libraryCardService.save(card);
        return "redirect:/admin/library-cards";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        libraryCardService.deleteById(id);
        return "redirect:/admin/library-cards";
    }
}