package com.micro.service;

import java.util.List;

import com.micro.entity.Rating;

public interface RatingService 
{
  Rating saverating(Rating rating);
  
  List<Rating> getallrating();
  
  Rating getsinglerating(String ratingid);
  
  Rating updatrating(Rating rating ,String rateingid);
  
  void deleterating(String ratingid);
  
  List<Rating> getratingbyuserid(String userid);
  
  List<Rating> getratingbyhotelid(String hotelid);
  
}
