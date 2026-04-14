package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.House;
import com.example.xiaoqu__wuyeguanliit.mapper.HouseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HouseService {
    @Autowired
    private HouseMapper houseMapper;

    public int createHouse(House house) {
        house.setCreateTime(java.time.LocalDateTime.now());
        return houseMapper.insert(house);
    }

    public House getHouseById(Integer houseId) {
        return houseMapper.selectById(houseId);
    }

    public List<House> getHousesByUserId(Integer userId) {
        return houseMapper.selectByUserId(userId);
    }

    public List<House> getAllHouses() {
        return houseMapper.selectAll();
    }

    public int updateHouse(House house) {
        return houseMapper.update(house);
    }

    public int deleteHouse(Integer houseId) {
        return houseMapper.deleteById(houseId);
    }

    public List<House> searchHouses(String keyword) {
        return houseMapper.searchHouses(keyword);
    }

    public List<House> searchHousesByOwnerName(String ownerName) {
        return houseMapper.searchHousesByOwnerName(ownerName);
    }
}
