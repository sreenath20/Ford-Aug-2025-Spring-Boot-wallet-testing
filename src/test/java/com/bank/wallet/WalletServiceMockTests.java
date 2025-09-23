package com.bank.wallet;

import jakarta.persistence.SqlResultSetMapping;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

@SpringBootTest
public class WalletServiceMockTests {

//    @MockBean
    @MockitoBean
    private WalletRepository walletRepository;
    @Autowired
    private WalletService walletService;
    @Test
    void testGetsUser(){
        // stubbing of proxy object
        Mockito.when(walletRepository.findById(1))
                .thenReturn(Optional.of(new Wallet(1,"new India",5000.0,"Email","Password")));
        Mockito.when(walletRepository.findById(2))
                .thenReturn(Optional.of(new Wallet(2,"new India 2",5000.0,"Email","Password")));

        try {

            Wallet wallet = walletService.getWalletById(2);
            Assertions.assertEquals("new India 2",wallet.getName());

        } catch (WalletNotFoundException e) {
            throw new RuntimeException(e);
        }

    }


}
