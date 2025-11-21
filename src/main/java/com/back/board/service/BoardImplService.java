package com.back.board.service;

import com.back.board.DAO.Board;
import com.back.board.repository.BoardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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

    @Override
    public Board findById(long boardId) {
        return boardRepository.findById(boardId);
    }

    @Override
    public Board update(Board board) {
        Board updatedBoard = findById(board.getId());
        if(updatedBoard == null) {
            throw new IllegalStateException("게시글 번호가 존재하지 않아 수정할 수 없습니다.");
        }
        if(board.getAuthor() == null || board.getAuthor().equals("")) {
            throw new IllegalStateException("작성자 값이 비어있어 수정할 수 없습니다.");
        }
        if(board.getContent() == null || board.getContent().equals("")) {
            throw new IllegalStateException("게시글 값이 비어있어 수정할 수 없습니다.");
        } else {
            updatedBoard.setAuthor(board.getAuthor());
            updatedBoard.setContent(board.getContent());
        }
        return boardRepository.save(updatedBoard); // 새로 넣은 값을 저장
    }

    @Override
    public Board delete(Board board) {
        Board deletedBoard = findById(board.getId()); // 삭제 게시글 id 찾음
        if(deletedBoard == null) {
            throw new IllegalStateException("게시글 번호가 존재하지 않아 삭제할 수 없습니다.");
        } else {
            boardRepository.delete(board); // 게시글 번호 찾은거 삭제
        }
        return deletedBoard;
    }
}
