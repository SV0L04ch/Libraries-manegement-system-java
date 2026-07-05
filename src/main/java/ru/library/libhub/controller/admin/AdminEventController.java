package ru.library.libhub.controller.admin;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.library.libhub.model.Event;
import ru.library.libhub.service.EventService;
import ru.library.libhub.service.LibraryService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Controller
@RequestMapping("/admin/events")
public class AdminEventController {

    private final EventService eventService;
    private final LibraryService libraryService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public AdminEventController(EventService eventService, LibraryService libraryService) {
        this.eventService = eventService;
        this.libraryService = libraryService;
    }

    private void checkAdmin(HttpSession session) {
        if (session.getAttribute("admin") == null) throw new RuntimeException("Unauthorized");
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("events", eventService.findAll());
        return "admin/events";
    }

    @GetMapping("/add")
    public String addForm(Model model, HttpSession session) {
        checkAdmin(session);
        model.addAttribute("event", new Event());
        model.addAttribute("libraries", libraryService.findAll());
        return "admin/event-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title,
                      @RequestParam(required = false) String description,
                      @RequestParam String startTimeStr,
                      @RequestParam(required = false) String endTimeStr,
                      @RequestParam(required = false) String location,
                      @RequestParam(required = false) Long libraryId,
                      HttpSession session,
                      Model model) {
        checkAdmin(session);
        try {
            LocalDateTime startTime = LocalDateTime.parse(startTimeStr, DATE_FORMATTER);
            LocalDateTime endTime = endTimeStr != null && !endTimeStr.isEmpty() ? LocalDateTime.parse(endTimeStr, DATE_FORMATTER) : null;
            Event event = new Event();
            event.setTitle(title);
            event.setDescription(description);
            event.setStartTime(startTime);
            event.setEndTime(endTime);
            event.setLocation(location);
            if (libraryId != null) {
                libraryService.findById(libraryId).ifPresent(event::setLibrary);
            }
            eventService.save(event);
            return "redirect:/admin/events";
        } catch (DateTimeParseException e) {
            model.addAttribute("event", new Event());
            model.addAttribute("libraries", libraryService.findAll());
            model.addAttribute("error", "Неверный формат даты. Используйте ГГГГ-ММ-ДД ЧЧ:ММ:СС (например, 2025-12-31 14:30:00)");
            return "admin/event-form";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        checkAdmin(session);
        Event event = eventService.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));
        model.addAttribute("event", event);
        model.addAttribute("libraries", libraryService.findAll());
        return "admin/event-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam(required = false) String description,
                         @RequestParam String startTimeStr,
                         @RequestParam(required = false) String endTimeStr,
                         @RequestParam(required = false) String location,
                         @RequestParam(required = false) Long libraryId,
                         HttpSession session,
                         Model model) {
        checkAdmin(session);
        try {
            LocalDateTime startTime = LocalDateTime.parse(startTimeStr, DATE_FORMATTER);
            LocalDateTime endTime = endTimeStr != null && !endTimeStr.isEmpty() ? LocalDateTime.parse(endTimeStr, DATE_FORMATTER) : null;
            Event event = eventService.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));
            event.setTitle(title);
            event.setDescription(description);
            event.setStartTime(startTime);
            event.setEndTime(endTime);
            event.setLocation(location);
            if (libraryId != null) {
                libraryService.findById(libraryId).ifPresent(event::setLibrary);
            } else {
                event.setLibrary(null);
            }
            eventService.save(event);
            return "redirect:/admin/events";
        } catch (DateTimeParseException e) {
            Event existing = eventService.findById(id).orElse(new Event());
            model.addAttribute("event", existing);
            model.addAttribute("libraries", libraryService.findAll());
            model.addAttribute("error", "Неверный формат даты. Используйте ГГГГ-ММ-ДД ЧЧ:ММ:СС (например, 2025-12-31 14:30:00)");
            return "admin/event-form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkAdmin(session);
        eventService.deleteById(id);
        return "redirect:/admin/events";
    }
}
