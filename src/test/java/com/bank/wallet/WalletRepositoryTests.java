package com.bank.wallet;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class WalletRepositoryTests {

    @Autowired
    private WalletRepository walletRepository;

    private List<Wallet> walletList = new ArrayList<>();

    public WalletRepositoryTests() {

        walletList.add(new Wallet(1, "MyName 1", 1000.0, "name1@gmail.com", "123@gmail"));
        walletList.add(new Wallet(2, "MyName 2", 2000.0, "name2@gmail.com", "123@gmail"));
        walletList.add(new Wallet(3, "MyName 3", 3000.0, "name3@gmail.com", "123@gmail"));
        walletList.add(new Wallet(4, "MyName 4", 4000.0, "name4@gmail.com", "123@gmail"));

    }

    @BeforeEach
    void setUpBeroreEachTest(){
            this.walletRepository.saveAll(walletList);
    }

    // get wallets ending with name
    @Test
    void getWalletsEndingWithNameTest(){
        List<Wallet>   walletList1= this.walletRepository.findByBalanceBetween(2000.0,4000.0);

        Assertions.assertEquals(3,walletList1.size());

    }

    @AfterEach
    void cleanUpAfterEachTest(){
        this.walletRepository.deleteAll();
    }
}
