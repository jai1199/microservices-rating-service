package com.micro.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.entity.Rating;
import com.micro.exceptionhandler.ResourceNotFoundException;
import com.micro.respository.RatingRepository;
import com.micro.service.RatingService;
@Service
public class RatingServiceImpl implements RatingService
{
	@Autowired
	private RatingRepository repo;

	@Override
	public Rating saverating(Rating rating) {
		String randonid = UUID.randomUUID().toString();
		rating.setRatingid(randonid);
		return repo.save(rating);
	}

	@Override
	public List<Rating> getallrating() {
		
		return repo.findAll();
	}

	@Override
	public Rating getsinglerating(String ratingid) {
		
		return repo.findById(ratingid).orElseThrow(()->
		new ResourceNotFoundException("rating with the given id is not found on server" +ratingid));
	}

	@Override
	public Rating updatrating(Rating rating, String rateingid) 
	{
	 Rating rate = repo.save(rating);
		return rate;
	}
	@Override
	public void deleterating(String ratingid) {
		repo.deleteById(ratingid);
		System.out.println("deleted successfully");
	}

	@Override
	public List<Rating> getratingbyuserid(String userid) {
		
		return repo.findByUserid(userid);
	}

	@Override
	public List<Rating> getratingbyhotelid(String hotelid) {
		
		return repo.findByHotelid(hotelid);
	}

}
