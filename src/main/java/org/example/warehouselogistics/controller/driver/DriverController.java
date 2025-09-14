package org.example.warehouselogistics.controller.driver;

import org.example.warehouselogistics.dto.DriverCreateDto;
import org.example.warehouselogistics.dto.DriverLocationDto;
import org.example.warehouselogistics.dto.DriverUpdateDto;
import org.example.warehouselogistics.entity.Driver;
import org.example.warehouselogistics.entity.User;
import org.example.warehouselogistics.entity.Warehouse;
import org.example.warehouselogistics.service.DriverService;
import org.example.warehouselogistics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @Autowired
    private UserService userService;

    /** Danh sách driver */
    @GetMapping("/list")
    public String listDrivers(Model model, @ModelAttribute("message") String message,@RequestParam(required = false) String keyword) {
//        List<Driver> drivers = driverService.getAllDrivers();
        List<Driver> drivers = driverService.searchByKeyword(keyword);
        model.addAttribute("drivers", drivers);
        model.addAttribute("message", message);
        model.addAttribute("keyword", keyword);
        return "driver/list";
    }

    /** Form tạo driver */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("driver", new DriverCreateDto());
        model.addAttribute("users", userService.getAllDrivers()); // chỉ lấy user có role = DRIVER
        return "driver/create";
    }

    /** Xử lý tạo driver */
    @PostMapping("/create")
    public String createDriver(@Valid @ModelAttribute("driver") DriverCreateDto dto,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "driver/create";
        }
        driverService.createDriver(dto);
        redirectAttributes.addFlashAttribute("message", "✅ Driver created successfully!");
        return "redirect:/drivers/list";
    }

    /** Form chỉnh sửa driver */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Driver driver = driverService.getDriverById(id);

        DriverUpdateDto dto = new DriverUpdateDto();
        dto.setUserId(driver.getUser().getId());
        dto.setCurrentLat(driver.getCurrentLat());
        dto.setCurrentLng(driver.getCurrentLng());
        dto.setScore(driver.getScore());
        dto.setStatus(driver.getStatus());

        model.addAttribute("driver", dto);
        model.addAttribute("id", id);
        model.addAttribute("users", userService.getAllDrivers());
        return "driver/edit";
    }

    /** Xử lý update driver */
    @PostMapping("/edit/{id}")
    public String updateDriver(@PathVariable Long id,
                               @Valid @ModelAttribute("driver") DriverUpdateDto dto,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "driver/edit";
        }
        driverService.updateDriver(id, dto);
        redirectAttributes.addFlashAttribute("message", "✅ Driver updated successfully!");
        return "redirect:/drivers/list";
    }

    /** Xóa driver */
    @GetMapping("/delete/{id}")
    public String deleteDriver(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        driverService.deleteDriver(id);
        redirectAttributes.addFlashAttribute("message", "🗑 Driver deleted successfully!");
        return "redirect:/drivers/list";
    }
    /** Hiển thị bản đồ vị trí các tài xế */
    @GetMapping("/map")
    public String showDriverMap(Model model) throws Exception {
        List<Driver> drivers = driverService.getAllDrivers();

        // Convert sang DTO để tránh lỗi Hibernate Lazy
        List<DriverLocationDto> driverDtos = drivers.stream().map(d ->
                new DriverLocationDto(
                        d.getId(),
                        (d.getUser() != null ? d.getUser().getFullName() : "N/A"),
                        d.getCurrentLat(),
                        d.getCurrentLng(),
                        d.getStatus(),
                        d.getScore()
                )
        ).toList();

        // Serialize sang JSON string
        String driversJson = new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(driverDtos);

        model.addAttribute("driversJson", driversJson);
        return "driver/map"; // ⚠️ đảm bảo file map.html nằm trong /templates/driver/
    }


}
