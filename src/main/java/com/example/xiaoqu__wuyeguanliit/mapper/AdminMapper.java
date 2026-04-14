package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.Admin;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AdminMapper {
    Admin findByUsername(String username);
    Admin selectById(Integer adminId);
    List<Admin> selectAll();
    int insert(Admin admin);
    int update(Admin admin);
    int deleteById(Integer adminId);
}
