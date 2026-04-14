package com.example.xiaoqu__wuyeguanliit.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AlipayConfig {
    
    @Value("${alipay.app-id:}")
    private String appId;
    
    @Value("${alipay.pid:}")
    private String pid;
    
    @Value("${alipay.private-key:}")
    private String privateKey;
    
    @Value("${alipay.alipay-public-key:}")
    private String alipayPublicKey;
    
    @Value("${alipay.notify-url:}")
    private String notifyUrl;
    
    @Value("${alipay.return-url:}")
    private String returnUrl;
    
    @Value("${alipay.gateway-url:https://openapi.alipaydev.com/gateway.do}")
    private String gatewayUrl;
    
    public String getAppId() {
        return appId;
    }
    
    public String getPid() {
        return pid;
    }
    
    public String getPrivateKey() {
        return privateKey;
    }
    
    public String getAlipayPublicKey() {
        return alipayPublicKey;
    }
    
    public String getNotifyUrl() {
        return notifyUrl;
    }
    
    public String getReturnUrl() {
        return returnUrl;
    }
    
    public String getGatewayUrl() {
        return gatewayUrl;
    }
}