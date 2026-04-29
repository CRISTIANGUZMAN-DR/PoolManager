package com.cguzman.apps.billar_service.mapper;

import com.cguzman.apps.billar_service.dto.UserRequest;
import com.cguzman.apps.billar_service.dto.UserResponse;
import com.cguzman.apps.billar_service.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequest userRequest){
        return User.builder()
                .name(userRequest.getName())
                .password(userRequest.getPassword())
                .build();
    }


    //Prepara un usuario entidad a un usuario de respuesta
    public UserResponse toResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .password(user.getPassword())
                .build();
    }
}
