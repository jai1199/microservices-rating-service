package com.micro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.micro.entity.Rating;
import com.micro.service.RatingService;

@RestController
public class RatingController 
{
  @Autowired
  private RatingService service;
  
  @PostMapping("/rating")
  public ResponseEntity<Rating>createrating(@RequestBody Rating rating)
  {
	 return ResponseEntity.status(HttpStatus.CREATED)
			 .body(service.saverating(rating)); 
  }
  @GetMapping("/rating")
  public ResponseEntity<List<Rating>> getallrating()
  {
	  return ResponseEntity.ok(service.getallrating());
  }
  @GetMapping("/rating/{ratingid}")
  public ResponseEntity<Rating> getsingle(@PathVariable("ratingid")String ratingid)
  {
	  return ResponseEntity.ok(service.getsinglerating(ratingid));
  }
  @PutMapping("/rating/{ratingid}")
  public ResponseEntity<Rating> update(@RequestBody Rating rating,@PathVariable("ratingid") String ratingid)
  {
	  return ResponseEntity.ok(service.updatrating(rating, ratingid));
  }
  @DeleteMapping("/rating/{ratingid}")
  public ResponseEntity<String> delete(@PathVariable("ratingid") String ratingid)
  {
	  service.deleterating(ratingid);
	  return ResponseEntity.ok("deleted successfully");
  }
  @GetMapping("/user/{uid}")
  public ResponseEntity<List<Rating>> getbyuser(@PathVariable("uid") String uid)
  {
	  return ResponseEntity.ok(service.getratingbyuserid(uid));
  }
  @GetMapping("/hotel/{hid}")
  public ResponseEntity<List<Rating>> getbyhotel(@PathVariable("hid") String hid)
  {
	  return ResponseEntity.ok(service.getratingbyhotelid(hid));
  }
}
