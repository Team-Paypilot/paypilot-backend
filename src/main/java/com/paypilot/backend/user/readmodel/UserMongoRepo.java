package com.paypilot.backend.user.readmodel;

import java.util.UUID;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserMongoRepo extends MongoRepository<UserDocument, UUID> {
}
