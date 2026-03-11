package adityaAI.example.springAILecture.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private ChatClient chatClient;

    public AIService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    public String getResponseFromAI(String prompt){

        //logic to call AI
        return chatClient.prompt(prompt)
                .call()
                .content();

    }

}
