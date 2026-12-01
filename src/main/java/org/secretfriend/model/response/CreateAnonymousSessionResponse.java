package org.secretfriend.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateAnonymousSessionResponse(

        @JsonProperty("session_id") String sessionId
) {
}
