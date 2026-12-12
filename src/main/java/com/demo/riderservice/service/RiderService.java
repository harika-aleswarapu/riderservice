package com.demo.riderservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.demo.riderservice.dto.AcceptRideDto;
import com.demo.riderservice.dto.BookingAcceptDto;
import com.demo.riderservice.dto.BookingRequestDto;
import com.demo.riderservice.dto.ResponseStructure;
import com.demo.riderservice.dto.RiderDto;
import com.demo.riderservice.entity.Rider;
import com.demo.riderservice.exception.RiderNotFoundException;
import com.demo.riderservice.repository.RiderRepository;

import tools.jackson.databind.ObjectMapper;

@Service
public class RiderService {

    @Autowired
    private RiderRepository riderRepository;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RestTemplate restTemplate;


    // =========================================================
    // REGISTER RIDER
    // =========================================================

    public void registerNewRider(RiderDto riderDto) {

        Rider newRider = new Rider();

        newRider.setName(
                riderDto.getName()
        );

        newRider.setPhone(
                riderDto.getPhone()
        );

        newRider.setEmail(
                riderDto.getMail()
        );

        newRider.setDrivingLicenseNumber(
                riderDto.getDrivingLicenseNumber()
        );

        newRider.setWallet(0.0);

        newRider.setStatus(
                "AVAILABLE"
        );

        newRider.setAverageRating(0.0);

        riderRepository.save(newRider);
    }


    // =========================================================
    // GET RIDER
    // =========================================================

    public ResponseStructure<Rider> getRiderById(
            int id) {

        Rider rider =
                riderRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RiderNotFoundException()
                        );

        ResponseStructure<Rider> response =
                new ResponseStructure<>();

        response.setStatuscode(
                HttpStatus.OK.value()
        );

        response.setMessage(
                "Rider Found Successfully"
        );

        response.setData(rider);

        return response;
    }


    // =========================================================
    // DELETE RIDER
    // =========================================================

    public ResponseStructure<Rider> deleteRiderById(
            int id) {

        Rider rider =
                riderRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RiderNotFoundException()
                        );

        riderRepository.delete(rider);

        ResponseStructure<Rider> response =
                new ResponseStructure<>();

        response.setStatuscode(
                HttpStatus.OK.value()
        );

        response.setMessage(
                "Rider Deleted Successfully"
        );

        response.setData(rider);

        return response;
    }


    // =========================================================
    // GET MY RIDE REQUESTS
    // =========================================================

    public ResponseStructure<List<BookingRequestDto>>
    getMyRideRequests(int riderId) {

        String key =
                "RIDER_REQUEST:" + riderId;

        List<Object> list =
                redisTemplate
                        .opsForList()
                        .range(
                                key,
                                0,
                                -1
                        );

        List<BookingRequestDto> bookingList =
                new ArrayList<>();


        if (list != null) {

            for (Object obj : list) {

                try {

                    BookingRequestDto dto =
                            objectMapper.readValue(
                                    obj.toString(),
                                    BookingRequestDto.class
                            );

                    bookingList.add(dto);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        }


        ResponseStructure<List<BookingRequestDto>>
                response =
                        new ResponseStructure<>();

        response.setStatuscode(
                HttpStatus.OK.value()
        );

        response.setMessage(
                "Ride Requests Found"
        );

        response.setData(
                bookingList
        );

        return response;
    }


    // =========================================================
    // ACCEPT RIDE
    // =========================================================

    public ResponseStructure<String> acceptRide(
            int riderId,
            AcceptRideDto dto) {

        // =====================================================
        // CREATE BOOKING LOCK
        // =====================================================

        String lockKey =
                "BOOKING_LOCK:"
                        + dto.getBookingId();

        Boolean lock =
                redisTemplate
                        .opsForValue()
                        .setIfAbsent(
                                lockKey,
                                riderId
                        );


        if (Boolean.FALSE.equals(lock)) {

            ResponseStructure<String> response =
                    new ResponseStructure<>();

            response.setStatuscode(
                    HttpStatus.CONFLICT.value()
            );

            response.setMessage(
                    "Booking already accepted"
            );

            response.setData(null);

            return response;
        }


        // =====================================================
        // FIND RIDER
        // =====================================================

        Rider rider =
                riderRepository
                        .findById(riderId)
                        .orElseThrow(
                                () -> new RiderNotFoundException()
                        );


        // =====================================================
        // UPDATE RIDER STATUS
        // =====================================================

        rider.setStatus(
                "BUSY"
        );

        riderRepository.save(rider);


        // =====================================================
        // REMOVE RIDER FROM GEO LOCATION
        // =====================================================

        redisTemplate
                .opsForGeo()
                .remove(
                        "RIDERCURRENTLOCATION",
                        riderId + "-BIKE"
                );


        // =====================================================
        // CALL BOOKING SERVICE
        // =====================================================

        BookingAcceptDto request =
                new BookingAcceptDto();

        request.setBookingId(
                dto.getBookingId()
        );

        request.setRiderId(
                (long) riderId
        );


        restTemplate.postForObject(
                "http://localhost:8081/booking/updateBooking/assignrider",
                request,
                String.class
        );


        // =====================================================
        // RESPONSE
        // =====================================================

        ResponseStructure<String> response =
                new ResponseStructure<>();

        response.setStatuscode(
                HttpStatus.OK.value()
        );

        response.setMessage(
                "Ride Accepted"
        );

        response.setData(
                "Success"
        );

        return response;
    }
    public String completeRide(int riderId) {

        Rider rider = riderRepository
                .findById(riderId)
                .orElseThrow(
                        () -> new RiderNotFoundException()
                );

        rider.setStatus("AVAILABLE");

        riderRepository.save(rider);

        return "Rider is AVAILABLE";
    }
}