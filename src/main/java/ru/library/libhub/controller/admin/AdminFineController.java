package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.library.libhub.model.Fine;
import ru.library.libhub.service.FineService;

@Controller
@RequestMapping("/admin/fines")
public class AdminFineController {

    private final FineService fineService;

    public AdminFineController(FineService fineService) {
        this.fineService = fineService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("fines", fineService.findAll());
        return "admin/fines";
    }

    @GetMapping("/pay/{id}")
    public String payFine(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }
        Fine fine = fineService.findById(id).orElseThrow(() -> new RuntimeException("Fine not found"));
        fine.setPaid(true);
        fineService.save(fine);
        return "redirect:/admin/fines";
    }
}
