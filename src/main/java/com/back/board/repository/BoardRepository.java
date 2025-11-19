package com.back.board.repository;

import com.back.board.DAO.Board;

import java.util.List;

public interface BoardRepository {

    Board save(Board board); // 게시판 등록

    List<Board> findAll(); // 게시글 전부 조회

    Board findById(long boardId); // id를 매개변수로 입력받아서 특정 게시글을 수정하거나 삭제하게 설계

    Board update(Board board);

    Board delete(Board board);
}
