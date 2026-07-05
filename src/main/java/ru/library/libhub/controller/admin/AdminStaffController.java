package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Library;
import ru.library.libhub.model.Staff;
import ru.library.libhub.service.LibraryService;
import ru.library.libhub.service.StaffService;

@Controller
@RequestMapping("/admin/staff")
public class AdminStaffController {

    private final StaffService staffService;
    private final LibraryService libraryService;

    public AdminStaffController(StaffService staffService, LibraryService libraryService) {
        this.staffService = staffService;
        this.libraryService = libraryService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) {
            throw new RuntimeException("Unauthorized");
        }
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("staffList", staffService.findAll());
        return "admin/staff";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("staff", new Staff());
        model.addAttribute("libraries", libraryService.findAll());
        return "admin/staff-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String fullName,
                      @RequestParam(required = false) String position,
                      @RequestParam(required = false) String email,
                      @RequestParam(required = false) Long libraryId,
                      HttpSession session) {
        checkAdmin(session);
        Staff staff = new Staff();
        staff.setFullName(fullName);
        staff.setPosition(position);
        staff.setEmail(email);
        if (libraryId != null) {
            Library library = libraryService.findById(libraryId).orElse(null);
            staff.setLibrary(library);
        }
        staffService.save(staff);
        return "redirect:/admin/staff";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Staff staff = staffService.findById(id).orElseThrow(() -> new RuntimeException("Staff not found"));
        model.addAttribute("staff", staff);
        model.addAttribute("libraries", libraryService.findAll());
        return "admin/staff-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String fullName,
                         @RequestParam(required = false) String position,
                         @RequestParam(required = false) String email,
                         @RequestParam(required = false) Long libraryId,
                         HttpSession session) {
        checkAdmin(session);
        Staff staff = staffService.findById(id).orElseThrow(() -> new RuntimeException("Staff not found"));
        staff.setFullName(fullName);
        staff.setPosition(position);
        staff.setEmail(email);
        if (libraryId != null) {
            Library library = libraryService.findById(libraryId).orElse(null);
            staff.setLibrary(library);
        } else {
            staff.setLibrary(null);
        }
        staffService.save(staff);
        return "redirect:/admin/staff";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        staffService.deleteById(id);
        return "redirect:/admin/staff";
    }
}
