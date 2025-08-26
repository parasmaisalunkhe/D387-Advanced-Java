package edu.wgu.d387_sample_code.il8n;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class WelcomeController {
    @Autowired
    private DisplayMessage displayMessage;
    @GetMapping("/welcome-messageUS")
    public String getWelcomeMessageUS() throws IOException {
        return displayMessage.getWelcomeMessage("welcome_en_US.properties");
    }
    @GetMapping("/welcome-messageFr")
    public String getWelcomeMessageFr() throws IOException {
        return displayMessage.getWelcomeMessage("welcome_fr_CA.properties");
    }
}
