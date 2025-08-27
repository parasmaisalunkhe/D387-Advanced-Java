package edu.wgu.d387_sample_code.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import edu.wgu.d387_sample_code.il8n.WelcomeServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class WelcomeController {

    private WelcomeServiceImplementation welcomeService;

    @Autowired
    public WelcomeController(WelcomeServiceImplementation welcomeService) {

        this.welcomeService = welcomeService;
    }

    @GetMapping("/welcome")
    public String welcome() throws JsonProcessingException, InterruptedException {

        this.welcomeService.startService();
        return welcomeService.getJsonList();
    }
}