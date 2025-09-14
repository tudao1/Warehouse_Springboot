package org.example.warehouselogistics.controller;

import org.example.warehouselogistics.entity.User;
import org.example.warehouselogistics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {


    @GetMapping("/index")
    public String showIndexPage() {
        return "index";
    }
}