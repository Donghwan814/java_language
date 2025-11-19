package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardImplRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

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

    @Test
    @DisplayName("게시글 목록 조회하는데 게시글이 없으면 오류 뜰거고 게시글이 있으면 모두 다 조회")
    void findAll() {
        //given
        Board board1 = new Board(1, "허동빈", "소융 동아리 마모키");
        Board board2 = new Board(2, "이수종", "오늘은 월요일입니다.");
        Board board3 = new Board(3, "김동환", "오늘은 화요일입니다.");

        service.save(board1);
        service.save(board2);
        service.save(board3);
        //when
        List<Board> boards = service.findAll(); // 리스트에 저장되어있는거 모두 찾음

        if(boards.isEmpty()){
            throw new IllegalStateException("게시글 목록이 없어 조회가 불가능합니다.");
        }

        //then
        assertEquals(3, boards.size()); // 게시글 번호 3개 있으므로 현재 테스트는 통과

        for(int i = 0; i < boards.size(); i++){
            System.out.println("/번호 : " + boards.get(i) + " /작성자 " + boards.get(i).getAuthor() + " /내용 " + boards.get(i).getContent());
        }
    }

    @AfterEach
    public void clean() {
        service = null;
        System.out.println("테스트 종료");
    }
}