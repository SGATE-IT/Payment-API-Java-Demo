package com.gccpay;

/**
 * Demo 配置常量
 * <p>
 * 在接入前，请将以下配置替换为您的实际商户信息：
 * - MERCHANT_ID        : 商户号，由平台分配
 * - MERCHANT_KEY_ID    : 密钥ID，由平台分配
 * - MERCHANT_PRIVATE_KEY : 商户RSA私钥（PKCS8格式），用于对请求报文签名
 * - PLATFORM_PUBLIC_KEY  : 平台RSA公钥（X509格式），需在管理平台配置，用于验证响应签名
 * - AES_KEY            : AES密钥（32位十六进制字符串），由平台提供，用于报文体的加解密
 * </p>
 */
public class DemoConfig {

    /** 商户号 */
    public static final String MERCHANT_ID = "";

    /** 密钥ID */
    public static final String MERCHANT_KEY_ID = "";

    /**
     * 商户RSA私钥（PKCS8格式）
     * 用途：对每次请求报文进行 SHA256withRSA 签名，放入请求头 signature
     */
    public static final String MERCHANT_PRIVATE_KEY = "";

    /**
     * 平台RSA公钥（X509格式）
     * 用途：验证平台响应报文的签名，确保数据来源可信
     */
    public static final String PLATFORM_PUBLIC_KEY = "";

    /**
     * AES密钥（平台提供的32位十六进制字符串）
     * 用途：使用 AES/CBC/PKCS5Padding 对请求体进行加密，对响应体 data 字段进行解密
     */
    public static final String AES_KEY = "";

    /** API 基础地址（开发环境） */
    public static final String API_BASE_URL = "https://api-dev.gccpay.cn/pay/merchant";
}
