package com.adish.grahaksensemono.Admin.service.Impl;

import com.adish.grahaksensemono.Admin.Dto.*;
import com.adish.grahaksensemono.Admin.service.AdminServices;
import com.adish.grahaksensemono.cart.service.CartService;
import com.adish.grahaksensemono.product.service.ProductService;
import com.adish.grahaksensemono.seller.service.SellerService;
import com.adish.grahaksensemono.user.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServicesImpl implements AdminServices {

    private UserService userService;
    private SellerService sellerService;
    private ProductService productService;
    private CartService cartService;
    private ModelMapper modelMapper;

    public AdminServicesImpl(UserService userService, SellerService sellerService, ProductService productService, CartService cartService, ModelMapper modelMapper) {
        this.userService = userService;
        this.sellerService = sellerService;
        this.productService = productService;
        this.cartService = cartService;
        this.modelMapper = modelMapper;
    }


    ///get the entity of all type

    @Override
    public List<UserResponseDto> getAllUsers() {
        List<com.adish.grahaksensemono.user.Dto.UserResponseDto> allUsers = userService.getAllUsers();
        return allUsers.stream().map(userResponseDto -> modelMapper.map(userResponseDto, UserResponseDto.class)).toList();
    }

    @Override
    public List<SellerResponseDto> getAllSellers() {
        List<com.adish.grahaksensemono.seller.Dto.SellerResponseDto> allSellers = sellerService.getAllSellers();
        return allSellers.stream().map(sellerResponseDto -> modelMapper.map(sellerResponseDto, SellerResponseDto.class)).toList();
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<com.adish.grahaksensemono.product.Dto.ProductResponseDto> allProduct = productService.getAllProduct();
        return allProduct.stream().map(productResponseDto -> modelMapper.map(productResponseDto, ProductResponseDto.class)).toList();
    }

    @Override
    public List<CartResponseDto> getAllCarts() {
        List<com.adish.grahaksensemono.cart.Dto.CartResponseDto> allCarts = cartService.getAllCarts();
        return allCarts.stream().map(cartResponseDto -> modelMapper.map(cartResponseDto, CartResponseDto.class)).toList();
    }


    @Override
    public boolean statusUpdateUser(long adminId, long userId) {
        return userService.statusUpdateUser(adminId, userId);
    }

    ///add is security needed for 18+ age category
    @Override
    public boolean productImageUpdate() {
        return false;
    }

    @Override
    public boolean adminDiscountOnProduct(ProductAdminDiscountDto productAdminDiscountDto) {
        return productService.adminDiscountOnProduct(productAdminDiscountDto.getAdminId(), productAdminDiscountDto.getProductId(), productAdminDiscountDto.getDiscount());
    }

    @Override
    public boolean verificationStatusUpdateSeller(long adminId, long userSellerId) {
        return sellerService.verificationStatusUpdateSeller(adminId, userSellerId);
    }

    @Override
    public boolean statusUpdateSeller(long adminId, long userSellerId) {
        return sellerService.statusUpdateSeller(adminId, userSellerId);
    }

    @Override
    public boolean makeAdmin(long adminId, long userId) {
        return userService.makeAdmin(adminId, userId);
    }
}
