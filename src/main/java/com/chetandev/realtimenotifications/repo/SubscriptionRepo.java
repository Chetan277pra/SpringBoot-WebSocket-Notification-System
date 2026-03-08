package com.chetandev.realtimenotifications.repo;

import com.chetandev.realtimenotifications.dto.Channel;
import com.chetandev.realtimenotifications.dto.Subscription;
import com.chetandev.realtimenotifications.dto.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Collection;
import java.util.List;

public interface SubscriptionRepo extends MongoRepository<Subscription, Long> {

    List<Subscription> findByChannelId(Long channelId);
}
