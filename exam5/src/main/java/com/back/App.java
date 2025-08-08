package com.back;

import com.back.dto.request.WiseSayingRequest;
import com.back.dto.request.WiseSayingUpdateResponse;
import com.back.dto.response.PageResponse;
import com.back.dto.response.SearchResponse;
import com.back.dto.response.WiseSayingResponse;
import com.back.dto.response.WiseSayingSearchResponse;

import java.awt.print.Pageable;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class App {

    public Scanner sc = new Scanner(System.in);
    private final WiseSayingController wiseSayingController = new WiseSayingController();
    public void run() throws IOException {
        String command = "";
        System.out.println("== 명언 앱 ==");
        while (!command.equals("종료")){
            System.out.print("명령) ");
            command = sc.nextLine();
            if(command.equals("등록")){
                System.out.print("명언 : ");
                String content = sc.nextLine();
                System.out.print("작가 : ");
                String author = sc.nextLine();
                WiseSayingRequest request = WiseSayingRequest.of(content, author);

                int id = wiseSayingController.createWiseSaying(request);

                System.out.printf("%d번 명언이 등록되었습니다.\n", id);
            } else if (command.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");
                List<WiseSaying> response = wiseSayingController.getWiseSayings();
                int size = Math.min(response.size(), 5);
                for (int i = 0; i < size; i++) {
                    System.out.println("%d / %s / %s".formatted(response.get(i).getId(), response.get(i).getAuthor(), response.get(i).getContent()));
                }
                System.out.println("----------------------");
                System.out.print("페이지 : ");
                int pageSize = (response.size() + 4) /5;
                for (int i = 1; i <= pageSize; i++) {
                    if (i != 1)
                        System.out.print(" / %d".formatted(i));
                    else
                        System.out.print("[1]");

                    if (i == pageSize)
                        System.out.print("\n");
                }
            } else if (command.contains("삭제?id=")) {
                String response = wiseSayingController.deleteWiseSaying(command);
                System.out.println(response);
            } else if (command.contains("수정?id=")) {
                WiseSayingResponse response = wiseSayingController.getWiseSayingById(command);
                if(response.findId() != -1){
                    System.out.println("명언(기존) : " + response.content());
                    System.out.print("명언 : ");
                    String updateContent = sc.nextLine();
                    System.out.println("작가(기존) : " + response.author());
                    System.out.print("작가 : ");
                    String updateAuthor = sc.nextLine();
                    WiseSaying updatewiseSaying = new WiseSaying(response.id(), updateContent,updateAuthor);
                    WiseSayingUpdateResponse request = WiseSayingUpdateResponse.of(updatewiseSaying, response.findId());
                    wiseSayingController.updateWiseSaying(request);
                } else {
                    System.out.println(response.msg());
                }
            } else if (command.equals("빌드")) {
                String msg = wiseSayingController.createAllWiseSayingJson();
                System.out.println(msg);
            } else if (command.contains("목록?")) {
                WiseSayingSearchResponse wiseSayingSearchResponse = wiseSayingController.searchWiseSayings(command);
                PageResponse pageResponse = wiseSayingSearchResponse.pageResponse();
                List<WiseSaying> list = pageResponse.content();
                SearchResponse response = wiseSayingSearchResponse.searchResponse();
                if(wiseSayingSearchResponse.hasKeywordType()) {
                    System.out.println("----------------------");
                    System.out.println("검색타입 : " + response.keywordType());
                    System.out.println("검색어 : " + response.keyword());
                    System.out.println("----------------------");
                }

                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                int page = pageResponse.page();
                int first = (page - 1) * 5;
                int last = Math.min(first + 5, list.size());
                for (int i = first; i < last; i++) {
                    System.out.println("%d / %s / %s".formatted(list.get(i).getId(), list.get(i).getAuthor(), list.get(i).getContent()));
                }

                System.out.println("----------------------");
                System.out.print("페이지 : ");
                for (int i = 1; i <= pageResponse.totalPages(); i++) {
                    if (i != 1)
                        System.out.print(" / ");
                    if (i == pageResponse.page()){
                        System.out.print("[%d]".formatted(i));
                    } else {
                        System.out.print(i);
                    }
                    if (i == pageResponse.totalPages())
                        System.out.print("\n");
                }
            } else {
                System.out.println("명령어가 존재하지 않습니다.");
            }
        }
        System.out.println("프로그램 다시 시작\n");
        System.out.println("명령) 목록");
        wiseSayingController.getWiseSayings();
        wiseSayingController.createWiseSayingJson();
    }
}
