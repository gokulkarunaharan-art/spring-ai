package com.gokul.spring_ai_groq;

import com.gokul.spring_ai_groq.service.GroqAiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GroqAiServiceTest {

    @Autowired
    private GroqAiService groqAiService;

    @Test
    public void generateTest(){
        System.out.println(groqAiService.generate("what are the causes and consequences of soil erosion"));
    }
}
