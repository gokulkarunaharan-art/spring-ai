package com.gokul.spring_ai_groq.controller;

import com.gokul.spring_ai_groq.model.CountryResponseTemplate;
import com.gokul.spring_ai_groq.model.PromptTemplate;
import com.gokul.spring_ai_groq.service.GroqAiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class Controller {

    private final GroqAiService groqAiService;
    private static final String GENERATE_PATH="/ai/generate";

    public Controller(GroqAiService groqAiService) {
        this.groqAiService = groqAiService;
    }


    @GetMapping(GENERATE_PATH)
    public Map generate(@RequestBody PromptTemplate promptTemplate) {
        return Map.of("AI Response",groqAiService.generate(promptTemplate.getPrompt()));
    }

    @GetMapping(GENERATE_PATH+"/capital")
    public Map capital(@RequestParam(required = false) String country) {
        return Map.of("AI Response",groqAiService.getCityCapital(country));
    }

    @GetMapping(GENERATE_PATH+"/country")
    public CountryResponseTemplate getCountryResponseAsPojo(@RequestParam String country){
        return groqAiService.getCountryResponseTemplate(country);
    }
}
