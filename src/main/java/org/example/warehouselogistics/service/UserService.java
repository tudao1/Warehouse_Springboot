package org.example.warehouselogistics.service;

import org.example.warehouselogistics.dto.UserCreateDto;
import org.example.warehouselogistics.dto.UserUpdateDto;
import org.example.warehouselogistics.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    List<User> getAllDrivers();// chỉ lấy user có role DRIVER
    List<User> searchByKeyword(String keyword);
    User getUserById(Long id);
    User getUserByEmail(String email);
    User createUser(UserCreateDto dto);
    User updateUser(Long id, UserUpdateDto dto);
    void deleteUser(Long id);
}
