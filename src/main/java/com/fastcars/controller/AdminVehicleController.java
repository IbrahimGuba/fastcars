package com.fastcars.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fastcars.model.Vehicle;
import com.fastcars.model.VehicleForm;
import com.fastcars.service.BrandService;
import com.fastcars.service.VehicleAdminService;

@Controller
@RequestMapping("/admin/vehicles")
public class AdminVehicleController {

    private final VehicleAdminService vehicleService;
    private final BrandService brandService;

    public AdminVehicleController(VehicleAdminService vehicleService, BrandService brandService) {
        this.vehicleService = vehicleService;
        this.brandService = brandService;
    }

    // ?add shows the empty form, ?edit=3 shows vehicle 3 in the form. Both open the dialog
    @GetMapping
    public String list(@RequestParam(required = false) String add,
                       @RequestParam(required = false) Long edit, Model model) {
        VehicleForm form = null;
        if (add != null) {
            form = VehicleForm.blank();
        }
        if (edit != null) {
            Vehicle vehicle = vehicleService.findById(edit);
            if (vehicle != null) {
                form = VehicleForm.of(vehicle);
            }
        }
        return page(model, form, null);
    }

    // One handler for both Add and Edit: the hidden "id" field is empty when adding
    @PostMapping("/save")
    public String save(@ModelAttribute("form") VehicleForm form, Model model) {
        try {
            vehicleService.save(form);
            return "redirect:/admin/vehicles";
        } catch (IllegalArgumentException e) {
            return page(model, form, e.getMessage());   // show the list again with the dialog open
        }
    }

    @PostMapping("/{id}/status")
    public String setStatus(@PathVariable Long id, @RequestParam String status) {
        vehicleService.setStatus(id, status);
        return "redirect:/admin/vehicles";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            vehicleService.delete(id);
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("pageError", e.getMessage());
        }
        return "redirect:/admin/vehicles";
    }

    // form == null means the dialog stays closed
    private String page(Model model, VehicleForm form, String error) {
        List<Vehicle> vehicles = vehicleService.findAll();
        long maintenance = vehicles.stream().filter(v -> v.getStatus().equals("MAINTENANCE")).count();
        long average = Math.round(vehicles.stream().mapToInt(Vehicle::getDailyRate).average().orElse(0));

        model.addAttribute("vehicles", vehicles);
        model.addAttribute("availableCount", vehicles.size() - maintenance);
        model.addAttribute("maintenanceCount", maintenance);
        model.addAttribute("averageRate", average);
        model.addAttribute("brands", brandService.findAll());

        // The dropdown choices of the form
        model.addAttribute("categories", List.of("Economy", "SUV", "Van", "Sedan", "Luxury"));
        model.addAttribute("cities", List.of("Lagos", "Abuja", "Port Harcourt"));
        model.addAttribute("transmissions", List.of("Automatic", "Manual"));
        model.addAttribute("fuels", List.of("Petrol", "Diesel", "Hybrid", "Electric"));

        model.addAttribute("form", form);
        model.addAttribute("dialogError", error);
        return "admin/vehicles";
    }
}