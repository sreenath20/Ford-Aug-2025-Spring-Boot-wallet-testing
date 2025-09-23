package com.bank.wallet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.util.AssertionErrors;

// integration test cases for wallet app
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class WalletApplicationTests {

    @LocalServerPort
    int port;
    @Autowired
    private TestRestTemplate testRestTemplate;

    @Test
    void createWalletAndTestBalance() {
        Wallet walletReq = new Wallet(1, "Ford", 45000.0, "email@ford.com", "123@ford");


        ResponseEntity<Wallet> walletResponseEntity = testRestTemplate.postForEntity(
                "http://localhost:" + port + "/wallet", walletReq, Wallet.class);

        Assertions.assertEquals(HttpStatus.OK, walletResponseEntity.getStatusCode());
        Wallet wallet = walletResponseEntity.getBody();
        AssertionErrors.assertNotNull("Wallet object cant be null", wallet);
        Assertions.assertEquals(45000.0, wallet.getBalance());


    }


}
