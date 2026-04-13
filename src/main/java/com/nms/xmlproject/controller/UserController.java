package com.nms.xmlproject.controller;

import com.nms.xmlproject.entity.User;
import com.nms.xmlproject.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ 1. Load XML → Save to DB
    @PostMapping("/load")
    public List<User> loadUserFromXML() {
        return userService.saveUserFromXML();
    }

    // ✅ 2. Get all users
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // ✅ 3. Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    /*// ✅ 4. ADD USER (Fix for your error ⭐)
    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }*/

    // ✅ 5. Download Excel
    @GetMapping("/download")
    public ResponseEntity<InputStreamResource> downloadExcel() {

        ByteArrayInputStream file = userService.exportUsersToExcel();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=users.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(file));
    }
}