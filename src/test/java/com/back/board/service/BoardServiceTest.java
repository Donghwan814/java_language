package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardImplRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardServiceTest {
    private BoardService service;

    @BeforeEach
    void setUp() {
        BoardImplRepository.clearStore();
        service = new BoardImplService(new BoardImplRepository());
        System.out.println("테스트 시작");
    }

    @Test
    @DisplayName("게시글 등록시 값을 잘못 입력하면 오류 뜰거고 제대로 입력시 리턴되는 로직")
    void save() {
        //given
        //Board board = new Board(1,"" ,"소융 동아리 마모키");  작성자가 없어서 테스트 실패됨
        Board board = new Board(1,"" ,"소융 동아리 마모키"); // 게시글 등록됨
        //when
        if (board.getAuthor() == null || board.getAuthor().isBlank()) {
            throw new IllegalStateException("작성자 내용 오류");
        }
        if (board.getContent() == null || board.getContent().isBlank()) {
            throw new IllegalStateException("게시글 내용 오류");
        }
        else {
            service.save(board);
        }
        //then
        assertTrue(board.getAuthor() != null); // 작성자값이 null이 아니면 검증 통과
        assertTrue(board.getContent() != null); // 게시글 내용이 null이 아니면 검증 통과
    }

    @AfterEach
    public void clean() {
        service = null;
        System.out.println("테스트 종료");
    }
}