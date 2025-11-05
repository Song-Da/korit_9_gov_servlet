package com.korit.servlet_study.ch04;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ch04/filter")
public class FilterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("요청 들어옴");
    }
}

/**
 * 서블릿이 응답하지 않고 포스트맨이 톰캣에 요청을 날리기 때문에 톰캣이 응답을 해줘야하는 구조.
 * 요청과 응답에 대한 건 톰캣에서 생성이 되고... 넘겨지고 넘겨진다는 것.
 *
 * 필터라는 것은?
 * 서블릿으로 바로 들어가지 않고 필터들을 거쳐서 들어가게 됨
 *
 *
 *
 */