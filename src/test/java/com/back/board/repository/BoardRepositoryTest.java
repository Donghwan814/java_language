package com.back.board.repository;

import com.back.board.DAO.Board;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardRepositoryTest {
    private BoardRepository repository;


    @Test
    @DisplayName("게시글 등록")
     public void save() {
        // given 이 값이 주어졌을 때
        Board board = new Board(1, "허동빈", "소융 동아리 마모키");
        // when // 이 로직이 실행된다
        Board saved = repository.save(board);
        // then 잘 수행이 되는지 검증
        assertEquals(1, saved.getId());
        assertEquals("허동빈", saved.getAuthor());
        assertEquals("소융 동아리 마모키", saved.getContent());
    }
}