package com.example.demo;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    // 同时支持 GET/POST
    @RequestMapping("/login")
    public Map<String, Object> login(@RequestBody(required = false) Map<String, String> user) {
        Map<String, Object> res = new HashMap<>();
        if (user == null) {
            res.put("code", 500);
            res.put("msg", "请通过前端页面登录");
            return res;
        }

        String username = user.get("username");
        String password = user.get("password");

        if ("admin".equals(username) && "123456".equals(password)) {
            res.put("code", 200);
            res.put("msg", "登录成功");
        } else {
            res.put("code", 500);
            res.put("msg", "账号或密码错误");
        }
        return res;
    }

    // 同时支持 GET/POST
    @RequestMapping("/register")
    public Map<String, Object> register(@RequestBody(required = false) Map<String, String> user) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("msg", "注册成功");
        return res;
    }
}