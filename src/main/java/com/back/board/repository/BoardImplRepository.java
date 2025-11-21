package com.back.board.repository;


import com.back.board.DAO.Board;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BoardImplRepository implements BoardRepository {

    private static final Map<Long, Board> boards = new HashMap<Long, Board>(); // Board 객체를 Map 형태의 key, value 형태로 해서 받고 HashMap 객체 생성해서 저장
    private static long sequence = 0L; // 게시판 등록시 자동으로 번호 증가하게 세팅 예정

    public static void clearStore() { // 저장소 초기화 시키는 로직
        boards.clear();
        sequence = 0L;
    }

    // 김영한 강의 참고함
    @Override
    public Board save(Board board) { // 게시판 등록
        board.setId(++sequence); // 게시판 번호 자동 증가
        boards.put(board.getId(), board); // Map에 저장하는 로직
        return board;
    }

    @Override
    public List<Board> findAll() { // 게시판 전체 목록 조회
        return new ArrayList<Board>(boards.values()); // ArrayList를 만들어서 Board 객체 값들을 보여줌
    }

    @Override
    public Board findById(long boardId) { // id 통해서 선택 (수정, 삭제 등에 필요)
        return boards.get(boardId);
    }

    @Override
    public Board update(Board board) { // 게시글 수정
        Board updatedBoard = findById(board.getId());

        updatedBoard.setAuthor(board.getAuthor());
        updatedBoard.setContent(board.getContent());

        return updatedBoard;
    }

    @Override
    public Board delete(Board board) { // 게시글 삭제
        Board deletedBoard = findById(board.getId());

        if (deletedBoard != null) {
            boards.remove(deletedBoard.getId());
        }
        return deletedBoard;
    }
}
