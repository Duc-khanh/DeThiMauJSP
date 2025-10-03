package com.codegym.controller;

import com.codegym.model.Homestay;
import com.codegym.service.CityService;
import com.codegym.service.HomestayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/homestays")
public class HomestayController {

    @Autowired
    private HomestayService homestayService;

    @Autowired
    private CityService cityService;

    @GetMapping
    public String getAllHomestays(Model model) {
        model.addAttribute("homestays", homestayService.getAllHomestays());
        return "list";
    }


    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("homestay", new Homestay());
        model.addAttribute("cities", cityService.getAllCities());
        return "create";
    }
    @GetMapping("/{id}")
    public String viewHomestayDetail(@PathVariable("id") int id, Model model) {
        Homestay homestay = homestayService.getHomestayById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy Homestay với id: " + id));
        model.addAttribute("homestay", homestay);
        return "detail";
    }



    @PostMapping("/create")
    public String createHomestay(@ModelAttribute Homestay homestay) {
        homestayService.saveHomestay(homestay);
        return "redirect:/homestays";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("homestay", homestayService.getHomestayById(id).orElse(new Homestay()));
        model.addAttribute("cities", cityService.getAllCities());
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateHomestay(@PathVariable("id") int id,
                                 @ModelAttribute Homestay homestay) {
        homestay.setMaHomestay(id);
        homestayService.saveHomestay(homestay);
        return "redirect:/homestays";
    }


    @GetMapping("/delete/{id}")
    public String deleteHomestay(@PathVariable("id") int id) {
        homestayService.deleteHomestay(id);
        return "redirect:/homestays";
    }
}
