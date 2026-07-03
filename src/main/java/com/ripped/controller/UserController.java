package com.ripped.controller;

import com.ripped.entity.User;
import com.ripped.service.UserService;
import com.ripped.utils.Res;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 请求的接收和响应的返回
 */
@RestController // 标志为控制层
public class UserController {

    @Resource // 创建 Service 层对象
    private UserService userService;

    // 请求地址 localhost:1314/login
    @RequestMapping("/login") // 登录请求地址
    public Res login(User user) {
        return userService.login(user);

    }
     @RequestMapping("/register")
     public Res reqister(User user) {
         return userService.register(user);
        }
    @RequestMapping("/userList")
    public Res userList() {
        return userService.userList();
    }

    @RequestMapping("/delUser")
    public Res delUser(User user) {
        return userService.delUser(user);
    }

    @RequestMapping("/updUser")
    public Res updUser(User user) {
        return userService.updUser(user);
    }
}