package com.nascens.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "nascens.gemini.api-key=chave-ficticia-para-testes"
})
class NascensApiApplicationTests {

    @Test
    void contextLoads() {
    }
}
