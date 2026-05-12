package com.micro.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.entity.Rating;

public interface RatingRepository extends JpaRepository<Rating,String>
{
	List<Rating> findByUserid(String userid);
    List<Rating> findByHotelid(String hotelid);
}
