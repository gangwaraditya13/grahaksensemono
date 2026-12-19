package com.adish.grahaksensemono.seller.service;

import com.adish.grahaksensemono.seller.Dto.SellerDeleteRequestDto;
import com.adish.grahaksensemono.seller.Dto.SellerRequestDto;
import com.adish.grahaksensemono.seller.Dto.SellerResponseDto;
import com.adish.grahaksensemono.seller.Dto.UpdateSellerDto;

import java.util.List;

public interface SellerService{

    SellerResponseDto createSeller(SellerRequestDto sellerRequestDto);

    SellerResponseDto updateSeller(UpdateSellerDto updateSellerDto);

    SellerResponseDto getSellerById(Long sellerId);

    List<SellerResponseDto> getAllSellers();

    boolean deleteSellerById(SellerDeleteRequestDto deleteRequestDto);

    /// seller verification
    boolean verificationStatusUpdateSeller(long adminId, long userSellerId);

    /// seller block / unblock
    boolean statusUpdateSeller(long adminId, long userSellerId);

    SellerResponseDto getSellerByUserId(Long userId);
}
