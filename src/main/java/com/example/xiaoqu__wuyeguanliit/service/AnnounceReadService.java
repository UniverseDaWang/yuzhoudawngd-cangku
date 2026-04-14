package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.AnnounceRead;
import com.example.xiaoqu__wuyeguanliit.mapper.AnnounceReadMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AnnounceReadService {
    @Autowired
    private AnnounceReadMapper announceReadMapper;

    public void markAsRead(Integer userId, Integer announceId) {
        AnnounceRead existing = announceReadMapper.findByUserIdAndAnnounceId(userId, announceId);
        if (existing == null) {
            AnnounceRead announceRead = new AnnounceRead();
            announceRead.setUserId(userId);
            announceRead.setAnnounceId(announceId);
            announceRead.setReadTime(LocalDateTime.now());
            announceReadMapper.insert(announceRead);
        }
    }

    public boolean isRead(Integer userId, Integer announceId) {
        return announceReadMapper.findByUserIdAndAnnounceId(userId, announceId) != null;
    }

    public int getReadCountByUserId(Integer userId) {
        return announceReadMapper.countByUserId(userId);
    }

    public void deleteByAnnounceId(Integer announceId) {
        announceReadMapper.deleteByAnnounceId(announceId);
    }
}
