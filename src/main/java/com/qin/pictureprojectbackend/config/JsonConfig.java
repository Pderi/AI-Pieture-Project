package com.qin.pictureprojectbackend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.springframework.boot.jackson.JsonComponent;
import org.springframework.context.annotation.Bean;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

/**
 * Spring MVC Json 配置
 */
@JsonComponent
public class JsonConfig {

    /**
     * 添加 Long 转 json 精度丢失的配置
     */
    @Bean
    public ObjectMapper jacksonObjectMapper(Jackson2ObjectMapperBuilder builder) {
        ObjectMapper objectMapper = builder.createXmlMapper(false).build();
        SimpleModule module = new SimpleModule();
        module.addSerializer(Long.class, ToStringSerializer.instance);
        module.addSerializer(Long.TYPE, ToStringSerializer.instance);
        objectMapper.registerModule(module);
        return objectMapper;
    }
}
/*
 * 这段代码是Spring Boot项目中用于配置JSON序列化的组件，主要解决Java Long类型在JSON序列化时可能出现的精度丢失问题。以下是详细解析：
 *
 * 核心作用
 * 解决Long类型精度问题：
 *
 * JavaScript的number类型最大安全整数为9007199254740991（16位），超过此值会丢失精度。
 *
 * Java的Long类型可能超过此范围（如雪花算法生成的19位ID）。
 *
 * 此配置将Long类型序列化为字符串，避免前端接收时精度丢失。
 *
 * 配置范围：
 *
 * Long.class：包装类型（如Long id）
 *
 * Long.TYPE：基本类型（如long id）
 *
 * 代码逻辑解析
 * java
 * @JsonComponent // 声明为Spring Boot的Jackson自定义组件
 * public class JsonConfig {
 *
 *     @Bean
 *     public ObjectMapper jacksonObjectMapper(Jackson2ObjectMapperBuilder builder) {
 *         // 1. 创建默认ObjectMapper（禁用XML）
 *         ObjectMapper objectMapper = builder.createXmlMapper(false).build();
 *
 *         // 2. 注册自定义序列化模块
 *         SimpleModule module = new SimpleModule();
 *         module.addSerializer(Long.class, ToStringSerializer.instance);    // 处理包装类型
 *         module.addSerializer(Long.TYPE, ToStringSerializer.instance);     // 处理基本类型
 *         objectMapper.registerModule(module);
 *
 *         return objectMapper; // 返回配置后的ObjectMapper
 *     }
 * }
 * 关键组件说明
 * 组件	作用
 * ToStringSerializer	Jackson内置序列化器，将数值类型转为字符串
 * SimpleModule	Jackson模块，用于扩展序列化/反序列化规则
 * Jackson2ObjectMapperBuilder	Spring提供的ObjectMapper构造器
 * 使用示例
 * Java对象：
 *
 * java
 * public class User {
 *     private Long id; // 19位ID（如1456789012345678901）
 *     private String name;
 * }
 * 未配置时输出（精度丢失）：
 *
 * json
 * {
 *     "id": 1456789012345678900, // 末尾被四舍五入
 *     "name": "John"
 * }
 * 配置后输出（正确字符串）：
 *
 * json
 * {
 *     "id": "1456789012345678901", // 转为字符串
 *     "name": "John"
 * }
 * 注意事项
 * 前端需兼容：前端需能正确处理字符串形式的数值（如调用BigInt(id)或字符串解析）。
 *
 * 不影响其他类型：仅对Long/long生效，其他类型（如Integer）不受影响。
 *
 * 全局生效：该配置会应用到整个Spring MVC的JSON序列化中。
 *
 * 适用场景：分布式ID（雪花ID）、数据库主键等大数值传递场景。
 */