package com.re.ex5.controller;

import com.re.ex5.model.Dish;
import com.re.ex5.repo.DishRepo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    private final String UPLOAD_PATH = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("")
    public String index() {
        return "redirect:/merchant/dish/search";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @PostMapping("/add")
    public String saveDish(@ModelAttribute("dish") Dish dish,
                           @RequestParam("image") MultipartFile file,
                           Model model) {
        
        if (!file.isEmpty()) {
            String fileName = file.getOriginalFilename();
            String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
            List<String> allowedExtensions = Arrays.asList("jpg", "png", "jpeg");

            if (!allowedExtensions.contains(extension)) {
                model.addAttribute("error", "Định dạng file không hợp lệ! Chỉ chấp nhận JPG, PNG.");
                return "dish-add";
            }

            try {
                File uploadDir = new File(UPLOAD_PATH);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                File destination = new File(UPLOAD_PATH + fileName);
                file.transferTo(destination);
                dish.setImageUrl(fileName);
            } catch (IOException e) {
                model.addAttribute("error", "Lỗi lưu file: " + e.getMessage());
                return "dish-add";
            }
        }

        if (dish.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền không được là số âm!");
            return "dish-add";
        }

        DishRepo.add(dish);
        return "redirect:/merchant/dish/success";
    }

    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống", 25000, "trasua.jpg"));
        return "dish-edit";
    }

    @GetMapping("/search")
    public String showSearchPage(Model model) {
        model.addAttribute("dishes", DishRepo.getAll());
        return "dish-search";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "success";
    }
}