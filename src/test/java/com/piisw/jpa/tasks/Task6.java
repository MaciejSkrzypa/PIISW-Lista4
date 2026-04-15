package com.piisw.jpa.tasks;

import com.piisw.jpa.entities.Comment;
import com.piisw.jpa.entities.Follower;
import com.piisw.jpa.entities.HttpMethod;
import com.piisw.jpa.entities.RequestEvent;
import com.piisw.jpa.entities.Server;
import com.piisw.jpa.repositories.EventRepository;
import com.piisw.jpa.repositories.FollowerEventDetails;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;


@DataJpaTest
class Task6 {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    void shouldReturnFollowerEventDetails() throws Exception {
        // given
        Server server = new Server("task6-server", "10.0.0.6");
        testEntityManager.persist(server);

        RequestEvent event = new RequestEvent();
        event.setServer(server);
        event.setMethod(HttpMethod.GET);
        event.setTime(LocalDateTime.of(2025, 1, 31, 12, 30));
        event.setDuration(120);
        event.setThreadId("t6");
        event.setUserId("event-user");
        event.setAnalysisRequired(true);
        event.setDescription("Task 6 event description");
        testEntityManager.persist(event);

        LocalDateTime subscriptionDate = LocalDateTime.of(2025, 1, 30, 8, 15);
        Follower follower = new Follower("follower-task6", subscriptionDate, server);
        testEntityManager.persist(follower);

        Comment comment = new Comment("Task 6 comment", event, follower);
        testEntityManager.persist(comment);
        testEntityManager.flush();
        testEntityManager.clear();

        // when
        List<FollowerEventDetails> result = eventRepository.findFollowerEventDetailsByUserId("follower-task6");

        // then
        assertThat(result, hasSize(1));
        FollowerEventDetails details = result.get(0);
        assertThat(details.eventDescription(), is("Task 6 event description"));
        assertThat(details.eventTime(), is(LocalDateTime.of(2025, 1, 31, 12, 30)));
        assertThat(details.analysisRequired(), is(true));
        assertThat(details.commentContent(), is("Task 6 comment"));
        assertThat(details.subscriptionDate(), is(subscriptionDate));
    }

}
