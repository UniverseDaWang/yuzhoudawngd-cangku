package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.AnnounceRead;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AnnounceReadMapper {
    int insert(AnnounceRead announceRead);
    int deleteByUserIdAndAnnounceId(@Param("userId") Integer userId, @Param("announceId") Integer announceId);
    int deleteByAnnounceId(@Param("announceId") Integer announceId);
    AnnounceRead findByUserIdAndAnnounceId(@Param("userId") Integer userId, @Param("announceId") Integer announceId);
    int countByUserId(@Param("userId") Integer userId);
}
