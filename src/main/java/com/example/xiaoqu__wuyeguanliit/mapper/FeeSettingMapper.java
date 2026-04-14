package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.FeeSetting;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FeeSettingMapper {
    List<FeeSetting> selectAll();
    FeeSetting selectByFeeType(@Param("feeType") String feeType);
    FeeSetting selectById(Integer id);
    int insert(FeeSetting feeSetting);
    int update(FeeSetting feeSetting);
    int deleteById(Integer id);
}
