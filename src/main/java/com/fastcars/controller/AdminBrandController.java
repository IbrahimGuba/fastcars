package com.fastcars.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fastcars.model.Brand;
import com.fastcars.model.BrandForm;
import com.fastcars.service.BrandService;

@Controller
@RequestMapping("/admin/brands")
public class AdminBrandController {

    private final BrandService brandService;

    public AdminBrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    // ?add shows the empty form, ?edit=3 shows brand 3 in the form. Both open the dialog
    @GetMapping
    public String list(@RequestParam(required = false) String add,
                       @RequestParam(required = false) Long edit, Model model) {
        BrandForm form = null;
        if (add != null) {
            form = BrandForm.blank();
        }
        if (edit != null) {
            Brand brand = brandService.findById(edit);
            if (brand != null) {
                form = BrandForm.of(brand);
            }
        }
        return page(model, form, null);
    }

    // One handler for both Add and Edit: the hidden "id" field is empty when adding
    @PostMapping("/save")
    public String save(@ModelAttribute("form") BrandForm form, Model model) {
        try {
            brandService.save(form.id(), form.name(), form.country(), form.logoUrl(), form.description(), form.status());
            return "redirect:/admin/brands";
        } catch (IllegalArgumentException e) {
            return page(model, form, e.getMessage());   // show the list again with the dialog open
        }
    }

    @PostMapping("/{id}/status")
    public String setStatus(@PathVariable Long id, @RequestParam String status) {
        brandService.setStatus(id, status);
        return "redirect:/admin/brands";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            brandService.delete(id);
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("pageError", e.getMessage());
        }
        return "redirect:/admin/brands";
    }

    // form == null means the dialog stays closed
    private String page(Model model, BrandForm form, String error) {
        List<Brand> brands = brandService.findAll();
        Map<Long, Long> vehicleCounts = new HashMap<>();
        for (Brand brand : brands) {
            vehicleCounts.put(brand.getId(), brandService.countVehicles(brand));
        }

        model.addAttribute("brands", brands);
        model.addAttribute("vehicleCounts", vehicleCounts);
        model.addAttribute("form", form);
        model.addAttribute("dialogError", error);
        return "admin/brands";
    }
}