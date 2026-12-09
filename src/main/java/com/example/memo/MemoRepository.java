package com.example.memo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoRepository extends JpaRepository<Memo, Long> {

    List<Memo> findAllByOrderByIdDesc();

    List<Memo> findByContentContainingOrderByIdDesc(String keyword);
}
