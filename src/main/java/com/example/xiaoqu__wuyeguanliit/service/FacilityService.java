package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.Facility;
import com.example.xiaoqu__wuyeguanliit.mapper.FacilityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacilityService {
    @Autowired
    private FacilityMapper facilityMapper;

    public int createFacility(Facility facility) {
        facility.setCreateTime(java.time.LocalDateTime.now());
        return facilityMapper.insert(facility);
    }

    public Facility getFacilityById(Integer facilityId) {
        return facilityMapper.selectById(facilityId);
    }

    public List<Facility> getAllFacilities() {
        return facilityMapper.selectAll();
    }

    public int updateFacility(Facility facility) {
        facility.setUpdateTime(java.time.LocalDateTime.now());
        return facilityMapper.update(facility);
    }

    public int deleteFacility(Integer facilityId) {
        return facilityMapper.deleteById(facilityId);
    }

    public List<Facility> searchFacilities(String keyword) {
        return facilityMapper.searchFacilities(keyword);
    }

    public List<Facility> getFacilitiesByStatus(String status) {
        return facilityMapper.selectByStatus(status);
    }
}
