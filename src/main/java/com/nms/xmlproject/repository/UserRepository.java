package com.nms.xmlproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nms.xmlproject.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}