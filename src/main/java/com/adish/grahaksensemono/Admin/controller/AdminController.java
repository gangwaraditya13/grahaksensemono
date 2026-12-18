package com.adish.grahaksensemono.Admin.controller;

import com.adish.grahaksensemono.Admin.Dto.*;
import com.adish.grahaksensemono.Admin.service.AdminServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private AdminServices adminServices;

    public AdminController(AdminServices adminServices) {
        this.adminServices = adminServices;
    }

    @GetMapping("/all/users")
    public ResponseEntity<?> getAllUsers(){
        List<UserResponseDto> allUsers = adminServices.getAllUsers();
        if(allUsers != null){
            return new ResponseEntity<>(allUsers, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/all/selers")
    public ResponseEntity<?> getAllSellers(){
        List<SellerResponseDto> allSellers = adminServices.getAllSellers();
        if(allSellers != null){
            return new ResponseEntity<>(allSellers, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/all/products")
    public ResponseEntity<?> getAllProducts(){
        List<ProductResponseDto> allProducts = adminServices.getAllProducts();
        if(allProducts != null){
            return new ResponseEntity<>(allProducts, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/all/cartr")
    public ResponseEntity<?> getAllCarts(){
        List<CartResponseDto> allCarts = adminServices.getAllCarts();
        if(allCarts != null){
            return new ResponseEntity<>(allCarts, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/user/status")
    public ResponseEntity<?> userBlockOrUnBlock(@RequestBody UserAdminIdDto userAdminIdDto){
        boolean statusStatus = adminServices.statusUpdateUser(userAdminIdDto.getAdminId(), userAdminIdDto.getUserId());
        if(statusStatus){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/seller/status")
    public ResponseEntity<?> sellerBlockOrUnBlock(@RequestBody SellerAdminIdDto sellerAdminIdDto){
        boolean statusStatus = adminServices.statusUpdateSeller(sellerAdminIdDto.getAdminId(), sellerAdminIdDto.getSellerId());
        if(statusStatus){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/seller/verify")
    public ResponseEntity<?> sellerVerify(@RequestBody SellerAdminIdDto sellerAdminIdDto){
        boolean statusStatus = adminServices.verificationStatusUpdateSeller(sellerAdminIdDto.getAdminId(), sellerAdminIdDto.getSellerId());
        if(statusStatus){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/product/discount")
    public ResponseEntity<?> adminDiscount(@RequestBody ProductAdminDiscountDto productAdminDiscountDto){
        boolean status = adminServices.adminDiscountOnProduct(productAdminDiscountDto);
        if(status){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/make/admin")
    public ResponseEntity<?> makeAdmin(@RequestBody ProductAdminDiscountDto productAdminDiscountDto){
        boolean status = adminServices.adminDiscountOnProduct(productAdminDiscountDto);
        if(status){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

}
