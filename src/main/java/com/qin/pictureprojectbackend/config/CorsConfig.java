package com.qin.pictureprojectbackend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration//@Configuration注解的主要作用是标识一个类为配置类，使其可被启动类扫描
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 覆盖所有请求
        registry.addMapping("/**")
                // 允许发送 Cookie
                .allowCredentials(true)
                // 放行哪些域名（必须用 patterns，否则 * 会和 allowCredentials 冲突）
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .exposedHeaders("*");
    }
}
/*
在软件开发中（尤其是Web开发），**跨域问题**指的是浏览器出于安全考虑，限制网页中的脚本（如JavaScript）向与当前页面**不同源**的服务端发起请求的一种机制。当这种请求发生时，浏览器会阻止脚本接收响应，除非目标服务器明确允许该跨域请求。

## 核心概念解析

1.  **同源策略：**
    *   这是浏览器安全模型的基础规则。
    *   **“源”** 由三个部分组成：**协议 (Protocol)**、**域名 (Domain/Host)**、**端口 (Port)**。
    *   如果两个URL的协议、域名、端口**完全相同**，则它们被视为**同源**。
    *   **示例：**
        *   `https://www.example.com/page1` 和 `https://www.example.com/page2` -> **同源** (协议`https`, 域名`www.example.com`, 端口`443`默认)
        *   `https://www.example.com` 和 `http://www.example.com` -> **不同源** (协议不同：`https` vs `http`)
        *   `https://www.example.com` 和 `https://api.example.com` -> **不同源** (域名不同：`www.example.com` vs `api.example.com`)
        *   `https://www.example.com:80` 和 `https://www.example.com:8080` -> **不同源** (端口不同：`80` vs `8080`)

2.  **什么是跨域请求？**
    *   当一个运行在 `源A` (例如 `https://www.myapp.com`) 上的网页中的JavaScript代码，试图使用 `XMLHttpRequest`、`Fetch API` 等方式向 `源B` (例如 `https://api.data-service.com`) 发起HTTP请求时，就发生了**跨域请求**。

3.  **浏览器如何阻止？**
    *   浏览器会发送实际的请求到目标服务器(`源B`)。
    *   目标服务器处理请求并返回响应。
    *   **但是！** 在脚本(`源A`)尝试读取这个响应之前，浏览器会检查目标服务器(`源B`)返回的响应头中是否包含**特定的、允许`源A`访问的指令**。
    *   如果响应头中没有包含这些允许`源A`访问的指令，浏览器就会**阻止**脚本(`源A`)接收到这个响应，并在浏览器的开发者工具控制台(console)中抛出一个 **CORS (Cross-Origin Resource Sharing) 错误**（最常见的是类似 `Access to fetch at 'https://api.data-service.com/data' from origin 'https://www.myapp.com' has been blocked by CORS policy: No 'Access-Control-Allow-Origin' header is present on the requested resource.`）。

## 为什么要有跨域限制（同源策略）？

*   **核心目的：保护用户安全和隐私。**
*   **防止恶意行为：** 假设没有同源策略：
    *   你登录了银行网站(`https://bank.com`)。
    *   同时你打开了另一个恶意网站(`https://evil.com`)。
    *   恶意网站上的脚本可以悄无声息地向 `https://bank.com/transfer` 发送请求（利用你浏览器中保存的银行登录凭证），试图把你的钱转走，或者窃取你的账户信息。
    *   同源策略阻止了 `evil.com` 的脚本读取 `bank.com` 返回的响应（即使它可能发送了请求），从而大大增加了这种攻击的难度。

## 如何解决跨域问题？

既然跨域是浏览器安全策略，解决方案就需要在**服务端**和/或**开发环境**中进行配置，明确告知浏览器哪些跨域请求是被允许的：

1.  **CORS (Cross-Origin Resource Sharing - 跨域资源共享)： (主流解决方案)**
    *   这是W3C标准，也是现代浏览器支持的**首选**方案。
    *   **原理：** 目标服务器(`源B`)通过在HTTP响应头中添加特定的字段，告诉浏览器哪些来源(`源A`)、哪些HTTP方法、哪些自定义头是被允许访问其资源的。
    *   **关键响应头：**
        *   `Access-Control-Allow-Origin: https://www.myapp.com` (或 `*` 表示允许任何源访问，但使用`*`时不能携带凭证如cookies，且不够安全)
        *   `Access-Control-Allow-Methods: GET, POST, PUT, DELETE` (允许的HTTP方法)
        *   `Access-Control-Allow-Headers: Content-Type, Authorization` (允许客户端携带的自定义请求头)
        *   `Access-Control-Allow-Credentials: true` (允许发送凭据如cookies，此时`Access-Control-Allow-Origin`不能为`*`)
        *   `Access-Control-Max-Age: 86400` (预检请求结果的缓存时间)
    *   **预检请求：** 对于可能对服务器数据产生副作用的复杂请求（如使用`PUT`、`DELETE`方法，或携带自定义头），浏览器会先自动发送一个`OPTIONS`方法的**预检请求**，询问服务器是否允许即将发起的实际跨域请求。服务器通过预检请求的响应头给出许可后，浏览器才会发送真正的请求。

2.  **JSONP (JSON with Padding)： (老旧方法，有局限性和安全风险)**
    *   利用 `<script>` 标签不受同源策略限制的特性。
    *   客户端定义一个回调函数，通过`<script src="https://api.data-service.com/data?callback=myCallback">` 加载资源。
    *   服务器返回的不是纯JSON，而是包裹在回调函数调用中的JSON数据：`myCallback({"key": "value"});`。
    *   **缺点：** 只支持`GET`请求；安全性差（容易遭受XSS攻击）；错误处理困难；不能设置自定义头。

3.  **代理服务器：**
    *   在同源的Web服务器(`源A`)上设置一个代理。
    *   客户端(`源A`)向自己的服务器(`源A`)发起请求：`https://www.myapp.com/proxy?url=https://api.data-service.com/data`。
    *   同源服务器(`源A`)作为中介，向目标服务器(`源B`)发起请求，获取数据，再转发回客户端(`源A`)。
    *   因为服务器到服务器之间没有浏览器的同源策略限制。
    *   **优点：** 完全规避了浏览器的CORS限制。
    *   **缺点：** 增加服务器负载和复杂度；可能引入额外延迟；需要自己维护代理服务器。
    *   **应用场景：** 前端开发环境中常用（如Webpack DevServer的`proxy`配置）；后端服务聚合；访问没有设置CORS头的第三方API。

4.  **其他方法 (较少用或不推荐)：**
    *   **修改`document.domain` (仅限同主域不同子域)：** 将两个页面的`document.domain`设置为相同的父域（如 `a.example.com` 和 `b.example.com` 都设为 `example.com`）。**限制极大且逐渐被废弃。**
    *   **WebSockets：** WebSocket协议本身不受同源策略限制（但服务器仍可基于Origin头做访问控制）。
    *   **`window.postMessage`：** 主要用于不同窗口/iframe之间的通信，不直接用于HTTP API调用。

## 总结

跨域问题是浏览器**同源策略**的结果，旨在保护用户安全。当Web应用的前端代码需要访问不同源的API时，就会遇到此限制。**CORS** 是解决此问题的标准和推荐方案，需要**后端服务器**进行配置以声明允许哪些源的跨域访问。开发人员也可以使用**代理服务器**或（在特定场景下）使用**JSONP**等方法来绕过限制。理解CORS机制及其响应头的含义是解决跨域问题的关键。

 */