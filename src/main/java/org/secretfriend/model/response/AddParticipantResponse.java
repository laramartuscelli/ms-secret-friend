package org.secretfriend.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.secretfriend.model.Participant;
import org.secretfriend.model.document.AnonymousSession;

import java.util.List;

public record AddParticipantResponse(

        @JsonProperty("session_id") String sessionId,
        List<ParticipantResponse> participants
) {

    public static AddParticipantResponse from(AnonymousSession anonymousSession) {

        return new AddParticipantResponse(
                anonymousSession.getId(),
                ParticipantResponse.from(anonymousSession.getParticipants())
        );
    }

    public record ParticipantResponse(
            String name
    ) {

        public static List<ParticipantResponse> from(List<Participant> participants) {

            return participants.stream()
                    .map(p -> new ParticipantResponse(p.getName()))
                    .toList();
        }
    }
}
