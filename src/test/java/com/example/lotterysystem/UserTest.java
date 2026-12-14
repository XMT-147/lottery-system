package com.example.lotterysystem;

import com.example.lotterysystem.service.UserService;
import com.example.lotterysystem.service.dto.UserDTO;
import com.example.lotterysystem.service.enums.UserIdentityEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/5 0:18
 */
@SpringBootTest
public class UserTest {

    @Autowired
    private UserService userService;
    @Test
    void findBaseUserList(){
        List<UserDTO> userDTOList=userService.findUserInfo(UserIdentityEnum.ADMIN);
        for(UserDTO userDTO:userDTOList){
            System.out.println(userDTO.getUserId()+" "+userDTO.getUserName()+" "+userDTO.getIdentity().name());

        }
    }

}

