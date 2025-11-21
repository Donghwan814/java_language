package com.back.board.controller;

import com.back.board.DAO.Board;
import com.back.board.service.BoardImplService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@AllArgsConstructor // 매개변수 있는 생성자 생성시 어노테이션 붙이면 밑에 주석처리한 내용 안적어도됨
public class BoardController {

    private final BoardImplService boardImplService;

//    public BoardController(BoardImplService boardImplService) {
//        this.boardImplService = boardImplService;
//    }

    @PostMapping("/등록")
    public Board board(@RequestBody Board board) { // 바디 값에 JSON 형식으로 전달하고 올바른 값 전달시 저장
        return boardImplService.save(board);
    }

    @GetMapping("/목록")
    public List<Board> boards() {
        return boardImplService.findAll(); // 등록되어 있는 board 객체들을 리스트로 해서 리스트에 있는 목록 전체 보여줌
    }

    @PutMapping("/수정")
    public Board update(@RequestParam Long id, @RequestBody Board board) { // id값을 쿼리 파라미터 값으로 받음
        Board updatedBoard = boardImplService.findById(id); // 해당 객체 id 값 찾음
        board.setId(id); // 해당 id 값에 있는 객체의 값을 body 값으로 바꿈
        return boardImplService.update(board);
    }

    @DeleteMapping("/삭제")
    public Board delete(@RequestParam Long id) { // id값을 쿼리 파라미터 값으로 받음
        Board deleteBoard = boardImplService.findById(id); // 삭제할 id 값을 찾음
        boardImplService.delete(deleteBoard); // 삭제
        return deleteBoard;
    }
}
