package com.example.library.controllers;

import com.example.library.model.dtos.request.PersonRequestDto;
import com.example.library.model.dtos.response.PersonResponseDto;
import com.example.library.services.interfaces.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/person")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping({"", "/", "/list"})
    public String listPeople(Model model) {
        List<PersonResponseDto> people = personService.findAllPeopleLimitByTen();
        model.addAttribute("people", people);
        model.addAttribute("personRequestDto", new PersonRequestDto());
        model.addAttribute("mode", "list"); // برای نمایش جدول
        return "person"; // person.html در templates
    }

    @PostMapping("/search")
    public String searchPeople(@ModelAttribute("personRequestDto") PersonRequestDto personRequestDto,
                               Model model) {
        List<PersonResponseDto> people = personService.personSearchSpecification(personRequestDto);
        model.addAttribute("people", people);
        model.addAttribute("personRequestDto", personRequestDto);
        model.addAttribute("mode", "search");
        return "person";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("personRequestDto", new PersonRequestDto());
        model.addAttribute("people", personService.findAllPeopleLimitByTen());
        model.addAttribute("mode", "add");
        return "person";
    }

    @PostMapping("/save")
    public String savePerson(@ModelAttribute("personRequestDto") PersonRequestDto personRequestDto,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            personService.save(personRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "شخص با موفقیت ذخیره شد");
            return "redirect:/person/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("people", personService.findAllPeopleLimitByTen());
            model.addAttribute("mode", "add");
            return "person";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        PersonResponseDto person = personService.findById(id);
        PersonRequestDto dto = new PersonRequestDto();

        fillPersonRequestDto(person, dto);

        model.addAttribute("personRequestDto", dto);
        model.addAttribute("people", personService.findAllPeopleLimitByTen());
        model.addAttribute("mode", "edit");
        return "person";
    }

    @PostMapping("/update")
    public String updatePerson(@ModelAttribute("personRequestDto") PersonRequestDto personRequestDto,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            personService.update(personRequestDto);
            redirectAttributes.addFlashAttribute("successMessage", "شخص با موفقیت ویرایش شد");
            return "redirect:/person/list";
        } catch (Exception ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("people", personService.findAllPeopleLimitByTen());
            model.addAttribute("mode", "edit");
            return "person";
        }
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public PersonResponseDto getPersonById(@PathVariable Long id) {
        return personService.findById(id);
    }

    private void fillPersonRequestDto(PersonResponseDto personResponseDto, PersonRequestDto personRequestDto) {
        if( personRequestDto != null && personResponseDto != null ) {
            personRequestDto.setId(personResponseDto.getId());
            personRequestDto.setFirstName(personResponseDto.getFirstName());
            personRequestDto.setLastName(personResponseDto.getLastName());
            personRequestDto.setNationalCode(personResponseDto.getNationalCode());
            personRequestDto.setIdentityNumber(personResponseDto.getIdentityNumber());
            personRequestDto.setBirthPlace(personResponseDto.getBirthPlace());
            personRequestDto.setFatherName(personResponseDto.getFatherName());
            personRequestDto.setBirthDate(personResponseDto.getBirthDate());
            personRequestDto.setGender(personResponseDto.getGender());
            personRequestDto.setPhone(personResponseDto.getPhone());
            personRequestDto.setPhoneNumber(personResponseDto.getPhoneNumber());
            personRequestDto.setMarriageStatus(personResponseDto.getMarriageStatus());
            personRequestDto.setMilitaryServiceStatus(personResponseDto.getMilitaryServiceStatus());
            personRequestDto.setVersion(personRequestDto.getVersion());
        }
    }
}