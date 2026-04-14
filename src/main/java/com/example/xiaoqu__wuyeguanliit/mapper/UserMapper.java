package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    User findByUsername(String username);
    User selectById(Integer userId);
    List<User> selectAll();
    int insert(User user);
    int update(User user);
    int deleteById(Integer userId);
    int countByUsername(String username);
    int countByPhone(@Param("phone") String phone);
    int countByPhoneExcludeSelf(@Param("phone") String phone, @Param("userId") Integer userId);
    int countByIdCard(@Param("idCard") String idCard);
    int countByIdCardExcludeSelf(@Param("idCard") String idCard, @Param("userId") Integer userId);
    int countAll();
    List<User> searchByRealName(String realName);
}
