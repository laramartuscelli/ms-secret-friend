package org.secretfriend.service;

import lombok.RequiredArgsConstructor;
import org.secretfriend.exception.NotEnoughParticipantsException;
import org.secretfriend.exception.SessionNotFoundException;
import org.secretfriend.model.document.AnonymousSession;
import org.secretfriend.model.response.CreateAnonymousSessionResponse;
import org.secretfriend.repository.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AnonymousSessionService {

    private final SessionRepository sessionRepository;

    @Transactional
    public CreateAnonymousSessionResponse createEmptySession() {

        AnonymousSession emptyAnonymousSession = new AnonymousSession();
        AnonymousSession savedAnonymousSession = sessionRepository.save(emptyAnonymousSession);
        return new CreateAnonymousSessionResponse(savedAnonymousSession.getId());
    }

    @Transactional
    public void sortSession(String sessionId) {

        AnonymousSession existingAnonymousSession = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException(sessionId));

        if (existingAnonymousSession.getParticipants().isEmpty() || existingAnonymousSession.getParticipants().size() < 3) {
            throw new NotEnoughParticipantsException(sessionId);
        }

        existingAnonymousSession.sort();
        sessionRepository.save(existingAnonymousSession);
    }
}
