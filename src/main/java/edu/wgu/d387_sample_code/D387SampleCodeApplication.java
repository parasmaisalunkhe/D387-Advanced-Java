package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.il8n.DisplayMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication
public class D387SampleCodeApplication {
    static ExecutorService messageExecutor = Executors.newFixedThreadPool(5);
	public static void main(String[] args) {
        SpringApplication.run(D387SampleCodeApplication.class, args);
        DisplayMessage displayMessage = new DisplayMessage();
        messageExecutor.execute(() -> {
            try {
                System.out.println(displayMessage.getWelcomeMessage("welcome_en_US.properties"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        messageExecutor.execute(() -> {
            try {
                System.out.println(displayMessage.getWelcomeMessage("welcome_fr_CA.properties"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
	}

}
