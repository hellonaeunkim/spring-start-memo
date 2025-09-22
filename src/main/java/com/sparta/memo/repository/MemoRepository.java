package com.sparta.memo.repository;

import com.sparta.memo.entity.Memo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoRepository extends JpaRepository<Memo, Long> {

    List<Memo> findAllByOrderByModifiedAtDesc();

    // content(내용)에 특정 kewyword가 포함된 메모 조회
    List<Memo> findAllByContentsContainsOrderByModifiedAtDesc(String keyword);
}