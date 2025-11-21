package com.back;

import com.back.board.DAO.Board;
import com.back.board.controller.BoardController;
import com.back.board.repository.BoardImplRepository;
import com.back.board.service.BoardImplService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BoardImplRepository repository = new BoardImplRepository(); // 게시글 CRUD 담당
        BoardImplService service = new BoardImplService(repository); // 검증 판단 담당
        BoardController controller = new BoardController(service); // 입출력 담당

        Scanner scanner = new Scanner(System.in); // 자바에서는 사용자가 입출력해서 값 입력 위해 scanner 객체 생성해서 사용

        while (true) { // 반복해서 명령에 종료를 입력하면 프로그램일 종료되게끔 설계
            System.out.print("명령) ");
            String command = scanner.nextLine();

            try {
                if (command.equals("등록")) {
                    System.out.print("작성자: ");
                    String author = scanner.nextLine();

                    System.out.print("내용: ");
                    String content = scanner.nextLine();

                    Board board = new Board(0L, author, content);

                    controller.board(board); // 입출력 담당 controller에 저장 이후 service에서 검증 로직 걸치고 이상 없을 경우 레포에 저장

                    System.out.println("내용 : " + board.getContent());
                    System.out.println("작성자 : " + board.getAuthor());
                    System.out.println(board.getId() + "번 게시글이 등록되었습니다.");
                }
                else if (command.equals("목록")) {
                    System.out.println("번호 / 작성자 / 내용");

                    List<Board> boards = controller.boards();
                    for (Board board : boards) {
                        System.out.println(board.getId() + " / " + board.getAuthor() + " / " + board.getContent());
                    }
                }
                else if (command.equals("수정")) {
                    System.out.println("수정할 게시글 번호: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();

                    Board updateBoard = service.findById(id);

                    if (updateBoard == null) {
                        System.out.println(updateBoard.getId() + "번 게시글이 존재하지 않습니다.");
                    } else {
                        System.out.println("내용(기존): " + updateBoard.getContent());
                        System.out.println("작성자(기존): " + updateBoard.getAuthor());

                        System.out.print("작성자 수정: ");
                        String newAuthor = scanner.nextLine();

                        System.out.print("내용 수정: ");
                        String newContent = scanner.nextLine();

                        System.out.println("내용: " + newAuthor);
                        System.out.println("작성자: " + newContent);
                    }
                }
                else if (command.equals("삭제")) {

                    System.out.println("삭제할 게시글 번호: ");
                    Long id = scanner.nextLong();

                    Board deleteBoard = service.findById(id);

                    if (deleteBoard == null) {
                        System.out.println(deleteBoard.getId() + "번 게시글이 존재하지 않습니다.");
                    } else {
                        service.delete(deleteBoard);
                        System.out.println(deleteBoard.getId() + "번 게시글이 삭제되었습니다.");
                    }
                }
                else if (command.equals("종료")) {
                    break;
                }
                else {
                    System.out.println("잘못된 명령입니다.");
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        scanner.close();
    }
}
