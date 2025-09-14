package org.example.warehouselogistics.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogoutController {

    @GetMapping("/logout-page")
    public String showLogoutPage(Model model) {
        return "logout"; // Trả về template logout.html
    }
}