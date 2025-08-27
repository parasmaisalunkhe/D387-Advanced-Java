package edu.wgu.d387_sample_code.il8n;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newFixedThreadPool;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:4200")
public class WelcomeServiceImplementation extends Thread implements WelcomeService {
    private List<String> stringList;
    private final CountDownLatch latch = new CountDownLatch(1);
    static ExecutorService messageExecutor = newFixedThreadPool(2);
    @Override
    public String getJsonList() throws JsonProcessingException, InterruptedException{
        latch.await();
        synchronized (this) {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(stringList);
        }
    }
    public void startService() {

        Thread thread = new Thread(this);
        thread.start();
    }


    public void run() {
        this.stringList = new ArrayList<>();
        DisplayWelcomeMessage displayMessage = new DisplayWelcomeMessage();
        synchronized (this) {
            messageExecutor.execute(() -> {
                try {
                    stringList.add(displayMessage.getWelcomeMessage("welcome_en_US.properties"));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            messageExecutor.execute(() -> {
                try {
                    stringList.add(displayMessage.getWelcomeMessage("welcome_fr_CA.properties"));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            latch.countDown();
        }
    }
}
