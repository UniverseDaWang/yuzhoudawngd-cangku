package com.example.xiaoqu__wuyeguanliit.mapper;

import com.example.xiaoqu__wuyeguanliit.entity.SystemConfig;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface SystemConfigMapper {
    List<SystemConfig> selectAll();
    SystemConfig selectById(Integer configId);
    SystemConfig selectByKey(String configKey);
    int insert(SystemConfig config);
    int update(SystemConfig config);
    int deleteById(Integer configId);
    List<SystemConfig> selectByType(String configType);
}
