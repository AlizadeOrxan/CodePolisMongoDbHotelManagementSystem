package com.ltc.hotelratingmanagementsystem.controller;

import com.ltc.hotelratingmanagementsystem.model.Hotel;
import com.ltc.hotelratingmanagementsystem.model.HotelReview;
import com.ltc.hotelratingmanagementsystem.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/hotels")
public class HotelController {
    
    private final HotelService hotelService;
    
   public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }


    @PostMapping("/create")
    public ResponseEntity<Hotel> addHotel (@RequestBody Hotel hotel) {
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(hotelService.addHotel(hotel));
    }


    @PostMapping("/{hotelId}/reviews")
    public ResponseEntity<Void> addReview(@PathVariable String hotelId, @RequestParam int stars , @RequestParam String comment) {
        hotelService.addReview(hotelId,stars,comment);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

//    @GetMapping("/top")
//    public ResponseEntity<List<HotelReview>> getTopHotels(@RequestParam String city,
//                                                          @RequestParam int limit) {
//
//    List<HotelReview> hotels = hotelService.getTopHotels(city, limit);
//
//    return ResponseEntity.status(HttpStatus.OK).body(hotels);
//   }

    @GetMapping("/{hotelId}/reviews/recent")
    public ResponseEntity<List<HotelReview>> getRecentReviews(@PathVariable String hotelId,
                                                              @RequestParam int days) {
       List<HotelReview> hotels = hotelService.getRecentReviews(hotelId, days);
       return ResponseEntity.status(HttpStatus.OK).body(hotels);

    }

    @GetMapping("/byName")
    public ResponseEntity<Optional<Hotel>> findByName(@RequestParam String hotelName) {
       Optional<Hotel> hotel = hotelService.findByName(hotelName);
       return ResponseEntity.status(HttpStatus.OK).body(hotel);
    }

    @GetMapping("/search-keyword")
    public ResponseEntity<List<Hotel>> searchByKeyword(@RequestParam String keyword) {
       List<Hotel> hotels = hotelService.searchByKeyword(keyword);
       return ResponseEntity.status(HttpStatus.OK).body(hotels);
    }

//    @GetMapping("/find-by-city-order")
//    public ResponseEntity<List<Hotel>> findByCityOrderByAverageRatingDesc(@RequestParam String city,
//                                                                          @RequestParam int limit) {
//       List<Hotel> hotels = hotelService.findByCityOrderByAverageRatingDesc(city, limit);
//       return ResponseEntity.status(HttpStatus.OK).body(hotels);
//    }
    
    
}
