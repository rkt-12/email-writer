package com.email.writer;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmailGeneratorService {

    private final WebClient webClient;

    @Value("${gemini.api.url}")
    private String geminiApiURL;
    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public EmailGeneratorService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String generateEmailReply(EmailRequest emailRequest){
        
        //Build the prompt
        String prompt = buildPrompt(emailRequest);


        //Craft a request
        Map<String, Object> requestBody = Map.of(
            "contents", new Object[]{
                Map.of("parts",new Object[]{
                    Map.of("text", prompt)
                })
            }
        );

        //Do the request and get response
        String response=webClient.post()
            .uri(geminiApiURL + "?key=" + geminiApiKey)
            .header("Content-Type", "application/json")
            .retrieve()
            .bodyToMono(String.class)
            .block();
        
        //extracting and returning the response
        return extractEmailFromResponse(response);
    }

    private String extractEmailFromResponse(String response) {
        try{
            //remaining
            return null;
        }catch(Exception e){
            return "Error extracting email from response."+e.getMessage();
        }
    }

    private String buildPrompt(EmailRequest emailRequest) {
        StringBuilder prompt= new StringBuilder();
        prompt.append("Generate a professional email reply for the following email content. Don't generate a subject line.");
        if(emailRequest.getTone() != null && !emailRequest.getTone().isEmpty()){
            prompt.append(" The tone of the email should be ").append(emailRequest.getTone()).append(" tone.");
        }
        prompt.append("\nOriginal Email Content: \n").append(emailRequest.getEmailContent());
        return prompt.toString();
    }

}
