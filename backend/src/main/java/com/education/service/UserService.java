package com.education.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.education.dto.LoginRequest;
import com.education.dto.LoginResponse;
import com.education.dto.RegisterRequest;
import com.education.entity.User;
import com.education.exception.BusinessException;
import com.education.mapper.UserMapper;
import com.education.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.regex.Pattern;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$");

    /**
     * 用户注册
     */
    @Transactional
    public void register(RegisterRequest request) {
        // 验证用户名唯一性
        User existUser = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, request.getUsername())
        );
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }

        // 验证邮箱唯一性
        existUser = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getEmail, request.getEmail())
        );
        if (existUser != null) {
            throw new BusinessException("邮箱已被注册");
        }

        // 验证邮箱格式
        if (!EMAIL_PATTERN.matcher(request.getEmail()).matches()) {
            throw new BusinessException("邮箱格式不正确");
        }

        // 验证密码强度（至少包含字母和数字）
        if (!PASSWORD_PATTERN.matcher(request.getPassword()).matches()) {
            throw new BusinessException("密码强度不足，必须包含字母和数字，长度至少6位");
        }

        // 创建用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        user.setRole(request.getRole());
        user.setStatus(1);

        userMapper.insert(user);
    }

    /**
     * 用户登录
     */
    public LoginResponse login(LoginRequest request) {
        // 认证
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 生成Token
        String token = tokenProvider.generateToken(authentication);

        // 查询用户信息
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, request.getUsername())
        );

        return new LoginResponse(token, user.getUsername(), user.getRole(), user.getNickname());
    }

    /**
     * 根据用户名获取用户
     */
    @org.springframework.cache.annotation.Cacheable(value = "user", key = "#username", unless = "#result == null")
    public User getUserByUsername(String username) {
        return userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, username)
        );
    }

    /**
     * 更新个人信息
     */
    @Transactional
    @org.springframework.cache.annotation.CacheEvict(value = "user", key = "#username")
    public void updateProfile(String username, String nickname, String email) {
        User user = getUserByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        // 如果修改了邮箱，验证邮箱唯一性
        if (email != null && !email.equals(user.getEmail())) {
            User existUser = userMapper.selectOne(
                    new LambdaQueryWrapper<User>().eq(User::getEmail, email)
            );
            if (existUser != null) {
                throw new BusinessException("邮箱已被使用");
            }
            user.setEmail(email);
        }

        if (nickname != null) {
            user.setNickname(nickname);
        }

        userMapper.updateById(user);
    }

    /**
     * 修改密码
     */
    @Transactional
    public void changePassword(String username, String oldPassword, String newPassword) {
        User user = getUserByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        // 验证原密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BusinessException("原密码错误");
        }

        // 验证新密码强度
        if (!PASSWORD_PATTERN.matcher(newPassword).matches()) {
            throw new BusinessException("新密码强度不足，必须包含字母和数字，长度至少6位");
        }

        // 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        userMapper.updateById(user);
    }

    /**
     * 更新头像
     */
    @Transactional
    public void updateAvatar(String username, String avatarPath) {
        User user = getUserByUsername(username);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        user.setAvatar(avatarPath);
        userMapper.updateById(user);
    }
}
