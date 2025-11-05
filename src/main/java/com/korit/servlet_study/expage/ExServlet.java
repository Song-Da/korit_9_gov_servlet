package com.korit.servlet_study.expage;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/expage/ExServlet")
public class ExServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 응답의 타입 정함 (HTML, 인코딩 UTF-8 << 이건 거의 고정이라 봐도 무관)
        resp.setContentType("text/html;charset=UTF-8");

        // 작성할 펜 (Writer) 을 얻어옴
        PrintWriter out = resp.getWriter();

        // 응답 내용을 작성하는 루틴
        out.println("<html>");
        out.println("<head><title>A 의 인사</title></head>");
        out.println("<body>");

        // 동적으로 만든 결과물
        out.println("<h1>안녕하세요</h1>");
        out.println("<p>매일 루틴을 제대로 실행하자.</p>");

        // 만약 사용자가 이름을 입력했다면 그걸 받아서 응답하는 동적 처리를 했다.
        String userName = req.getParameter("name");
        if (userName != null) {
            out.println("<p>" + userName + "님, 출석 확인했습니다.</p>");
        }

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}
