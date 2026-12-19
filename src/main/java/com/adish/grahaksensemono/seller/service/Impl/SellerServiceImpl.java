package com.adish.grahaksensemono.seller.service.Impl;

import com.adish.grahaksensemono.product.Dto.ProductResponseDto;
import com.adish.grahaksensemono.product.service.ProductService;
import com.adish.grahaksensemono.seller.Dto.SellerDeleteRequestDto;
import com.adish.grahaksensemono.seller.Dto.SellerRequestDto;
import com.adish.grahaksensemono.seller.Dto.SellerResponseDto;
import com.adish.grahaksensemono.seller.Dto.UpdateSellerDto;
import com.adish.grahaksensemono.seller.Mapper.SellerMapper;
import com.adish.grahaksensemono.seller.entity.Seller;
import com.adish.grahaksensemono.seller.repository.SellerRepository;
import com.adish.grahaksensemono.seller.service.SellerService;
import com.adish.grahaksensemono.user.entity.User;
import com.adish.grahaksensemono.user.service.UserService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;
    private final ProductService productService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public SellerServiceImpl(SellerRepository sellerRepository, SellerMapper sellerMapper, ProductService productService, @Lazy UserService userService, PasswordEncoder passwordEncoder){
        this.sellerRepository = sellerRepository;
        this.sellerMapper = sellerMapper;
        this.productService = productService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public SellerResponseDto createSeller(SellerRequestDto sellerRequestDto) {
        Seller seller = sellerMapper.sellerRequestDtoToSeller(sellerRequestDto);
        try{
            userService.upgradeUserToSeller(sellerRequestDto.getUserId());
            Seller save = sellerRepository.save(seller);
            SellerResponseDto sellerResponseDto = sellerMapper.sellerToSellerResponseDto(save);
            return sellerResponseDto;
        }catch (Exception e){
//            throw new RuntimeException("seller not created : "+e.getMessage());
            return null;
        }
    }

    @Override
    @CachePut(value = "seller", key = "#updateSellerDto.sellerId")
    public SellerResponseDto updateSeller(UpdateSellerDto updateSellerDto) {
        try {
            Seller seller = sellerRepository.findByCompanyName(updateSellerDto.getCompanyName()).orElseThrow();
            boolean change = false;
            if(!updateSellerDto.getCompanyName().trim().equals("")
                    && updateSellerDto.getCompanyName() != null
                    && !updateSellerDto.getCompanyName().trim().equals(seller.getCompanyName())){
                seller.setCompanyName(updateSellerDto.getCompanyName());
                change = true;
            }
            if(!updateSellerDto.getBusinessAddress().trim().equals("")
                    && updateSellerDto.getBusinessAddress() != null
                    && !updateSellerDto.getBusinessAddress().trim().equals(seller.getBusinessAddress())){
                seller.setBusinessAddress(updateSellerDto.getBusinessAddress());
                change = true;
            }
            if(!updateSellerDto.getBusinessPhone().trim().equals("")
                    && updateSellerDto.getBusinessPhone() != null
                    && !updateSellerDto.getBusinessPhone().trim().equals(seller.getBusinessPhone())){
                seller.setBusinessPhone(updateSellerDto.getBusinessPhone());
                change = true;
            }

            if(change){
                seller.setUpdatedAt(LocalDateTime.now());
                sellerRepository.save(seller);
            }

            return sellerMapper.sellerToSellerResponseDto(seller);

        }catch(Exception e){
            return null;
        }

    }

    @Override
    public SellerResponseDto getSellerByUserId(Long userId) {
        try {
            Seller seller = sellerRepository.findByUserId(userId).orElseThrow();
            SellerResponseDto sellerResponseDto = sellerMapper.sellerToSellerResponseDto(seller);
            return sellerResponseDto;
        } catch (Exception e) {

            return null;
        }
    }

    @Override
    @Cacheable(value = "seller", key = "#sellerId")
    public SellerResponseDto getSellerById(Long sellerId) {
        try {
            Seller seller = sellerRepository.findById(sellerId).orElseThrow();
            SellerResponseDto sellerResponseDto = sellerMapper.sellerToSellerResponseDto(seller);
            return sellerResponseDto;
        } catch (Exception e) {

            return null;
        }
    }

    @Override
    public List<SellerResponseDto> getAllSellers() {
        List<Seller> sellerList = sellerRepository.findAll();

        List<SellerResponseDto> sellerResponseDtoList = sellerList.stream().map(seller -> sellerMapper.sellerToSellerResponseDto(seller)).collect(Collectors.toList());
        return sellerResponseDtoList;
    }

    @Transactional
    @Override
    @CacheEvict(value = "seller", key = "#deleteRequestDto.sellerId")
    public boolean deleteSellerById(SellerDeleteRequestDto deleteRequestDto) {
        if(sellerRepository.existsById(deleteRequestDto.getSellerId())){
            try {
                User userByUserId = userService.getUserByUserId(deleteRequestDto.getUserId());
                if(passwordEncoder.matches(deleteRequestDto.getPassword(), userByUserId.getPassword())) {
                    List<ProductResponseDto> productById = productService.getAllProductByUserId(deleteRequestDto.getUserId());
                    productById.forEach(productResponseDto -> productService.deleteProductById(productResponseDto.getId()));
                    sellerRepository.deleteById(deleteRequestDto.getSellerId());
                    userService.demoteSeller(deleteRequestDto.getUserId());
                    return true;
                }else{
                    return false;
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return false;
    }

    @Override
    public boolean verificationStatusUpdateSeller(long adminId, long userSellerId) {
        if( sellerRepository.existsById(userSellerId)
                && userService.userIsAdmin(adminId)){
            Seller seller = sellerRepository.findById(userSellerId).orElseThrow();
            seller.setVerify(!seller.isVerify());
            sellerRepository.save(seller);
            return true;
        }
        return false;
    }

    @Override
    public boolean statusUpdateSeller(long adminId, long userSellerId) {
        if( sellerRepository.existsById(userSellerId)
                && userService.userIsAdmin(adminId)){
            Seller seller = sellerRepository.findById(userSellerId).orElseThrow();
            seller.setStatus(!seller.isStatus());
            sellerRepository.save(seller);
            return true;
        }
        return false;
    }
}
