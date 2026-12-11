# 🎬 CineSearch

A full-stack web application built with **Java Spring Boot** that allows users to search for movies and instantly view their details (poster, plot, rating, cast, and more). 

This project was built as part of my BICT portfolio to demonstrate my ability to integrate external REST APIs into a Java backend.

## ✨ Features
*   **Live Movie Search:** Connects to the OMDb API to fetch real-time movie data.
*   **Dynamic UI:** Renders movie posters, IMDB ratings, and details using Thymeleaf and Tailwind CSS.
*   **Error Handling:** Gracefully handles invalid searches or API connection errors.

## 🛠️ Tech Stack
*   **Backend:** Java, Spring Boot (Spring Web, RestClient)
*   **Frontend:** HTML, Thymeleaf, Tailwind CSS
*   **API:** OMDb API (Open Movie Database)

## 📸 Screenshots
*(Take a screenshot of your Titanic search page and add it to the repo, then paste the link here!)*

## 🚀 How to Run Locally
1. Clone the repository.
2. Get a free API key from [OMDb API](https://www.omdbapi.com/apikey.aspx).
3. Open `src/main/java/com/rinae/movie_search/MovieController.java` and paste your API key where it says `"YOUR_API_KEY_HERE"`.
4. Run the application using `./gradlew bootRun`.
5. Go to `http://localhost:8080` in your browser.