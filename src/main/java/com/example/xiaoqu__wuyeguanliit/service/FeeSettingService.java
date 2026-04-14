package com.example.xiaoqu__wuyeguanliit.service;

import com.example.xiaoqu__wuyeguanliit.entity.FeeSetting;
import com.example.xiaoqu__wuyeguanliit.mapper.FeeSettingMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FeeSettingService {
    @Autowired
    private FeeSettingMapper feeSettingMapper;

    public List<FeeSetting> getAllFeeSettings() {
        return feeSettingMapper.selectAll();
    }

    public FeeSetting getFeeSettingByFeeType(String feeType) {
        return feeSettingMapper.selectByFeeType(feeType);
    }

    public FeeSetting getFeeSettingById(Integer id) {
        return feeSettingMapper.selectById(id);
    }

    public int createFeeSetting(FeeSetting feeSetting) {
        return feeSettingMapper.insert(feeSetting);
    }

    public int updateFeeSetting(FeeSetting feeSetting) {
        return feeSettingMapper.update(feeSetting);
    }

    public int deleteFeeSetting(Integer id) {
        return feeSettingMapper.deleteById(id);
    }

    public BigDecimal calculateAmount(String feeType, BigDecimal quantity, BigDecimal area) {
        FeeSetting feeSetting = feeSettingMapper.selectByFeeType(feeType);
        if (feeSetting == null || feeSetting.getStatus() == 0) {
            return BigDecimal.ZERO;
        }

        if (feeSetting.getIsFixed() == 1) {
            return feeSetting.getUnitPrice();
        } else {
            if ("property".equals(feeType) && area != null) {
                return area.multiply(feeSetting.getUnitPrice());
            } else if (quantity != null) {
                return quantity.multiply(feeSetting.getUnitPrice());
            }
            return BigDecimal.ZERO;
        }
    }
}
