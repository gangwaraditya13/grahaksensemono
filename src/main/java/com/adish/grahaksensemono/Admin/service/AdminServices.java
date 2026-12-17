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
    boolean statusUpdateUser(long adminId , long userId);


    /// product related things
    boolean productImageUpdate();

    boolean adminDiscountOnProduct(long adminId);


    /// seller verification
    boolean verificationStatusUpdateSeller(long adminId, long userSellerId);

    /// seller block / unblock
    boolean statusUpdateSeller(long adminId, long userSellerId);


    /// make admin
    boolean makeAdmin(long adminId, long userId);
}
