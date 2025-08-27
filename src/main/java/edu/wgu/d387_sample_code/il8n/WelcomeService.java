package edu.wgu.d387_sample_code.il8n;

import com.fasterxml.jackson.core.JsonProcessingException;


public interface WelcomeService {
    public void startService();
    public String getJsonList() throws JsonProcessingException, InterruptedException;
}
