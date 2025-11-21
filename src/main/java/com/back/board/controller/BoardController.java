package com.back.board.controller;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardImplRepository;
import com.back.board.service.BoardImplService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/board")
@AllArgsConstructor // 매개변수 있는 생성자 생성시 어노테이션 붙이면 밑에 주석처리한 내용 안적어도됨
public class BoardController {

    private final BoardImplService boardImplService;

//    public BoardController(BoardImplService boardImplService) {
//        this.boardImplService = boardImplService;
//    }

    @PostMapping("/등록")
    public Board board(@RequestBody Board board) {
        return boardImplService.save(board);
    }
    
}
