package com.cognizant.bookingService.service;

import com.cognizant.bookingService.dto.ShowtimeDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MovieClientService {
    String movieServiceUrl = "http://localhost:8080/api/v1/";
    private final RestTemplate restTemplate = new RestTemplate();

    public MovieClientService() {
    }

    public ShowtimeDTO getShowtimeById(Integer showtimeId) {
        String url = movieServiceUrl + "screens/showtime/" + showtimeId;
        return restTemplate.getForObject(url, ShowtimeDTO.class);
    }

    public void addSeatBooking(Integer showtimeId, Integer seatId) {
        String url = movieServiceUrl + "screens/showtime/" + showtimeId + "/seats";
        restTemplate.postForObject(url, seatId, Void.class);
    }
}