package com.example.pfpcloud.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.example.pfpcloud.common.Result;
import com.example.pfpcloud.pojo.entity.User;
import com.example.pfpcloud.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户个人中心控制器
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "用户个人中心", description = "用户个人信息管理接口")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    @Operation(summary = "获取个人信息")
    public Result<User> getProfile() {
        Long userId = StpUtil.getLoginIdAsLong();
        User user = userService.getById(userId);
        // 不返回密码
        user.setPassword(null);
        return Result.success(user);
    }

}
