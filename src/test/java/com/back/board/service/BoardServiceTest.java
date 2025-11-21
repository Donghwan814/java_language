package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardImplRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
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
        Board board = new Board(1, "", "소융 동아리 마모키"); // 게시글 등록됨
        //when
        if (board.getAuthor() == null || board.getAuthor().isBlank()) {
            throw new IllegalStateException("작성자 내용 오류");
        }
        if (board.getContent() == null || board.getContent().isBlank()) {
            throw new IllegalStateException("게시글 내용 오류");
        } else {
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

        if (boards.isEmpty()) {
            throw new IllegalStateException("게시글 목록이 없어 조회가 불가능합니다.");
        }

        //then
        assertEquals(3, boards.size()); // 게시글 번호 3개 있으므로 현재 테스트는 통과

        for (int i = 0; i < boards.size(); i++) {
            System.out.println("/번호 : " + boards.get(i) + " /작성자 " + boards.get(i).getAuthor() + " /내용 " + boards.get(i).getContent());
        }
    }

    @Test
    @DisplayName("게시글 수정할건데 번호로 찾고 없으면 오류 뜰거고 있으면 작성자랑 게시글 내용등 수정 가능")
    void update() {
        //given
        List<Board> boards = new ArrayList<>(); // 리스트로 객체 생성해서 집어넣고 반복문 통해서 저장시킴
        boards.add(new Board(1, "허동빈", "소융 동아리 마모키"));
        boards.add(new Board(2, "이수종", "오늘은 월요일입니다."));
        boards.add(new Board(3, "김동환", "오늘은 화요일입니다."));

        for (Board board : boards) {
            service.save(board);
        }
        //when
        String newAuthor = "탁영준";
        String newContent = "오늘은 수요일입니다.";

        Board board = service.findById(99); // 99번 게시글을 찾음
        if (board == null) { // 99번 게시글이 없으면 에러 출력 (99번 게시글 번호는 존재하지 않으므로 오류 나옴)
            throw new IllegalStateException("수정하시는 게시글 번호가 존재하지 않습니다.");
        }
        //then
        System.out.println("내용(기존) : " + board.getContent());
        System.out.println("작성자(기존) : " + board.getAuthor());

        board.setAuthor(newAuthor); // 작성자 새로운 값 넣음
        board.setContent(newContent); // 게시글 내용 새로운 값 넣음

        assertEquals(newAuthor, board.getAuthor()); // 새로운 작성자 값이 수정 제대로 됐는지 검증
        assertEquals(newContent, board.getContent()); // 새로운 게시글 내용 값이 수정 제대로 됐는지 검증

        System.out.println("내용 : " + board.getContent());
        System.out.println("작성자 : " + board.getAuthor());
    }

    @Test
    @DisplayName("게시글 삭제할건데 번호로 찾고 없으면 오류 뜰거고 있으면 게시글 삭제")
    void delete() {
        //given 리스트로 객체들 생성해서 저장
        List<Board> boards = new ArrayList<>();
        boards.add(new Board(1, "허동빈", "소융 동아리 마모키"));
        boards.add(new Board(2, "이수종", "오늘은 월요일입니다."));
        boards.add(new Board(3, "김동환", "오늘은 화요일입니다."));

        for (Board board : boards) {
            service.save(board);
        }
        //when
        Board board = service.findById(3); // 3번 게시글 찾음
        if (board == null) {
            throw new IllegalStateException("게시글 번호가 존재하지 않아 게시글을 삭제할 수 없습니다.");
        }
        //then
        service.delete(board);
        assertNull(service.findById(3)); // 3번 게시글이 삭제됐는지 검증해서 삭제가 되지 않았을 경우 검증 오류
        System.out.println(board.getId() + "번 게시글이 삭제되었습니다,");
    }

    @AfterEach
    public void clean() {
        service = null;
        System.out.println("테스트 종료");
    }
}