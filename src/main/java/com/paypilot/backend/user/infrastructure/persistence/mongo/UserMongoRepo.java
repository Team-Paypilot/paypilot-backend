package com.paypilot.backend.user.infrastructure.persistence.mongo;

import java.util.UUID;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserMongoRepo extends MongoRepository<UserDocument, UUID> {
}
