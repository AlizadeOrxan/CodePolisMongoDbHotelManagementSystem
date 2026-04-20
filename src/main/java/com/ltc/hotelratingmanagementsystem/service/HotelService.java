package com.ltc.hotelratingmanagementsystem.service;

import com.ltc.hotelratingmanagementsystem.model.Hotel;
import com.ltc.hotelratingmanagementsystem.model.HotelReview;
import com.ltc.hotelratingmanagementsystem.repo.HotelRepository;
import com.ltc.hotelratingmanagementsystem.repo.HotelReviewRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelReviewRepository hotelReviewRepository;

    public HotelService(HotelRepository hotelRepository, HotelReviewRepository hotelReviewRepository) {
        this.hotelRepository = hotelRepository;
        this.hotelReviewRepository = hotelReviewRepository;
    }

    public Hotel addHotel(Hotel hotel) {
        Hotel newHotel = new Hotel();
        newHotel.setName(hotel.getName());
        newHotel.setAddress(hotel.getAddress());
        newHotel.setCity(hotel.getCity());
        newHotel.setAverageRating(0.0);

        return hotelRepository.save(newHotel);
    }

    public List<Hotel> searchByKeyword(String keyword) {
        return hotelRepository.searchByKeyword(keyword);
    }

//    public List<Hotel> findByCityOrderByAverageRatingDesc(String city, int limit) {
//        return hotelRepository.findByCityOrderByAverageRatingDesc(city, PageRequest.of(1,limit ));
//    }

    public Optional<Hotel> findByName(String name){
        return hotelRepository.findByName(name);
    }

    /// Hotele aid olan service bitdi

    public void addReview(String hotelId,int stars , String comment){
        HotelReview review = new HotelReview();
        review.setHotelId(hotelId);
        review.setStars(stars);
        review.setComment(comment);
        review.setCreatedAt(LocalDateTime.now());
        hotelReviewRepository.save(review);

        List<HotelReview> result = hotelReviewRepository.findByHotelId(hotelId);

        double avg = result.stream()
                .mapToInt(HotelReview::getStars)
                .average()
                .orElse(0.0);

        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                ()-> new RuntimeException("hotel not found"));

        hotel.setAverageRating(avg);

        hotelRepository.save(hotel);
    }

//    public List<HotelReview> getTopHotels (String city, int limit){
//        return hotelReviewRepository.
//                findByCityOrderByAverageRatingDesc(city, PageRequest.of(1,limit));
//    }


    public List<HotelReview> getRecentReviews (String hotelId, int day){
        LocalDateTime date = LocalDateTime.now().minusDays(day);
        return hotelReviewRepository.findRecentReviewsByHotelId(hotelId, date);
    }

    ///  Hotel Review metodlari bitdi




}
