package com.example.canteenwallet.service;

import com.example.canteenwallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount){

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message){
        System.out.println("System Log: " + message);
    }
}
