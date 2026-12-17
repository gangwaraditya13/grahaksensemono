package com.adish.grahaksensemono.Admin.service;


import com.adish.grahaksensemono.Admin.Dto.CartResponseDto;
import com.adish.grahaksensemono.Admin.Dto.ProductResponseDto;
import com.adish.grahaksensemono.Admin.Dto.SellerResponseDto;
import com.adish.grahaksensemono.Admin.Dto.UserResponseDto;

import java.util.List;

public interface AdminServices {

    List<UserResponseDto> getAllUsers();

    List<SellerResponseDto> getAllSellers();

    List<ProductResponseDto> getAllProducts();

    List<CartResponseDto> getAllCarts();

    /// user block / unblock
    boolean statusUpdateUser(long userId);


    /// product related things
    boolean productImageUpdate();


    /// seller verification
    boolean verificationStatusUpdateSeller(long userSellerId);

    /// seller block / unblock
    boolean statusUpdateSeller(long userSellerId);


    /// make admin
    boolean makeAdmin(long userId);
}
