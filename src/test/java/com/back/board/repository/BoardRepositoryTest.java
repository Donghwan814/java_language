package com.back.board.repository;

import com.back.board.DAO.Board;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardRepositoryTest {
    private BoardRepository repository;

    @BeforeEach
    void setUp() {
        repository = new BoardImplRepository(); // 테스트 시작전 repository 객체 초기화
        System.out.println("테스트 시작");
    }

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
        System.out.println("save 테스트 결과 => 게시판 id: " + saved.getId() + " 작성자: " + saved.getAuthor() + " 게시판 내용: " + saved.getContent());
    }

    @AfterEach
    public void clean() {
        repository = null;
        System.out.println("테스트 종료");
    }
}