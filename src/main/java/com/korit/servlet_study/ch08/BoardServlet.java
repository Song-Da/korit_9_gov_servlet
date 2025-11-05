package com.korit.servlet_study.ch08;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@WebServlet("/ch08/board")
public class BoardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());

        BufferedReader br = req.getReader();

        StringBuilder stringBuilder = new StringBuilder();
        String str;

        while ((str = br.readLine()) != null) {
            stringBuilder.append(str);
        }
        String json = stringBuilder.toString();
        System.out.println(json);
    }
}
// json 을 만들고 str 과 더해주는 건데 근데 왜 빌더를 만드는 거지 빌더가 뭐지?

/**
 * url 정해주는 건 서버가 함.
 * 400 번대는 클라이언트 잘못 500 번대는 서버 잘못
 * 주소를 정하는 것도 어느정도 규칙이 있기는 함.
 *
 * super.어쩌구 지우는 게 필수. 그러지 않을 시 오류남
 * inputStream 을 가지고 bufferdReader(한줄씩 가져옴) - inputStreamReader.read().
 *
 * while(true) {String str = br.readline();}
 * json 스트링빌더 or += 쓰든... str
 *
 * inputStream 은 데이터가 들어올 수 있는 입력 받는 통로 (ex: 동물원 대기열)
 * StreamReader 는 하나씩 나르는 역할을 하는 이동 수단
 * 삽질로 치자면 10m 거리를 한 번  처고 담고
 * buffer 는 한번에 묶을 수 있는 공간
 *
 * 묶어서 한번에 읽을 수 있도록 하는 게 버퍼드리더
 * 메모리 공간을 하나 더 만들어내야 함. 삽으로 퍼서 날랐는데 트럭에 펀 걸 담음 이는 비용의 발생
 * 데이터가 한번에 많이 이동하면 전송 속도가 늦어짐
 * 버퍼를 너무 크게 해도 좋지 않다. 최적의 용량을 선택함
 * 버퍼드리더가 그거...
 *
 *
 */