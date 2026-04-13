package com.nms.xmlproject.service;

import com.nms.xmlproject.entity.User;
import com.nms.xmlproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private XmlService xmlService;

    @Autowired
    private ExcelService excelService;

    // ✅ 1. XML → DB
    public List<User> saveUserFromXML() {

        List<User> users = xmlService.parseXML();

        return userRepository.saveAll(users);
    }

    // ✅ 2. Get all users (REST API)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ 3. Get user by ID (REST API)
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // ✅ 4. Add user manually (REST API - optional)
    public User addUser(User user) {
        return userRepository.save(user);
    }

    // ✅ 5. Export to Excel
    public ByteArrayInputStream exportUsersToExcel() {
        List<User> users = getAllUsers();
        return excelService.generateExcel(users);
    }
}

/* used for
(Save to Database)
*/