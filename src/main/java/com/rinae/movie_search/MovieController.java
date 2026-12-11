package com.rinae.movie_search;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;


@Controller
public class MovieController {

    private final String API_KEY = "YOUR_API_KEY_HERE";

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/search")
    public String searchMovie(@RequestParam(name = "title") String title, Model model) {
        try {
            String url = "https://www.omdbapi.com/?t=" + title + "&apikey=" + API_KEY;
            
          RestClient restClient = RestClient.create();
Movie movie = restClient.get()
        .uri(url)
        .retrieve()
        .body(Movie.class);
            
            if (movie != null && movie.Title() != null) {
                model.addAttribute("movie", movie);
            } else {
                model.addAttribute("error", "Movie not found. Try checking the spelling!");
            }
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while searching.");
        }
        
        return "index"; 
    }
}