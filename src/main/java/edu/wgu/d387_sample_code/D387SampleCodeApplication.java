package edu.wgu.d387_sample_code;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication
@EnableAsync
public class D387SampleCodeApplication {

	public static void main(String[] args) {
        SpringApplication.run(D387SampleCodeApplication.class, args);

//        DisplayMessage displayMessage = new DisplayMessage();
//        messageExecutor.execute(() -> {
//            try {
//                System.out.println(displayMessage.getWelcomeMessage("welcome_en_US.properties"));
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        });
//        messageExecutor.execute(() -> {
//            try {
//                System.out.println(displayMessage.getWelcomeMessage("welcome_fr_CA.properties"));
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        });
	}

}
