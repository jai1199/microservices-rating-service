package com.micro.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Rating 
{
	@Id
  private String ratingid;
  private String hotelid;
  private String userid;
  private int rating;
  private String feedback;
public String getRatingid() {
	return ratingid;
}
public void setRatingid(String ratingid) {
	this.ratingid = ratingid;
}
public String getHotelid() {
	return hotelid;
}
public void setHotelid(String hotelid) {
	this.hotelid = hotelid;
}
public String getUserid() {
	return userid;
}
public void setUserid(String userid) {
	this.userid = userid;
}
public int getRating() {
	return rating;
}
public void setRating(int rating) {
	this.rating = rating;
}
public String getFeedback() {
	return feedback;
}
public void setFeedback(String feedback) {
	this.feedback = feedback;
}
public Rating(String ratingid, String hotelid, String userid, int rating, String feedback) {
	super();
	this.ratingid = ratingid;
	this.hotelid = hotelid;
	this.userid = userid;
	this.rating = rating;
	this.feedback = feedback;
}
public Rating() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Rating [ratingid=" + ratingid + ", hotelid=" + hotelid + ", userid=" + userid + ", rating=" + rating
			+ ", feedback=" + feedback + "]";
}
  
}
