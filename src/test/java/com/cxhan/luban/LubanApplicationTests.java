package com.cxhan.luban;

import com.cxhan.luban.model.enums.LubanSecretKey;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LubanApplicationTests {

    @Test
    void contextLoads() {
        System.out.println(LubanSecretKey.URL);
    }

}
