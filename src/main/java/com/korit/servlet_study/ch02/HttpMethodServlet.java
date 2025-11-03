package com.korit.servlet_study.ch02;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * HTTP 프로토콜 Method
 * 
 * ※ 정의가 이렇다는 뜻이 요구사항에 따라서 조금씩 달라질 수 있음.
 *    최대한 이런 식으로 기능을 만들어줘야 한다.
 * 
 * 1. Get
 *      - 용도: 리소스 조회 (리소스란? 데이터를 뜻함.)
 *      - 특징:
 *          서버로부터 데이터를 요청만 하고 수정하지 않음 (단순히 조회만 하는 것. 바꿔서 가지고 오면 안 됨)
 *          요청 데이터(파라미터)가 URL 에 포함됨 (서버와 클라이언트가 있는데 사용자들 중에서 성이 김씨인 사람 찾아와. 하면 서버가 데이터 베이스만 가지고 찾아오는 것. 찾아와서 서버가 정리를 해서 클라이언트에게 돌려줌. 이때 김씨 데이터를 파라미터라고 함.)
 *          (물음표 뒤에 키 밸류 키 밸류가 나오는 게 Get 에서 사용된 요청 데이터)
 *          ex: http://test.com/users?username=test1234 (물음표 뒤에가 요청 파라미터)
 *          브라우저 히스토리에 남음 (뒤로가기 버튼을 누를 수 있는 게 이것.)
 *          북마크 가능 (즐겨찾기. 브라우저 자체에서 지원)
 *          ★캐싱 가능 (중요함.
 *          멱등성 있음
 *          
 * 2. Post
 *      - 용도: 새로운 리소스 생성
 *      - 특징:
 *          서버에 데이터를 전송하여 새로운 리소스 생성
 *          요청 데이터가 HTTP Body 에 포함됨
 *          브라우저 히스토리에 남지 않음
 *          캐싱되지 않음
 *          멱등성 있음
 *
 * 3. Put
 *      - 용도: 리소스 전체 수정/생성
 *      - 특징:
 *          리소스가 있으면 전체를 교체, 없으면 생성
 *          전체 데이터를 전송해야 함
 *          멱등성 있음
 *
 * 4. Patch
 *      - 용도: 리소스 부분 수정
 *      - 특징:
 *          리소스의 일부만 수정
 *          Put 보다 효율적(변경할 필드만 전송)
 *          멱등성 있음
 * 
 * 5. Delete
 *      - 용도: 리소스 삭제
 *      - 특징:
 *          지정된 리소스를 삭제
 *          멱등성 있음 (연산을 한 번 처리를 하게 되면 똑같은 연산이 더 들어와도 똑같은 값으로 유지가 됨. 하지만 우리가
 *          이런 특징을 가질 수 있게끔 짜주어야 함. || GET, PUT, DELETE)
 * 
 * 6. HEAD
 *      - 용도: 리소스 존재여부 또는 메타데이터 확인 (꼭 헤드로 안 해도 되고 Get 으로 확인해도 됨. 여기서 메타데이터란?
 *      프로그램 안에서 세팅되어 있는 기본값, 기본 세팅들... 정보들이 메타데이터. 만약 다른 라이브러리를 쓰게 된다?
 *      누가 쓰고 만들었고를 메타데이터가 확인함. 쓸 이링 잘 없긴 함.)
 *
 * 7. OPTIONS
 *      - 용도: HTTP 메서드의 존재여부 또는 CORS 프리플라이트 요청에 사용
 *      
 * 8. CONNECT
 *      - 용도: 프록시 서버를 통한 터널링에 사용, SSL 연결에 활용됨
 *
 * 9. TRACE
 *      - 용도: 디버깅, 요청 경로 루프백 테스트
 *
 */

@WebServlet("/ch02/method") // 주소에 get post 를 명시하지 않음. 이미 메서드 자체가 나눠어져 있기 때문에.
public class HttpMethodServlet extends HttpServlet {
    Map<String, String> datas = new HashMap<>(Map.of(
            "name", "김준일",
            "age", "32",
            "address", "동래구"
    ));
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {



        System.out.println("GET 요청 들어옴"); // 요청 req, 응답 resp



        // 요청
        System.out.println(req.getMethod());
        // 요청 데이처(파라미터)
        System.out.println(req.getParameter("datasKey")); // 파라미터 위에 마우스를 올려보면 리턴 값이 Str 임.
        String datasKey = req.getParameter("datasKey");

        System.out.println(datas.get(datasKey));
        /// ///////////////////////////////////////////
        // 응답
        resp.setContentType("text/html"); // 응답 형식을 어떤 것으로 할 건지. 응답 컨텐츠 타입이
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name()); // StandardCharsets.
        PrintWriter out = resp.getWriter();
        out.println(datas.get(datasKey));

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("POST 요청 들어옴");

        // 요청
        System.out.println(req.getMethod());
        // 요청 데이처(파라미터)
        System.out.println(req.getParameter("textData"));
        datas.put(req.getParameter("keyName"), req.getParameter("value"));
        /// ///////////////////////////////////////////
        resp.setStatus(201); // 리소스 생성 성공 시 201 로 돌려준다.
        resp.setContentType("text/plain");
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.getWriter().println("데이터 추가 성공!!");


    }
}







