package com.campuspulse.backend.repository;

import com.campuspulse.backend.model.FeedbackAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FeedbackAnalysisRepository extends JpaRepository<FeedbackAnalysis, Long> {

    @Query("select f.sentiment, count(f) from FeedbackAnalysis f group by f.sentiment")
    List<Object[]> countBySentiment();

    @Query("select f.area, count(f) from FeedbackAnalysis f group by f.area")
    List<Object[]> countByArea();

    @Query("select f.area, f.sentiment, count(f) from FeedbackAnalysis f " +
            "where f.area = :area group by f.area, f.sentiment")
    List<Object[]> countByAreaAndSentiment(@Param("area") String area);
}

