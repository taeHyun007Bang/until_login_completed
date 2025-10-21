package com.wap.board.repository;

import com.wap.board.entity.BoardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository  extends JpaRepository<BoardEntity,Long> {
}
