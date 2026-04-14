package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AnnouncementMapper {
    int insert(Announcement announcement);
    int update(Announcement announcement);
    Announcement selectById(Integer announceId);
    List<Announcement> selectAll();
    List<Announcement> selectByTargetType(String targetType);
    int deleteById(Integer announceId);
    List<Announcement> searchAnnouncements(String keyword);
}
