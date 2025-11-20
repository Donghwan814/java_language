package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardRepository;

import java.util.List;

public class BoardImplService implements BoardService {

    public BoardImplService(BoardRepository repository) {
        this.boardRepository = repository;
    }

    private final BoardRepository boardRepository;


    @Override
    public Board save(Board board) {
        if(board.getAuthor() == null || board.getAuthor().equals("")) {
            throw new IllegalArgumentException("작성자 내용이 비어있어 등록할 수 없습니다.");
        }
        if(board.getContent() == null || board.getContent().equals("")) {
           throw new IllegalStateException("게시글 내용이 비어있어 등록할 수 없습니다.");
        }
        return boardRepository.save(board); // 제대로 값이 들어갔을 경우 repository에 저장
    }

    @Override
    public List<Board> findAll() {
        if(boardRepository.findAll().isEmpty()) {
            throw new IllegalStateException("게시글이 존재하지 않아 목록을 조회할 수 없습니다,");
        }
        return boardRepository.findAll();
    }
}
