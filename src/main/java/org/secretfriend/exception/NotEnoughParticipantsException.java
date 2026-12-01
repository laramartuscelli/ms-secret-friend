package org.secretfriend.exception;

import org.secretfriend.exception.base.UnprocessableContentException;

public class NotEnoughParticipantsException extends UnprocessableContentException {

    public NotEnoughParticipantsException(String sessionId) {
        super(sessionId, "Cannot sort: Session has 2 participants or less");
    }
}
