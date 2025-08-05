package com.example.userservice.deserializer;

import com.example.userservice.entities.UserInfoDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.serialization.Deserializer;

import java.nio.ByteBuffer;
import java.util.Map;

public class UserInfoDeserializer implements Deserializer<UserInfoDto> {
    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        Deserializer.super.configure(configs, isKey);
    }

    @Override
    public UserInfoDto deserialize(String s, byte[] arg1) {
        ObjectMapper objectMapper =new ObjectMapper();
        UserInfoDto user =null;
        try{
            user = objectMapper.readValue(arg1, UserInfoDto.class);
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("CAN NOT DESERIALIZED");

        }
        return user;
    }


    @Override
    public void close() {
        Deserializer.super.close();
    }
}
