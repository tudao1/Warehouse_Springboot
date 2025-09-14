package org.example.warehouselogistics.controller.admin;

import org.example.warehouselogistics.dto.UserCreateDto;
import org.example.warehouselogistics.dto.UserUpdateDto;
import org.example.warehouselogistics.entity.User;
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
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    /** Danh sách user */
    @GetMapping("/list")
    public String listUsers(Model model, @RequestParam(required = false) String keyword,@ModelAttribute("message") String message) {
        List<User> users = userService.searchByKeyword(keyword);
        model.addAttribute("users", users);
        model.addAttribute("message", message); // Thông báo nếu có
        model.addAttribute("keyword", keyword); // Giữ giá trị keyword để hiển thị trong form
        return "user/list"; // templates/user/list.html
    }

    /** Form tạo user */
    @GetMapping("/create")

    public String showCreateForm(Model model) {
        model.addAttribute("userForm", new UserCreateDto());
        return "user/create";
    }

    /** Xử lý tạo user */
    @PostMapping("/create")
    public String createUser(@Valid @ModelAttribute("userForm") UserCreateDto dto,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "user/create";
        }
        try {
            userService.createUser(dto);
            redirectAttributes.addFlashAttribute("message", "✅ User created successfully!");
        } catch (RuntimeException ex) {
            bindingResult.rejectValue("email", "error.user", ex.getMessage());
            return "user/create";
        }
        return "redirect:/users/list";
    }

    /** Form chỉnh sửa user */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);
        UserUpdateDto dto = new UserUpdateDto();
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());

        model.addAttribute("userForm", dto);
        model.addAttribute("id", id);
        return "user/edit";
    }

    /** Xử lý update user */
    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @Valid @ModelAttribute("userForm") UserUpdateDto dto,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "user/edit";
        }
        userService.updateUser(id, dto);
        redirectAttributes.addFlashAttribute("message", "✅ User updated successfully!");
        return "redirect:/users/list";
    }

    /** Xem chi tiết profile */
    @GetMapping("/profile/{id}")
    public String viewProfile(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("profileUser", user);
        return "user/profile";
    }

    /** Xóa user */
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        userService.deleteUser(id);
        redirectAttributes.addFlashAttribute("message", "🗑 User deleted successfully!");
        return "redirect:/users/list";
    }

    /** Mapping mặc định khi gọi /users -> chuyển về /users/list */
    @GetMapping
    public String redirectToList() {
        return "redirect:/users/list";
    }
}
