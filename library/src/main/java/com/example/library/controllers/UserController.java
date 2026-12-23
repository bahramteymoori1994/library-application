package com.example.library.controllers;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.request.RoleRequestDto;
import com.example.library.model.dtos.request.UserRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.model.dtos.response.RoleResponseDto;
import com.example.library.model.dtos.response.UserResponseDto;
import com.example.library.model.dtos.view.UserViewDto;
import com.example.library.services.interfaces.PersonService;
import com.example.library.services.interfaces.RoleService;
import com.example.library.services.interfaces.UserService;
import com.example.library.services.view.UserPersonViewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    //TODO : table view must be changed

    private final UserService userService;
    private final UserPersonViewService userPersonViewService;
    private final PersonService personService;
    private final RoleService roleService;

    public UserController(UserService userService, UserPersonViewService userPersonViewService, PersonService personService, RoleService roleService) {
        this.userService = userService;
        this.userPersonViewService = userPersonViewService;
        this.personService = personService;
        this.roleService = roleService;
    }

    @GetMapping({"", "/", "/list"})
    public String listUsers(Model model) {
        List<UserViewDto> users = userPersonViewService.findAll();
        model.addAttribute("users", users);
        model.addAttribute("userViewDto", new UserViewDto());
        model.addAttribute("mode", "list");
        return "user";
    }

    @PostMapping("/search")
    public String searchUsers(@ModelAttribute("userViewDto") UserViewDto userViewDto,
                              Model model) {
        List<UserViewDto> users = userPersonViewService.userSearchSpecification(userViewDto);
        model.addAttribute("users", users);
        model.addAttribute("userViewDto", userViewDto);
        model.addAttribute("mode", "search");
        return "user";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("userRequestDto") UserRequestDto userRequestDto,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            userService.save(userRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "کاربر با موفقیت ذخیره شد");
            return "redirect:/user/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("users", userPersonViewService.findAll());
            model.addAttribute("userViewDto", new UserViewDto());
            model.addAttribute("userRequestDto", userRequestDto);
            model.addAttribute("mode", "add");
            return "user";
        }
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute("userRequestDto") UserRequestDto userRequestDto,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            userService.update(userRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "کاربر با موفقیت ویرایش شد");
            return "redirect:/user/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("users", userPersonViewService.findAll());
            model.addAttribute("userViewDto", new UserViewDto());
            model.addAttribute("userRequestDto", userRequestDto);
            model.addAttribute("mode", "edit");
            return "user";
        }
    }

    @GetMapping("/api/persons/search")
    @ResponseBody
    public List<PersonResponseDto> searchPersonsForUser(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String nationalCode) {

        PersonRequestDto filter = new PersonRequestDto();
        filter.setFirstName(firstName);
        filter.setLastName(lastName);
        filter.setNationalCode(nationalCode);

        return personService.personSearchSpecification(filter);
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public UserResponseDto getUserById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/api/person/{id}")
    @ResponseBody
    public PersonResponseDto getPersonForUser(@PathVariable Long id) {
        return personService.findById(id);
    }

    @GetMapping("/api/roles/search")
    @ResponseBody
    public List<RoleResponseDto> searchRolesForUser(
            @RequestParam(required = false) String roleFaName,
            @RequestParam(required = false) String roleEnName) {

        RoleRequestDto filter = new RoleRequestDto();
        filter.setRoleFaName(roleFaName);
        filter.setRoleEnName(roleEnName);

        return roleService.findAllRolesSpecification(filter);
    }
}