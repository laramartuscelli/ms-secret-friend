package org.secretfriend.repository;

import org.secretfriend.model.document.AnonymousSession;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionRepository extends MongoRepository<AnonymousSession, String> {
}
