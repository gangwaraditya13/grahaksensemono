package com.adish.grahaksensemono.cart.security;

import com.adish.grahaksensemono.user.Dto.UserResponseDto;
import com.adish.grahaksensemono.user.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class UserCartSecurity {

    private UserService userService;

    public UserCartSecurity(UserService userService) {
        this.userService = userService;
    }

    public boolean userIsActive(Authentication authentication){
        String userName = authentication.getName();
        UserResponseDto user = userService.getUserByUserName(userName);
        return user.isStatus();
    }

}
