package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.Facility;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface FacilityMapper {
    int insert(Facility facility);
    int update(Facility facility);
    Facility selectById(Integer facilityId);
    List<Facility> selectAll();
    int deleteById(Integer facilityId);
    List<Facility> searchFacilities(String keyword);
    List<Facility> selectByStatus(String status);
}
