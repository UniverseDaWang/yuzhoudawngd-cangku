package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.House;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HouseMapper {
    int insert(House house);
    int update(House house);
    House selectById(Integer houseId);
    List<House> selectByUserId(Integer userId);
    List<House> selectAll();
    int deleteById(Integer houseId);
    List<House> searchHouses(String keyword);
    List<House> searchHousesByOwnerName(String ownerName);
}
