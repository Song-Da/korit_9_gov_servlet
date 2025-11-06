package com.korit.servlet_study.ch08;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/ch08/board")
public class BoardServlet extends HttpServlet {
    public List<Board> boards = new ArrayList<>();

    @Override // 요청 쪽에서 필요한 건 없는데...
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());

        resp.setContentType("application/json");

        ObjectMapper mapper = new ObjectMapper();
//        Board board = mapper.writeValue(); // 몰르겠군..

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());

        resp.setContentType("application/json"); // json 데이터를 전달할 때는 표준화되어있음. application

        BufferedReader br = req.getReader();

        StringBuilder stringBuilder = new StringBuilder();
        String str;

        while ((str = br.readLine()) != null) {
            stringBuilder.append(str); // while 을 쓸 필요가 없음.
        }
        String json = stringBuilder.toString();

        ObjectMapper objectMapper = new ObjectMapper();
        Board board = objectMapper.readValue(json, Board.class);

        System.out.println(json);
        boards.add(board);

        Response response = new Response("메시지 작성"); // 객체 생성. json 문자열로 바꿔야 함.
        System.out.println(response);
//        resp.getWriter().println("와"); // 문자열로 응답을 준다.

        objectMapper.writeValue(resp.getWriter(), response); // response 객체가 응답으로 와야 하는데
        // response.getWriter 하ㅋ
        // text/html,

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
 * 버퍼드리더를 만들려면 인풋스트림이 꼭 필요하다?
 * 인풋 스트림이란 줄 서있을 수 있는 통로
 *
 * 직렬화
 * 문자열 형태를 객체 자료 형태로 맞춰서 변경하는 것. Json 을
 *
 * 빌더를 호출하고 빌드 메소드를 끝에 두었을 때
 * 빌더에는 Allargu까지 포함되어 있음. 노아규는 비활성화 됨.
 * 그러나 json 은 리플렉션
 * 보드 안에 3개를 정의하고 1개만 보내거나 더많이 보내거나 해도 ㄱㅊ음
 * json 데이터에 맞춰서 들어감. json 입장에서는 json 의 키값만 알고있음.
 * 어떤 순서로 들어가있는지 알 수 없음. 잭슨 입장에서는 그러므로 올아규콘스트로
 * 매개변수명은 ABC
 * 깡통 객체를 만들고나서 값을 바꾸려면 setter ... setter 의 특징은?
 * 각각의 세터들을 찾을 수 있다 키값과 똑같이 생긴 세터를
 * 그러니까 노아규로 생성해도 된다 그러나 빌더만 두었디? 올아규가 노아규를 잡아먹음
 * 그래서 @빌더를 걸어줄 때 @노아규를 걸어줘야 함
 *
 * while 을 없애고 json 으로 줄일 수 있음.
 * 웬만하면 다 json 으로 주고
 */