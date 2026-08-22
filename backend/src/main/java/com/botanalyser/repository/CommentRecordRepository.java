package com.botanalyser.repository;

import com.botanalyser.entity.CommentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRecordRepository extends JpaRepository<CommentRecord, Long> {
}
