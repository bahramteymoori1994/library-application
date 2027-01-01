package com.example.library.controllers;

import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.response.AccessLevelResponseDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.model.dtos.view.RoleViewDto;
import com.example.library.services.interfaces.AccessLevelService;
import com.example.library.services.interfaces.RoleService;
import com.example.library.services.view.RoleViewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/role")
public class RoleController {

    private final RoleService roleService;
    private final RoleViewService roleViewService;
    private final AccessLevelService accessLevelService;

    public RoleController(RoleService roleService, RoleViewService roleViewService, AccessLevelService accessLevelService) {
        this.roleService = roleService;
        this.roleViewService = roleViewService;
        this.accessLevelService = accessLevelService;
    }

    @GetMapping({"", "/", "/list"})
    public String listRoles(Model model) {
        List<RoleViewDto> roles = roleViewService.findAll();
        model.addAttribute("roles", roles);
        model.addAttribute("roleViewDto", new RoleViewDto());
        model.addAttribute("mode", "list");
        return "role";
    }

    @PostMapping("/search")
    public String searchRoles(@ModelAttribute("roleViewDto") RoleViewDto roleViewDto,
                              Model model) {
        List<RoleViewDto> roles = roleViewService.findAllRolesSpecification(roleViewDto);
        model.addAttribute("roles", roles);
        model.addAttribute("roleViewDto", roleViewDto);
        model.addAttribute("mode", "search");
        return "role";
    }

    @PostMapping("/save")
    public String saveRole(@ModelAttribute("roleRequestDto") RoleRequestDto roleRequestDto,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            roleService.save(roleRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "نقش با موفقیت ذخیره شد");
            return "redirect:/role/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("roles", roleViewService.findAll());
            model.addAttribute("roleViewDto", new RoleViewDto());
            model.addAttribute("mode", "add");
            return "role";
        }
    }

    @PostMapping("/update")
    public String updateRole(@ModelAttribute("roleRequestDto") RoleRequestDto roleRequestDto,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            roleService.update(roleRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "نقش با موفقیت ویرایش شد");
            return "redirect:/role/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("roles", roleViewService.findAll());
            model.addAttribute("roleViewDto", new RoleViewDto());
            model.addAttribute("mode", "edit");
            return "role";
        }
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public RoleResponseDto getRoleById(@PathVariable Long id) {
        return roleService.findById(id);
    }

    @GetMapping("/api/access-levels/search")
    @ResponseBody
    public List<AccessLevelResponseDto> searchAccessLevels(
            @RequestParam(required = false) String accessLevelTitle) {
        if (accessLevelTitle != null && !accessLevelTitle.isBlank()) {
            AccessLevelResponseDto found =
                    accessLevelService.findAccessLevelByAccessLevelTitle(accessLevelTitle);
            if (found != null && found.getId() != null) {
                return List.of(found);
            }
            return List.of();
        }
        return accessLevelService.findAll();
    }
}