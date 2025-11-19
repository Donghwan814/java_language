package com.back.board.repository;

import com.back.board.DAO.Board;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardRepositoryTest {
    private BoardRepository repository;

    @BeforeEach
    void setUp() {
        BoardImplRepository.clearStore();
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

    @Test
    @DisplayName("게시글 조회")
    public void find() {
        // given // 이 값이 주어졌을 때 (게시글 객체 생성) 테스트 코드이므로 임의로 하나씩 적어서 생성
        Board board1 = new Board(1, "허동빈", "소융 동아리 마모키");
        Board board2 = new Board(2, "이수종", "오늘은 월요일입니다.");

        Board saved1 = repository.save(board1);
        Board saved2 = repository.save(board2);

        // when (게시글 목록 모두 조회 (List 사용))
        List<Board> boards = repository.findAll();

        //then
        assertEquals(2, boards.size()); // 게시글 사이즈 맞는지 확인
        assertTrue(boards.contains(saved1)); // 게시글 1번이 저장되어 있는지 확인 (들어 있으므로 True)
        assertTrue(boards.contains(saved2)); // 게시글 2번이 저장되어 있는지 확인 (들어 있으므로 True)

        System.out.println("/ 번호 / 작성자 / 내용");
        for (int i = 0; i < boards.size(); i++) { // 게시글 사이즈만큼 반복
            System.out.println("/ 번호 : " + boards.get(i).getId() + " / 작성자 : " + boards.get(i).getAuthor() + " / 내용 : " + boards.get(i).getContent());
        }
    }

    @Test
    @DisplayName("게시글 수정")
    public void update() {
        //given
        Board board1 = new Board(1, "허동빈", "소융 동아리 마모키");
        Board board2 = new Board(2, "이수종", "오늘은 월요일입니다.");

        Board saved1 = repository.save(board1);
        Board saved2 = repository.save(board2);
        //when
        String newAuthor = "김동환";
        String newContent = "오늘은 화요일입니다.";

        saved2.setAuthor(newAuthor); // set을 통해 새로운 작성자로 변경
        saved2.setContent(newContent); // set 통해 새로운 게시글 내용으로 변경

        //then
        Board updated = repository.findById(2); // id 2번 게시글을 repository에서 찾음
        assertEquals(newAuthor, updated.getAuthor()); // 새로 작성한 작성자가 잘 변경되었는지 확인
        assertEquals(newContent, updated.getContent()); // 새로 작성한 내용이 잘 변경되었는지 확인
        System.out.println("/ 번호 : " + board2.getId() + " / 새로운 작성자 : " + board2.getAuthor() + " / 새로운 게시글 내용 : " + board2.getContent());
    }

    @Test
    @DisplayName("게시글 삭제")
    public void delete() {
        //given
        Board board1 = new Board(1, "허동빈", "소융 동아리 마모키");
        Board board2 = new Board(2, "이수종", "오늘은 월요일입니다.");

        Board saved1 = repository.save(board1);
        Board saved2 = repository.save(board2);
        //when
        repository.delete(board2); // id 2번 게시글 삭제
        //then
        Board deleted = repository.findById(2); // 2번 게시글을 삭제하기 위해 id값 찾음
        assertNull(deleted); // 2번 게시글이 null값이 되어 삭제 되어야 테스트 성공
        System.out.println(saved2.getId() +"번 게시글이 삭제되었습니다.");
    }

    @AfterEach
    public void clean() {
        repository = null;
        System.out.println("테스트 종료");
    }
}