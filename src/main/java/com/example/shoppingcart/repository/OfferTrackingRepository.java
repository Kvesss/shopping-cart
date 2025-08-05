package com.example.shoppingcart.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.shoppingcart.model.OfferActionEvent;

import java.time.Instant;

@Repository
public interface OfferTrackingRepository extends MongoRepository<OfferActionEvent, String> {

    long countByProductIdAndActionAndTimestampBetween(String productId, String action, Instant from, Instant to);

}
