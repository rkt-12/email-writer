package com.email.writer;

import org.springframework.stereotype.Service;

@Service
public class EmailGeneratorService {

    public String generateEmailReply(EmailRequest emailRequest){
        
        //Build the prompt
        String prompt = buildPrompt(emailRequest);

        //Craft a request


        return null;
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
