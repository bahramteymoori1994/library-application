package com.example.library.controllers;

import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.services.interfaces.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/role")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping({"", "/", "/list"})
    public String listRoles(Model model) {
        List<RoleResponseDto> roles = roleService.findAll();
        model.addAttribute("roles", roles);
        model.addAttribute("roleRequestDto", new RoleRequestDto());
        model.addAttribute("mode", "list");
        return "role";
    }

    @PostMapping("/search")
    public String searchRoles(@ModelAttribute("roleRequestDto") RoleRequestDto roleRequestDto,
                              Model model) {
        List<RoleResponseDto> roles = roleService.findAllRolesSpecification(roleRequestDto);
        model.addAttribute("roles", roles);
        model.addAttribute("roleRequestDto", roleRequestDto);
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
            model.addAttribute("roles", roleService.findAll());
            model.addAttribute("roleRequestDto", roleRequestDto);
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
            model.addAttribute("roles", roleService.findAll());
            model.addAttribute("roleRequestDto", roleRequestDto);
            model.addAttribute("mode", "edit");
            return "role";
        }
    }
    
    @GetMapping("/api/{id}")
    @ResponseBody
    public RoleResponseDto getRoleById(@PathVariable Long id) {
        return roleService.findById(id);
    }
}