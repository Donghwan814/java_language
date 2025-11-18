package com.back.board.repository;

import com.back.board.DAO.Board;

import java.util.List;

public interface BoardRepository {

    public Board save(Board board); // 게시판 등록

    List<Board> findAll(); // 게시글 전부 조회


}
