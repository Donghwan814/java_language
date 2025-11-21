package com.back.board.service;

import com.back.board.DAO.Board;

import java.util.List;

public interface BoardService {
    Board save(Board board); // 게시판 등록

    List<Board> findAll(); // 게시글 전부 조회

    Board findById(long boardId); // 게시글 번호 찾아서 수정 삭제할 때 사용할 예정

    Board update(Board board); // 게시글 수정

    Board delete(Board board); // 게시글 삭제
}
