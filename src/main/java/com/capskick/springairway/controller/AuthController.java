package com.capskick.springairway.controller;

import com.capskick.springairway.dto.AuthResponse;
import com.capskick.springairway.dto.LoginRequest;
import com.capskick.springairway.dto.RegisterRequest;
import com.capskick.springairway.entity.AppUser;
import com.capskick.springairway.repository.AppUserRepository;
import com.capskick.springairway.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Lấy từ SecurityConfig

    @Autowired
    private JwtUtils jwtUtils;

    // 1. API Đăng ký
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        // Kiểm tra email trùng
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email đã được sử dụng!");
        }

        // Tạo user mới
        AppUser newUser = new AppUser();
        newUser.setEmail(request.getEmail());
        newUser.setFullName(request.getFullName());
        // QUAN TRỌNG: Mã hóa mật khẩu trước khi lưu
        newUser.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        newUser.setRole("ROLE_USER"); // Mặc định là User thường
        newUser.setLoyaltyPoints(0);

        userRepository.save(newUser);

        return ResponseEntity.ok("Đăng ký thành công!");
    }

    // 2. API Đăng nhập
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        // Tìm user trong DB
        Optional<AppUser> userOpt = userRepository.findByEmail(request.getEmail());

        // Nếu không thấy user HOẶC mật khẩu sai
        if (userOpt.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOpt.get().getPasswordHash())) {
            return ResponseEntity.status(401).body("Email hoặc mật khẩu không đúng!");
        }

        AppUser user = userOpt.get();

        // Nếu đúng -> Tạo Token
        String token = jwtUtils.generateToken(user.getEmail());

        // Trả về Token + Thông tin user
        return ResponseEntity.ok(new AuthResponse(token, user.getEmail(), user.getRole()));
    }
}