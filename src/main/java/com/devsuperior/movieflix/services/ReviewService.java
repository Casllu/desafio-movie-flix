package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.dto.UserDTO;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    @Autowired
    public ReviewRepository reviewRepository;

    @Autowired
    public MovieRepository movieRepository;

    @Autowired
    public UserService userService;

    @Transactional
    public ReviewDTO insert(ReviewDTO reviewDTO) {
        Review entity = new Review();
        entity.setText(reviewDTO.getText());
        entity.setMovie(movieRepository.getReferenceById(reviewDTO.getMovieId()));
        entity = reviewRepository.save(entity);

        return new ReviewDTO(entity, userService.getProfile());
    }
}
