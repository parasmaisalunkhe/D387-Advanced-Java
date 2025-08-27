package edu.wgu.d387_sample_code.convertor;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@Setter
@Getter
public class TimeZoneServiceImpl implements TimeZoneService {

    private Map<String, Object> times;

    @Override
    public void addTimeZones() {
        this.times = new HashMap<>();

        ZoneId eastern = ZoneId.of("America/New_York");
        ZoneId mountain = ZoneId.of("America/Denver");
        ZoneId utc = ZoneId.of("UTC");
        ZoneId zoneId = ZoneId.systemDefault();

        LocalDateTime localDateTime = LocalDateTime.now();
        ZonedDateTime zonedDateTime = localDateTime.atZone(zoneId);

        // Add current date
        times.put("date", LocalDate.now());

        // Add times for each timezone
        times.put("eastern", zonedDateTime.withZoneSameInstant(eastern).toLocalDateTime());
        times.put("mountain", zonedDateTime.withZoneSameInstant(mountain).toLocalDateTime());
        times.put("utc", zonedDateTime.withZoneSameInstant(utc).toLocalDateTime());
    }

    @Override
    public String timesToJson() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper.writeValueAsString(this.times);
    }
}
