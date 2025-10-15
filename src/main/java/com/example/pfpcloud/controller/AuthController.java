package com.example.pfpcloud.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.example.pfpcloud.common.Result;
import com.example.pfpcloud.pojo.dto.LoginDTO;
import com.example.pfpcloud.pojo.entity.User;
import com.example.pfpcloud.pojo.vo.LoginSuccessVO;
import com.example.pfpcloud.service.UserService;
import com.example.pfpcloud.util.PasswordUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "认证接口", description = "登录接口")
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    @Operation(summary = "统一登录", description = "登录")
    public Result<LoginSuccessVO> login(@Valid @RequestBody LoginDTO dto) {
        // 用户登录
        User user = userService.getByUsername(dto.getUsername());
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        if (!PasswordUtil.simpleMatches(dto.getPassword(), user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        StpUtil.login(user.getId());
        user.setLastLoginTime(LocalDateTime.now());
        userService.updateById(user);

        StpUtil.getSession().set("userId", user.getId());

        // 返回 LoginSuccessVO
        LoginSuccessVO loginSuccessVO = new LoginSuccessVO();
        loginSuccessVO.setToken(StpUtil.getTokenInfo().getTokenValue());
        loginSuccessVO.setUserInfo(user);
        return Result.success(loginSuccessVO);

    }

    @PostMapping("/logout")
    @Operation(summary = "注销登录")
    public Result<String> logout() {
        StpUtil.logout();
        return Result.success("注销成功");
    }
}
