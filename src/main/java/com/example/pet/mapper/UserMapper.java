package com.example.pet.mapper;

import com.example.pet.dto.request.UserRequest;
import com.example.pet.dto.response.UserResponse;
import com.example.pet.entity.Users;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public Users toEntity(UserRequest req, String encodedPassword) {
        Users user = new Users();
        user.setEmail(req.getEmail().trim().toLowerCase());
        user.setPassword(encodedPassword);
        user.setFullName(req.getFullName());
        user.setStatus(req.getStatus());
        user.setRole(req.getRole());
        return user;
    }
//    public void update(Users entity, UserRequest req) {
//        if(req.getFullName() != null)
//            entity.setFullName(req.getFullName());
//        if(req.getStatus() != null)
//            entity.setStatus(req.getStatus());
//        if(req.getRole() != null)
//            entity.setRole(req.getRole());
//    }

    // Cập nhật: chỉ merge field có giá trị
    public void update(Users target, UserRequest req, @Nullable String encodedPassword) {
        if (req.getFullName() != null && !req.getFullName().isBlank())
            target.setFullName(req.getFullName());

        if (req.getStatus() != null)
            target.setStatus(req.getStatus());

        if (req.getRole() != null)
            target.setRole(req.getRole());

        // Cho phép đổi email? -> nếu có, chỉ cần set; DB unique sẽ kiểm tra
        if (req.getEmail() != null && !req.getEmail().isBlank())
            target.setEmail(req.getEmail());     // @PreUpdate sẽ normalize

        // Password: chỉ đổi khi có gửi lên
        if (encodedPassword != null && !encodedPassword.isBlank())
            target.setPassword(encodedPassword);
    }

    public UserResponse toResponse(Users entity) {
        UserResponse res = new UserResponse();
        res.setId(entity.getUser_id());
        res.setEmail(entity.getEmail());
        res.setFullName(entity.getFullName());
        res.setStatus(entity.getStatus());
        res.setRole(entity.getRole());
        return res;
    }
}


