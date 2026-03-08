package com.chetandev.realtimenotifications.repo;

import com.chetandev.realtimenotifications.dto.Nofitication;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<Nofitication, Long> {
}
