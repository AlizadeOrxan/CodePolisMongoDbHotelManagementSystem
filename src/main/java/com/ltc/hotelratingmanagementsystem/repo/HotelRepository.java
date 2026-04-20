package com.ltc.hotelratingmanagementsystem.repo;

import com.ltc.hotelratingmanagementsystem.model.Hotel;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends MongoRepository<Hotel,String> {

    Optional<Hotel> findByName(String name);

    List<Hotel> findByCityOrderByAverageRatingDesc(String city , Pageable pageable);

    @Query("{ \"$text\" : { \"$search\" : ?0 } }")
    List<Hotel> searchByKeyword ( String keyword);
}
