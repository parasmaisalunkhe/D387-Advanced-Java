package edu.wgu.d387_sample_code.il8n;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

@Component
public class DisplayWelcomeMessage {
    public String getWelcomeMessage(String filename) throws IOException {
        Properties properties=new Properties();
        InputStream stream = new ClassPathResource(filename).getInputStream();
        properties.load(stream);
        return properties.getProperty("welcomeMessage");
    }
}