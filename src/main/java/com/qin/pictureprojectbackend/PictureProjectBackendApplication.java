package com.qin.pictureprojectbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@MapperScan("com.qin.pictureprojectbackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableConfigurationProperties
@EnableAsync
public class PictureProjectBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PictureProjectBackendApplication.class, args);
    }

}
