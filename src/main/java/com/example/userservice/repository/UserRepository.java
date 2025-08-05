package com.example.userservice.repository;

import com.example.userservice.entities.UserInfo;
import com.example.userservice.entities.UserInfoDto;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository  extends CrudRepository<UserInfo,String> {
        Optional<UserInfo>findByUserId(String userId);
}
