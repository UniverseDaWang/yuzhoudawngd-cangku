package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.SystemConfig;
import com.example.xiaoqu__wuyeguanliit.mapper.SystemConfigMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SystemConfigService {
    @Autowired
    private SystemConfigMapper systemConfigMapper;

    public List<SystemConfig> getAllConfigs() {
        return systemConfigMapper.selectAll();
    }

    public SystemConfig getConfigById(Integer configId) {
        return systemConfigMapper.selectById(configId);
    }

    public SystemConfig getConfigByKey(String configKey) {
        return systemConfigMapper.selectByKey(configKey);
    }

    public List<SystemConfig> getConfigsByType(String configType) {
        return systemConfigMapper.selectByType(configType);
    }

    public int updateConfig(SystemConfig config) {
        return systemConfigMapper.update(config);
    }

    public String getConfigValue(String configKey, String defaultValue) {
        SystemConfig config = systemConfigMapper.selectByKey(configKey);
        return config != null ? config.getConfigValue() : defaultValue;
    }
}
