package com.piisw.jpa.repositories;

import java.time.LocalDateTime;

public record FollowerEventDetails(
        String eventDescription,
        LocalDateTime eventTime,
        boolean analysisRequired,
        String commentContent,
        LocalDateTime subscriptionDate) {
}
