package com.capskick.springairway.repository;

import com.capskick.springairway.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    // Tìm user bằng email (để đăng nhập)
    Optional<AppUser> findByEmail(String email);

    // Kiểm tra email đã tồn tại chưa (để đăng ký)
    Boolean existsByEmail(String email);
}
