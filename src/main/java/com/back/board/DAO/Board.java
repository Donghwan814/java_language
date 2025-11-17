package com.back.board.DAO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Board {

    private long id; // 게시판 번호

    private String author; // 게시판 작성자

    private String content; // 게시판 내용

    public Board(long id, String author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }
}

