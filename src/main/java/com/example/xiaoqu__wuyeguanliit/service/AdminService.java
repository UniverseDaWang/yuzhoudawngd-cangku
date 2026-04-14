package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.dto.LoginRequest;
import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import com.example.xiaoqu__wuyeguanliit.mapper.AdminMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private AdminMapper adminMapper;

    public Admin login(LoginRequest request) {
        Admin admin = adminMapper.findByUsername(request.getUsername());
        if (admin != null && admin.getPassword().equals(request.getPassword())) {
            if (admin.getStatus() == 0) {
                throw new RuntimeException("账号已被禁用");
            }
            return admin;
        }
        return null;
    }

    public List<Admin> getAllAdmins() {
        return adminMapper.selectAll();
    }

    public int createAdmin(Admin admin) {
        admin.setCreateTime(java.time.LocalDateTime.now());
        return adminMapper.insert(admin);
    }

    public int deleteAdmin(Integer adminId) {
        return adminMapper.deleteById(adminId);
    }

    public Admin getAdminById(Integer adminId) {
        return adminMapper.selectById(adminId);
    }

    public int updateAdmin(Admin admin) {
        return adminMapper.update(admin);
    }
}
