package com.piisw.jpa.repositories;

import com.piisw.jpa.entities.Event;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EventRepository extends JpaRepository<Event, Long> {

    Page<Event> findByTimeBetweenAndAnalysisRequired(
            LocalDateTime start, LocalDateTime end, boolean analysisRequired, Pageable pageable);

    @Modifying
    @Query("delete from Event e where e.time < :date")
    int deleteInBulkBeforeDate(@Param("date") LocalDateTime date);

    default int deleteInBulkBeforDate(LocalDateTime date) {
        return deleteInBulkBeforeDate(date);
    }

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Event e set e.analysisRequired = true where type(e) = :clazz and e.duration > :minDuration")
    int updateInBulkToBeAnalyzedByType(
            @Param("clazz") Class<? extends Event> clazz, @Param("minDuration") int minDuration);

    @Query("select new com.piisw.jpa.repositories.ServerStatistic(e.server, count(e)) "
            + "from Event e group by e.server")
    List<ServerStatistic> countEventsByServer();

    @Query("select new com.piisw.jpa.repositories.FollowerEventDetails("
            + "e.description, e.time, e.analysisRequired, c.content, f.subscriptionDate) "
            + "from Comment c join c.event e join c.follower f "
            + "where f.userId = :userId "
            + "order by e.time, c.id")
    List<FollowerEventDetails> findFollowerEventDetailsByUserId(@Param("userId") String userId);
}
