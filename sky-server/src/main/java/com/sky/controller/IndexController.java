package com.sky.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 首页控制器
 */
@RestController
public class IndexController {

    /**
     * 根路径访问
     * @return
     */
    @GetMapping("/")
    public Map<String, Object> index() {
        Map<String, Object> result = new HashMap<>();
        result.put("name", "苍穹外卖系统");
        result.put("version", "1.0.0");
        result.put("status", "running");
        result.put("api-doc", "http://localhost:8080/doc.html");
        result.put("message", "欢迎使用苍穹外卖系统，请访问 /doc.html 查看接口文档");
        return result;
    }
}
