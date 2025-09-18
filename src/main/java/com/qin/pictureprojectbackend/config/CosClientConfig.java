package com.qin.pictureprojectbackend.config;

import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;
import com.qcloud.cos.region.Region;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "cos.client")//将配置文件（如 application.properties 或 application.yml）中的有该前缀的属性绑定到类的字段上。
@Data
public class CosClientConfig {

    private String host;

    private String secretId;


    private String secretKey;


    private String region;


    private String bucket;
    //在执行任何和 COS 服务相关请求之前，都需要先生成 COSClient 类的对象， COSClient 是调用 COS API 接口的对象
    @Bean
    public COSClient cosClient() {
        // 初始化用户身份信息(secretId, secretKey) ,让腾讯云知道是哪个用户，从而实现访问自己的存储空间。
        COSCredentials cred = new BasicCOSCredentials(secretId, secretKey);
        // 设置bucket的区域, COS地域的简称请参照 https://www.qcloud.com/document/product/436/6224
        ClientConfig clientConfig = new ClientConfig(new Region(region));
        // 生成cos客户端
        return new COSClient(cred, clientConfig);
    }
}
