package com.depression.service;

import com.depression.entity.User;
import com.depression.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(0);
        user.setStatus(1);
        log.info("用户注册: {}", user.getUsername());
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户名或密码错误"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已被禁用");
        }
        return user;
    }

    public User adminLogin(String username, String password) {
        User user = login(username, password);
        if (user.getRole() != 1) {
            throw new RuntimeException("无管理员权限");
        }
        return user;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public List<User> findByRole(Integer role) {
        return userRepository.findByRole(role);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public User update(User user) {
        User existing = userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        // 只更新允许的字段，不更新密码和角色
        existing.setRealName(user.getRealName());
        existing.setPhone(user.getPhone());
        existing.setGender(user.getGender());
        existing.setAge(user.getAge());
        return userRepository.save(existing);
    }

    public User adminUpdate(User user) {
        User existing = userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        existing.setRealName(user.getRealName());
        existing.setPhone(user.getPhone());
        existing.setGender(user.getGender());
        existing.setAge(user.getAge());
        existing.setStatus(user.getStatus());
        return userRepository.save(existing);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public long count() {
        return userRepository.count();
    }
}
