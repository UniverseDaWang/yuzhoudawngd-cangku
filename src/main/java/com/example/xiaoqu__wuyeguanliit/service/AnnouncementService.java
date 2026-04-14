package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.Announcement;
import com.example.xiaoqu__wuyeguanliit.mapper.AnnouncementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementService {
    @Autowired
    private AnnouncementMapper announcementMapper;

    public int createAnnouncement(Announcement announcement) {
        announcement.setPublishTime(java.time.LocalDateTime.now());
        return announcementMapper.insert(announcement);
    }

    public Announcement getAnnouncementById(Integer announceId) {
        return announcementMapper.selectById(announceId);
    }

    public List<Announcement> getAllAnnouncements() {
        return announcementMapper.selectAll();
    }

    public List<Announcement> getAnnouncementsByTargetType(String targetType) {
        return announcementMapper.selectByTargetType(targetType);
    }

    public int updateAnnouncement(Announcement announcement) {
        return announcementMapper.update(announcement);
    }

    public int deleteAnnouncement(Integer announceId) {
        return announcementMapper.deleteById(announceId);
    }

    public List<Announcement> searchAnnouncements(String keyword) {
        return announcementMapper.searchAnnouncements(keyword);
    }
}
