package com.korit.servlet_study.expage.copy08;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/expage/copy08/board")
public class BoardServlet extends HttpServlet {

    List<Board> boards = new ArrayList<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("서버 연결됨");
        req.setCharacterEncoding(StandardCharsets.UTF_8.name()); // 문자열로 변환

        ObjectMapper objectMapper = new ObjectMapper(); // ObjectMapper 가 무슨 기능을 가지고 있지? 새로 선언을 해주는 거?

    }
}
