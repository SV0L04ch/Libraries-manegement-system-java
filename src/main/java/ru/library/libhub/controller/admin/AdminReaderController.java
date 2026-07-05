package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Reader;
import ru.library.libhub.service.ReaderService;

@Controller
@RequestMapping("/admin/readers")
public class AdminReaderController {

    private final ReaderService readerService;

    public AdminReaderController(ReaderService readerService) {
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
        model.addAttribute("readers", readerService.findAll());
        return "admin/readers";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("reader", new Reader());
        return "admin/reader-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String fullName,
                      @RequestParam(required = false) String address,
                      @RequestParam(required = false) String phone,
                      HttpSession session) {
        checkAdmin(session);
        Reader reader = new Reader(fullName, address, phone);
        readerService.save(reader);
        return "redirect:/admin/readers";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Reader reader = readerService.findById(id).orElseThrow(() -> new RuntimeException("Reader not found"));
        model.addAttribute("reader", reader);
        return "admin/reader-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String fullName,
                         @RequestParam(required = false) String address,
                         @RequestParam(required = false) String phone,
                         HttpSession session) {
        checkAdmin(session);
        Reader reader = readerService.findById(id).orElseThrow(() -> new RuntimeException("Reader not found"));
        reader.setFullName(fullName);
        reader.setAddress(address);
        reader.setPhone(phone);
        readerService.save(reader);
        return "redirect:/admin/readers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        readerService.deleteById(id);
        return "redirect:/admin/readers";
    }
}
