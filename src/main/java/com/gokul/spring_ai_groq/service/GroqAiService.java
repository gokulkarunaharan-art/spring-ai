package com.gokul.spring_ai_groq.service;

import com.gokul.spring_ai_groq.model.CountryResponseTemplate;
import org.springframework.ai.chat.client.AdvisorParams;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

@Service

public class GroqAiService {

    private final OpenAiChatModel chatModel;

    public GroqAiService(OpenAiChatModel chatModel) {
        this.chatModel = chatModel;
    }


    public String generate(String prompt){
         return chatModel.call(prompt);
    }

    public ChatResponseMetadata getCityCapital(String country){
        ChatResponseMetadata response;
        if(country!=null){
            response = ChatClient.create(chatModel).prompt()
                    .user(u -> u
                            .text("What is the capital of {country}")
                            .param("country", country))
                    .call()
                    .chatResponse().getMetadata();
        }
        else{
            response = ChatClient.create(chatModel).prompt()
                    .user(u -> u
                            .text("What is the capital of {country}")
                            .param("country", "India"))
                    .call()
                    .chatResponse().getMetadata();
        }
        return response;
    }
    public CountryResponseTemplate getCountryResponseTemplate(String country){
       return ChatClient.create(chatModel).prompt()
                .advisors(AdvisorParams.ENABLE_NATIVE_STRUCTURED_OUTPUT)
                .user(user->user
                        .text("Give details about the country {country}")
                        .param("country",country))
                .call()
                .entity(CountryResponseTemplate.class);
    }
}
