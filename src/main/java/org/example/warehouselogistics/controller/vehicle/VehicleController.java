//package org.example.warehouselogistics.controller.vehicle;
//
//import org.example.warehouselogistics.dto.VehicleCreateDto;
//import org.example.warehouselogistics.dto.VehicleUpdateDto;
//import org.example.warehouselogistics.entity.Vehicle;
//import org.example.warehouselogistics.service.DriverService;
//import org.example.warehouselogistics.service.VehicleService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import jakarta.validation.Valid;
//import java.util.List;
//
//@Controller
//@RequestMapping("/vehicles")
//public class VehicleController {
//
//    @Autowired
//    private VehicleService vehicleService;
//
//    @Autowired
//    private DriverService driverService;
//
//    @GetMapping("/list")
//    public String list(Model model, @ModelAttribute("message") String message) {
//        List<Vehicle> vehicles = vehicleService.getAllVehicles();
//        model.addAttribute("vehicles", vehicles);
//        model.addAttribute("message", message);
//        return "vehicle/list";
//    }
//
//    @GetMapping("/create")
//    public String showCreateForm(Model model) {
//        model.addAttribute("vehicle", new VehicleCreateDto());
//        model.addAttribute("drivers", driverService.getAllDrivers());
//        return "vehicle/create";
//    }
//
//    @PostMapping("/create")
//    public String create(@Valid @ModelAttribute("vehicle") VehicleCreateDto dto,
//                         BindingResult result,
//                         RedirectAttributes redirectAttributes,
//                         Model model) {
//        if (result.hasErrors()) {
//            model.addAttribute("drivers", driverService.getAllDrivers());
//            return "vehicle/create";
//        }
//        vehicleService.createVehicle(dto);
//        redirectAttributes.addFlashAttribute("message", "✅ Vehicle created successfully!");
//        return "redirect:/vehicles/list";
//    }
//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Long id, Model model) {
//        Vehicle vehicle = vehicleService.getVehicleById(id);
//        VehicleUpdateDto dto = new VehicleUpdateDto();
//        dto.setLicensePlate(vehicle.getLicensePlate());
//        dto.setType(vehicle.getType());
//        dto.setCapacity(vehicle.getCapacity());
//        dto.setStatus(vehicle.getStatus());
//        if (vehicle.getDriver() != null) {
//            dto.setDriverId(vehicle.getDriver().getId());
//        }
//
//        model.addAttribute("vehicle", dto);
//        model.addAttribute("id", id);
//        model.addAttribute("drivers", driverService.getAllDrivers());
//        return "vehicle/edit";
//    }
//
//    @PostMapping("/edit/{id}")
//    public String update(@PathVariable Long id,
//                         @Valid @ModelAttribute("vehicle") VehicleUpdateDto dto,
//                         BindingResult result,
//                         RedirectAttributes redirectAttributes,
//                         Model model) {
//        if (result.hasErrors()) {
//            model.addAttribute("drivers", driverService.getAllDrivers());
//            return "vehicle/edit";
//        }
//        vehicleService.updateVehicle(id, dto);
//        redirectAttributes.addFlashAttribute("message", "✅ Vehicle updated successfully!");
//        return "redirect:/vehicles/list";
//    }
//
//    @GetMapping("/delete/{id}")
//    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
//        vehicleService.deleteVehicle(id);
//        redirectAttributes.addFlashAttribute("message", "🗑 Vehicle deleted successfully!");
//        return "redirect:/vehicles/list";
//    }
//}
