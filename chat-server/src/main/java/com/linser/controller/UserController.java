package com.linser.controller;

import com.linser.result.Result;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

    /**
     * 用户登录——账号密码
     * @param loginData
     * @return
     */
    @PostMapping("/login/account")
    public Result<Integer> login(@RequestBody Map<String, String> loginData) {
        System.out.println("用户登录");
        String account = loginData.get("account");
        String password = loginData.get("password");
        System.out.println("账号: " + account);
        System.out.println("密码: " + password);


        return Result.success(0);
    }

    /**
     *  用户注册账号
     * @param registerData
     * @return
     */
    @PostMapping("/register")
    public Result<Integer> register(@RequestBody Map<String, String> registerData) {
        log.debug("用户注册");
        System.out.println("用户注册");
        String account = registerData.get("account");
        String password = registerData.get("password");
        System.out.println("账号: " + account);
        System.out.println("密码: " + password);

        return Result.success();
    }

    @PostMapping("/bind/phone/{account}")
    public Result<Integer> bindPhone(
            @PathVariable String account,
            @RequestBody Map<String, String> registerData) {
        System.out.println("用户绑定手机号");
        String phone = registerData.get("phone");

        System.out.println("账号: " + account);
        System.out.println("手机号: " + phone);

        return Result.success();
    }
}
