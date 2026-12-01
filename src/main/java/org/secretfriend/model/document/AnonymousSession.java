package org.secretfriend.model.document;

import lombok.Getter;
import org.secretfriend.model.Participant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.*;

@Getter
@Document(collection = "ANONYMOUS_SESSION")
public class AnonymousSession {

    @Id
    private String id;
    private List<Participant> participants;
    private boolean sorted;

    public AnonymousSession() {
        participants = new ArrayList<>();
        sorted = false;
    }

    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    public boolean hasParticipant(String name) {
        return participants.stream().anyMatch(p -> p.getName().equalsIgnoreCase(name));
    }

    public Optional<Participant> getParticipant(String name) {

        return participants.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public void removeParticipant(Participant participant) {

        // Remove participant
        participants.remove(participant);

        // Remove participant as secret friend
        participants.stream()
                .filter(p -> p.getSecretFriend().equalsIgnoreCase(participant.getName()))
                .forEach(p -> p.setSecretFriend(null));
    }

    public void sort() {

        List<Participant> shuffledList = new ArrayList<>(participants);
        Collections.shuffle(shuffledList, new Random());

        int size = shuffledList.size();
        for (int i = 0; i < size; i++) {

            Participant current = shuffledList.get(i);
            Participant secretFriend = shuffledList.get((i + 1) % size);

            current.setSecretFriend(secretFriend.getName());
        }

        sorted = true;
    }
}