/**
 * CRUD
 * 어떠한 일이 생기든 간에 이 안에서 논다.
 *
 * 이름, 나이 데이터가 있는 상태에서 Put 을 하면 동시에 둘 다 바꾸겠다는 의미
 * 이름만 내가 수정하고 싶다? 그러면 데이터를 이거 바꿔달라 하고 이름을 전송하는데 만약에 Put 요청 시 나이를 전송하지 않으면
 * 나이는 0 으로 바뀌어버림. 이름만 바꾸더라도 기존의 데이터를 포함하고 있어야 함.
 * Patch 를 쓴다면 안 들어온 데이터에 대해서는 변경 기능은 돌아가지 않게끔 함.
 * Patch 는 바꿔달라 한 이름만 바꿔줌
 *
 * 만약 자기소개 데이터 내용 aaa 가 있는데 이걸 지우고 싶을 때는 뭘 써야 하나?
 * Put 요청을 써야 한다. 지우고 보낼 텐데 패치에게 보내면 수정 사항이 없다고 인식을 함.
 * 새로운 글자를 하나라도 써야 수정을 해주는데 다 지우면 변경 사항이 없다. 빈 값을 적용하는 걸 가지고 싶다면
 * Put 요청을 하면 정상적으로 기능을 해준다.
 *
 * 짜기 나름이지만 Patch 를 불러도 Put 처럼 쓸 수도 있고 무조건 수정 동작을 하지 않음. 그저 동작에 대한 이름만 붙여준 거라서
 * Patch 요청을 날리면 이렇게 꼭 동작하는 게 아니라 동작하게끔 우리가 만들어줘야 함.
 * Put 또한 이건 수정하지 말라는 코드를 짜주게 된다면 하나만 수정이 가능하고... 정말 짜기 나름이며 분류를 위해 이름을 이렇게 붙인 것 뿐.
 *
 * 어떠한 요청이든지 간에 정보들이 req 안에 들어가잇구나.
 *
 *
 * -----
 *
 *
 * 메소드 뒤에 물음표를 붙이면 쿼리파람즈가 바뀌는데 키값은 get 이면 getter 인데 파라미터를 가지고 온다는 뜻.
 * 404 는 주소의 문제, 405 는 메서드를 지원하지 않음의 문제
 *
 * 데이터를 추가했을 때 성공과 응답에 대한 데이터 처리를 해주어야 함.
 *
 * http status 는 100 번대 부터 500 번대까지 있음
 * 각각의 번호들 마다 응답에 대한 의미를 가지고 있음.
 * 정보 응답이란? (100) 서버가 가지고 있는 정보를 응답 받는데 이때 서버가 가지고 있는 정보란 ip 주소나 서버가 잘 살아서 동작하는지
 * 데이터 베이스와 커넥션이 어느 정도 있는지 트래픽이 많은지에 대한 정보. (잘 안 씀)
 *
 * 성공 응답이란? (200)
 * 성공했을 떄는 굳이 디테일하게 나눌 필요가 없다.
 *
 * 리다이렉션 (리디렉션) 메시지란? (300)
 * a 라는 서버에 요청을 날렸는데 a 라는 서버가 이건 내가 할 수 없다 차선책으로 다른 서버에 요청을 전달해서
 * 서버를 프론트에 보내는 걸 리다이렉션
 * 301 과 302 요청이 많이 뜸.
 *
 * 400 번과 500 번이 제일 중요함. 왜? 오류 응답을 처리해주는 곳이라서. 오류가 난 건 우리가 해결을 해야 하니까.
 * 이쪽은 많이 알수록 좋다.
 *
 * 클라이언트 에러 응답이란? (400)
 * 오류는 디테일할수록 좋다. 무슨 오류가 난 건지 세세하게 알 수 있으니까.
 * 401 은 처음의 문조차 열지 못한 로그인이 되지 않음. 403 은 한 단계 들어갔지만 접근의 권한이 없음.
 * 토큰은 마패라고 생각하면 됨. 이게 있으면 어디든 접속할 수 있음. 마패 안에도 계급에 따라서 권한이 달라짐.
 * 400 네가 보내준 데이터가 잘못되었다는 건 모두 400 으로 할 것 같음. 그냥 돌려주는 메시지를 정보가 잘못됐다. 이거 아니다 라고
 * 출력시키면 다 된다.
 *
 * 서버 에러 응답이란? (500)
 * 이는 우리의 잘못. 백엔드의 오류이기 때문에 개발자가 코드를 수정해야 함.
 *
 *
 */