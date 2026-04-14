package com.example.xiaoqu__wuyeguanliit.service;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.example.xiaoqu__wuyeguanliit.config.AlipayConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.Map;

@Service
public class AlipayService {

    @Autowired
    private AlipayConfig alipayConfig;

    @Value("${alipay.sandbox.enabled:true}")
    private boolean sandboxEnabled;

    private AlipayClient alipayClient;

    @PostConstruct
    public void init() {
        if (sandboxEnabled) {
            try {
                alipayClient = new DefaultAlipayClient(
                    alipayConfig.getGatewayUrl(),
                    alipayConfig.getAppId(),
                    alipayConfig.getPrivateKey(),
                    "JSON",
                    "UTF-8",
                    alipayConfig.getAlipayPublicKey(),
                    "RSA2"
                );
                System.out.println("支付宝沙箱环境初始化成功");
            } catch (Exception e) {
                System.out.println("支付宝沙箱环境初始化失败：" + e.getMessage());
                sandboxEnabled = false;
            }
        }
    }

    public String createPaymentQRCode(Integer billId, String billNo, BigDecimal amount, String subject) {
        if (alipayClient == null) {
            throw new RuntimeException("支付宝支付暂不可用，请稍后再试");
        }

        try {
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setReturnUrl(alipayConfig.getReturnUrl());
            request.setNotifyUrl(alipayConfig.getNotifyUrl());

            String bizContent = String.format(
                "{\"out_trade_no\":\"%s\",\"product_code\":\"FAST_INSTANT_TRADE_PAY\",\"total_amount\":\"%.2f\",\"subject\":\"%s\"}",
                billNo, amount, subject
            );
            request.setBizContent(bizContent);

            AlipayTradePagePayResponse response = alipayClient.pageExecute(request);

            if (response.isSuccess()) {
                System.out.println("支付宝QR码创建成功，订单号：" + billNo);
                return response.getBody();
            } else {
                throw new RuntimeException("支付宝支付创建失败：" + response.getMsg());
            }
        } catch (Exception e) {
            throw new RuntimeException("支付宝支付异常：" + e.getMessage());
        }
    }

    public boolean verifySignature(Map<String, String> params) {
        try {
            return AlipaySignature.rsaCheckV1(
                params,
                alipayConfig.getAlipayPublicKey(),
                "UTF-8",
                "RSA2"
            );
        } catch (AlipayApiException e) {
            System.out.println("支付宝签名验证异常：" + e.getErrMsg());
            return false;
        }
    }

    public AlipayTradeQueryResponse queryPayment(String tradeNo) {
        if (alipayClient == null) {
            return null;
        }

        try {
            AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
            request.setBizContent(String.format("{\"out_trade_no\":\"%s\"}", tradeNo));
            return alipayClient.execute(request);
        } catch (AlipayApiException e) {
            System.out.println("支付宝交易查询异常：" + e.getErrMsg());
            throw new RuntimeException("支付宝交易查询异常：" + e.getErrMsg());
        }
    }

    public boolean isSandboxEnabled() {
        return sandboxEnabled;
    }
}