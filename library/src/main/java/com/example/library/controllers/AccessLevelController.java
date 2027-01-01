package com.example.library.controllers;

import com.example.library.model.dtos.request.AccessLevelRequestDto;
import com.example.library.model.dtos.response.AccessLevelResponseDto;
import com.example.library.services.interfaces.AccessLevelService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/access-level")
public class AccessLevelController {

    private final AccessLevelService accessLevelService;

    public AccessLevelController(AccessLevelService accessLevelService) {
        this.accessLevelService = accessLevelService;
    }

    @GetMapping({"", "/", "/list"})
    public String listAccessLevels(Model model) {
        List<AccessLevelResponseDto> accessLevels = accessLevelService.findAll();
        model.addAttribute("accessLevels", accessLevels);
        model.addAttribute("accessLevelRequestDto", new AccessLevelRequestDto());
        model.addAttribute("mode", "list");
        return "access-level";
    }

    @PostMapping("/search")
    public String searchAccessLevels(@ModelAttribute("accessLevelRequestDto") AccessLevelRequestDto accessLevelRequestDto,
                                     Model model) {
        List<AccessLevelResponseDto> accessLevels;

        if (accessLevelRequestDto.getAccessLevelTitle() != null
                && !accessLevelRequestDto.getAccessLevelTitle().isBlank()) {
            AccessLevelResponseDto found = accessLevelService.findAccessLevelByAccessLevelTitle(accessLevelRequestDto.getAccessLevelTitle());
            if (found != null && found.getId() != null) {
                accessLevels = List.of(found);
            } else {
                accessLevels = List.of();
            }
        } else {
            accessLevels = accessLevelService.findAll();
        }

        model.addAttribute("accessLevels", accessLevels);
        model.addAttribute("accessLevelRequestDto", accessLevelRequestDto);
        model.addAttribute("mode", "search");
        return "access-level";
    }

    @PostMapping("/save")
    public String saveAccessLevel(@ModelAttribute("accessLevelRequestDto") AccessLevelRequestDto accessLevelRequestDto,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        try {
            accessLevelService.save(accessLevelRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "سطح دسترسی با موفقیت ذخیره شد");
            return "redirect:/access-level/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("accessLevels", accessLevelService.findAll());
            model.addAttribute("accessLevelRequestDto", accessLevelRequestDto);
            model.addAttribute("mode", "add");
            return "access-level";
        }
    }

    @PostMapping("/update")
    public String updateAccessLevel(@ModelAttribute("accessLevelRequestDto") AccessLevelRequestDto accessLevelRequestDto,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        try {
            accessLevelService.update(accessLevelRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "سطح دسترسی با موفقیت ویرایش شد");
            return "redirect:/access-level/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("accessLevels", accessLevelService.findAll());
            model.addAttribute("accessLevelRequestDto", accessLevelRequestDto);
            model.addAttribute("mode", "edit");
            return "access-level";
        }
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public AccessLevelResponseDto getAccessLevelById(@PathVariable Long id) {
        return accessLevelService.findById(id);
    }
}