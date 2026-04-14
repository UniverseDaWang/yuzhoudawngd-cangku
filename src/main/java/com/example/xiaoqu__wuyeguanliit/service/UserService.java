package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.dto.LoginRequest;
import com.example.xiaoqu__wuyeguanliit.entity.User;
import com.example.xiaoqu__wuyeguanliit.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public User login(LoginRequest request) {
        User user = userMapper.findByUsername(request.getUsername());
        if (user != null && user.getPassword().equals(request.getPassword())) {
            if (user.getStatus() == 0) {
                throw new RuntimeException("账号已被禁用");
            }
            return user;
        }
        return null;
    }

    public User getUserById(Integer userId) {
        return userMapper.selectById(userId);
    }

    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    public int createUser(User user) {
        return userMapper.insert(user);
    }

    public int updateUser(User user) {
        return userMapper.update(user);
    }

    public int deleteUser(Integer userId) {
        return userMapper.deleteById(userId);
    }

    public boolean isUsernameExists(String username) {
        return userMapper.countByUsername(username) > 0;
    }

    public int getUserCount() {
        return userMapper.countAll();
    }

    public List<User> searchUsersByRealName(String realName) {
        return userMapper.searchByRealName(realName);
    }

    public boolean changePassword(Integer userId, String oldPassword, String newPassword) {
        User user = userMapper.selectById(userId);
        if (user != null && user.getPassword().equals(oldPassword)) {
            user.setPassword(newPassword);
            userMapper.update(user);
            return true;
        }
        return false;
    }

    public String validateUser(User user, Integer excludeUserId) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return "用户名不能为空";
        }
        if (user.getPhone() == null || user.getPhone().trim().isEmpty()) {
            return "电话号码不能为空";
        }
        if (user.getIdCard() == null || user.getIdCard().trim().isEmpty()) {
            return "身份证号不能为空";
        }
        
        String phonePattern = "^1[3-9]\\d{9}$";
        if (!user.getPhone().matches(phonePattern)) {
            return "电话号码格式不正确";
        }
        
        String idCardPattern = "^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dXx]$";
        if (!user.getIdCard().matches(idCardPattern)) {
            return "身份证号格式不正确";
        }
        
        if (excludeUserId == null) {
            if (userMapper.countByUsername(user.getUsername()) > 0) {
                return "用户名已存在";
            }
            if (userMapper.countByPhone(user.getPhone()) > 0) {
                return "电话号码已存在";
            }
            if (userMapper.countByIdCard(user.getIdCard()) > 0) {
                return "身份证号已存在";
            }
        } else {
            if (userMapper.countByUsername(user.getUsername()) > 0) {
                User existing = userMapper.findByUsername(user.getUsername());
                if (existing != null && !existing.getUserId().equals(excludeUserId)) {
                    return "用户名已存在";
                }
            }
            if (userMapper.countByPhoneExcludeSelf(user.getPhone(), excludeUserId) > 0) {
                return "电话号码已存在";
            }
            if (userMapper.countByIdCardExcludeSelf(user.getIdCard(), excludeUserId) > 0) {
                return "身份证号已存在";
            }
        }
        
        return null;
    }
}
