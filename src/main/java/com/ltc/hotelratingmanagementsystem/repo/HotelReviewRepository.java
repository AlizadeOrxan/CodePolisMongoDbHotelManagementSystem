package com.ltc.hotelratingmanagementsystem.repo;

import com.ltc.hotelratingmanagementsystem.model.Hotel;
import com.ltc.hotelratingmanagementsystem.model.HotelReview;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HotelReviewRepository extends MongoRepository<HotelReview,String> {

    List<HotelReview> findByHotelId(String hotelId);

    @Query("{ 'hotelId': ?0, 'createdAt': { $gte: ?1 } }")
    List<HotelReview> findRecentReviewsByHotelId(String hotelId , LocalDateTime date);

//    List<HotelReview> findByCityOrderByAverageRatingDesc(String city, Pageable pageable);
}
