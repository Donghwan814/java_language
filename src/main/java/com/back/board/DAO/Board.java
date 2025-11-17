package com.back.board.DAO;

public class Board {

    private int id; // 게시판 번호

    private String author; // 게시판 작성자

    private String content; // 게시판 내용

    Board(int id, String author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }
}
