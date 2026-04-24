package com.re.ex5.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.re.ex5.model.Combo;
import com.re.ex5.repo.ComboRepo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.re.ex5.repo.DishRepo;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@Controller
@RequestMapping("/combo")
public class ComboController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("combo", new Combo());
        model.addAttribute("availableDishes", DishRepo.getAll());
        return "combo-form";
    }

    @GetMapping("/list")
    public String showList(Model model) {
        model.addAttribute("combos", ComboRepo.getAll());
        return "combo-list";
    }

    @PostMapping("/save")
    public String saveCombo(@ModelAttribute("combo") Combo combo,
                            @RequestParam("banner") MultipartFile file,
                            Model model) {

        if (combo.getItemList() == null || combo.getItemList().size() < 2) {
            model.addAttribute("errorMessage", "Siêu Combo phải có ít nhất 2 món ăn để được hưởng ưu đãi!");
            return "combo-form";
        }

        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            combo.setBannerPath(fileName);
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(combo);
            System.out.println("=== Dữ liệu Combo mới nhận ===\n" + jsonOutput);
        } catch (JsonProcessingException e) {
            System.err.println("Lỗi parse JSON: " + e.getMessage());
        }

        ComboRepo.add(combo);

        return "redirect:/combo/list";
    }
}
