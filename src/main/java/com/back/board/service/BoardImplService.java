package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardImplRepository;
import com.back.board.repository.BoardRepository;

public class BoardImplService implements BoardService {

    public BoardImplService(BoardRepository repository) {
        this.boardRepository = repository;
    }

    private BoardRepository boardRepository;


    @Override
    public Board save(Board board) {
        if(board.getAuthor() == null || board.getAuthor().equals("")) {
            System.out.println("작성자 값이 비어있습니다.");
        }
        if(board.getContent() == null || board.getContent().equals("")) {
            System.out.println("게시글 내용이 비어있습니다.");
        }
        return boardRepository.save(board); // 제대로 값이 들어갔을 경우 repository에 저장
    }

}
