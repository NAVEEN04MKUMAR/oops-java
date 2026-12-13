package com.naveen.oop.basics;

import java.util.UUID;

/**
 * <b>{@link UUID}: generating unique identifiers.</b>
 *
 * <p>{@code UUID.randomUUID()} creates a random (version 4) 128-bit identifier, useful for
 * IDs that must be unique without a central counter, e.g. a meeting link.
 */
public class UuidGenerator {

    public static String generateMeetingId() {
        return UUID.randomUUID().toString();
    }

    public static void main(String[] args) {
        System.out.println("meeting link: https://meet.example.com/" + generateMeetingId());
        System.out.println("another id:   " + generateMeetingId());
    }
}
