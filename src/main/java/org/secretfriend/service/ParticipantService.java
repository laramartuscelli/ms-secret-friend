package org.secretfriend.service;

import lombok.RequiredArgsConstructor;
import org.secretfriend.exception.ParticipantExistsWithNameException;
import org.secretfriend.exception.ParticipantNotFoundException;
import org.secretfriend.exception.SessionNotFoundException;
import org.secretfriend.exception.SessionNotSortedException;
import org.secretfriend.model.Participant;
import org.secretfriend.model.document.AnonymousSession;
import org.secretfriend.model.response.AddParticipantResponse;
import org.secretfriend.repository.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final SessionRepository sessionRepository;

    @Transactional
    public AddParticipantResponse addParticipantToAnonymousSession(String sessionId, String participantName) {

        AnonymousSession existingAnonymousSession = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException(sessionId));

        String cleanParticipantName = participantName.strip();
        if (existingAnonymousSession.hasParticipant(cleanParticipantName)) {
            throw new ParticipantExistsWithNameException();
        }

        existingAnonymousSession.addParticipant(new Participant(cleanParticipantName));
        AnonymousSession updatedAnonymousSession = sessionRepository.save(existingAnonymousSession);
        return AddParticipantResponse.from(updatedAnonymousSession);
    }

    @Transactional
    public void removeParticipantFromAnonymousSession(String sessionId, String participantName) {

        AnonymousSession existingAnonymousSession = sessionRepository.findById(sessionId)
                .orElseThrow((() -> new SessionNotFoundException(sessionId)));

        String cleanParticipantName = participantName.strip();
        Participant participant = existingAnonymousSession.getParticipant(cleanParticipantName)
                .orElseThrow(() -> new ParticipantNotFoundException(sessionId, cleanParticipantName));

        existingAnonymousSession.removeParticipant(participant);
        sessionRepository.save(existingAnonymousSession);
    }

    @Transactional(readOnly = true)
    public String getSecretFriend(String sessionId, String participantName) {

        AnonymousSession existingAnonymousSession = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException(sessionId));

        if (!existingAnonymousSession.isSorted()) {
            throw new SessionNotSortedException(sessionId);
        }

        String cleanParticipantName = participantName.strip().toUpperCase();
        Participant participant = existingAnonymousSession.getParticipant(cleanParticipantName)
                .orElseThrow(() -> new ParticipantNotFoundException(sessionId, cleanParticipantName));

        return participant.getSecretFriend();
    }
}
