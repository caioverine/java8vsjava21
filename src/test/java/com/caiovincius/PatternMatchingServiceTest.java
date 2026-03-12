package com.caiovincius;

import com.caiovincius.service.PatternMatchingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class PatternMatchingServiceTest {

    @Autowired
    private PatternMatchingService service;

    @Test
    public void testDemonstraPatternMatching() {
        String resultado = service.demonstrarPatternMatching();
        assertThat(resultado).contains("Usuário adulto");
    }
}