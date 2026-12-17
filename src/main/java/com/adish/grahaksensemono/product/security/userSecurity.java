package com.adish.grahaksensemono.product.security;

import com.adish.grahaksensemono.seller.Dto.SellerResponseDto;
import com.adish.grahaksensemono.seller.service.SellerService;
import com.adish.grahaksensemono.user.Dto.UserResponseDto;
import com.adish.grahaksensemono.user.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class userSecurity {
    private SellerService sellerService;
    private UserService userService;

    public userSecurity(SellerService sellerService, UserService userService) {
        this.sellerService = sellerService;
        this.userService = userService;
    }

    public boolean isSellerVerified(Authentication authentication){
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        String userName = authentication.getName();
        UserResponseDto userByUserName = userService.getUserByUserName(userName);
        SellerResponseDto sellerByUserId = sellerService.getSellerByUserId(userByUserName.getId());
        return sellerByUserId !=null && sellerByUserId.isVarify();
    }

    public boolean isSellerActive(Authentication authentication){

        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        String userName = authentication.getName();
        UserResponseDto userByUserName = userService.getUserByUserName(userName);
        SellerResponseDto sellerByUserId = sellerService.getSellerByUserId(userByUserName.getId());
        return sellerByUserId !=null && sellerByUserId.isStatus();
    }
}
