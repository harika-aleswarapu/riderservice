package com.demo.riderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.riderservice.dto.AcceptRideDto;
import com.demo.riderservice.dto.BookingRequestDto;
import com.demo.riderservice.dto.ResponseStructure;
import com.demo.riderservice.dto.RiderDto;
import com.demo.riderservice.entity.Rider;
import com.demo.riderservice.service.RiderService;

@RestController
public class RiderController {
	
	@Autowired
	private RiderService riderService;
 
	@PostMapping("/registerNewRider")
	public void registerNewRider(@RequestBody RiderDto riderDto) {
	    riderService.registerNewRider(riderDto);
	}
	
	@GetMapping("/getRiderById")
	public ResponseStructure<Rider> getRiderById(@RequestParam int id) {
	    return riderService.getRiderById(id);
	}
	
	@DeleteMapping("/deleteRiderById")
	public ResponseStructure<Rider> deleteRiderById(@RequestParam int id) {
	    return riderService.deleteRiderById(id);
	}
	@GetMapping("/rider/getmyriderrequest")
	public ResponseStructure<List<BookingRequestDto>> getMyRideRequests(

	        @RequestParam("ridervalue") int riderId){

	    return riderService.getMyRideRequests(riderId);

	}
	@PostMapping("/rider/acceptride")
	public ResponseStructure<String> acceptRide(
	        @RequestParam("ridervalue") int riderId,
	        @RequestBody AcceptRideDto dto){

	    return riderService.acceptRide(riderId, dto);
	}
	@PostMapping("/rider/completeride")
    public String completeRide(
            @RequestParam("riderid") int riderId) {

		return riderService.completeRide(riderId);
    }
}