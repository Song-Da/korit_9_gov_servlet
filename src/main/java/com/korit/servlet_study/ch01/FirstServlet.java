package com.korit.servlet_study.ch01;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class FirstServlet extends HttpServlet {
    // extends 는 HttpServlet 에 있는 걸 FirstServlet 에서 쓰려고 혹은 구조를 카피하기 위해서 상속을 한 것.
    // (추상 클래스는 생성 불가라서 extends 해서 구현해야 사용 가능) HttpServlet
    // 여기서 빨간 줄이 뜨지 않는 이유는 뭘까?
    // 상속을 했지만 추상 클래스긴 한데 추상 메서드가 하나도 없기 때문에 즉, 강제로 구현해야 할 게 없기 때문에 에러가 뜨지 않음.
    // 그럼 이대로 써도 된다는 뜻. 클래스는 무조건 쓰려면 생성을 해야 하는데 생성은 보통 메인에서 했다. 그런데 여기에 메인이 없다.
    // 서블릿은 WEB-INF 의 wed.xml 을 main 으로 봐도 된다. xml 이란?
    // json 이 쓰이기 전에는 xml 을 썼고, web-app 의 꺽쇠가 키값이고 이걸

    public FirstServlet() {
        System.out.println("FirstServlet 생성자 호출");
    } // 요청이 들어와야 이 객체가 생성이 된다. 다시 엔터를 누르면 생성자 호출이 더는 안 되는 게 하나의 객체만 만들어진 것.
    // 객체 생성은 단 한 번. 요청은 계속 들어옴
    // 요청이 일어났을 때 최초의 객체가 생성되고 이후로는 하나 더 생기지 않음.

    @Override
    public void init(ServletConfig config) throws ServletException {
        System.out.println("초기화");
        config.getServletContext().setAttribute("age", 32); // 컨텍스트라고 하는 객체를 get 으로 가지고 와서 거기에 Attribute 를 속성해줌. 그러니가 키 밸류로 데이터를 저장함 Map 느낌.
        // 일단 들고 들어가서 다운 캐스팅만 하면 언제든 다시 쓸 수 있다.
        // 콘텍스트 안에 많은 설정이 들어갈 것이고 서블릿 전체를 관리할 때 쓰는 객체임. 생명 주기는 서버가 실행하고 종료할 때까지 항상 존재함.
        // init 에 이런 초기 세팅이 있다는 걸 알아둬야 한다. 값을 넣어둘 수 있다 같은-
    }

    @Override
    public void destroy() {
        System.out.println("소멸");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("서비스 메서드 요청 들어옴");
    } // 요청이 들어왔는데 서비스로 감.

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("요청 들어옴");
    }
}
/**
 * 주소는 대소문자 섞어쓰지 않고 오로지 소문자만 사용하는 게 기본이다.
 * 404, 405 는 응답을 받은 거고 사이트에 연걸할 수 없음은 아예 안 받아준 건가?
 * 라기에는 어디에서 거절을 당했는지가 다르다.
 *
 * port 8081 이라는 서버는 아예 공실. 어디에도 열려있지 않은 집이니까 연결 거부를 한 거다. (내가)
 * 8080 으로 들어갔을 때 404 가 뜨는 건 8080 의 방에 Tomcat 이 살고 있다. 8080 포트 번호를 말하면
 * 서버 프로그램인 톰캣이 살고 있는 것이다. 이건 고정적이다.
 * 톰캣의 8080 집에는 exploded2 라는 이러한 방은 찾을 수 없다고 톰캣이 반응해준 것이다.
 * 하지만 저 2 를 지우고 나면 똑같은 404 지만 메시지가 하나 뜬다.
 * 서블릿 하나가 한 자리인 거고 그 자리의 이름은 ch1
 *
 * 파일을 찾아가는 게 아니라 객체를 찾아갈 수 있도록 도와주는 건 서블릿이다.
 * 자바 프로그램 안에서 도는 걸 찾아라 = 서블릿
 *
 * 405 허용되지 않은 메소드는 일단 자바 프로그램의 FirstServlet 까지 들어왔지만 Get 이 없기 때문에 그거 됨.
 * 여기서 get 처리를 해주면 빈 화면이 뜨는데 거부 당한 게 아니라 무사히 들어온 상태가 됨.
 *
 *
 * protected 상속 관계에서는 쓸 수 있는 것. HttpServlet 클래스는
 * void 는 리턴이 없고 doGet 메서드가 아무것도 리턴하지 않는다는 뜻. 첫번쨰 매개변수는 리퀘스트를 받고 두번쨰는 리스폰스를 받고
 * throws 는 이걸 받는다는 뜻.
 *
 * 생명주기 <- 서버가 종료될 때까지 살아있음.
 * 1. init - 서블릿을 초기화하여 "처음 한 번만 실행"
 * 2. service - 요청이 들어올 때마다 doGet(), doPost() 메소드로 분기
 * 3. destroy - 종료 요청이 있을 때 (메모리 상에서 삭제가 될 때) 메소드가 실행됨.
 * 싱글톤 개념
 *
 * init 은 인스턴스 메서드
 * ServletConfig config
 *
 *
 * :: 정리 ::
 *
 * 웹서버를 쓰는 건 파일이나 html 이나 정보들을 받기 위해서, 포트 번호는 서버 PC 안에 식별할 수 있는 번호
 * 8080 으로 들어와서 서버 안에 잇는 프로젝트를 타고 들어오면 그 안에 서블릿이 들어가 있고. 파일 직접 접근도 가능한데 파일명을 쓰면 됨. webapp 폴더.
 * 웹에서 봤던
 *
 * 서버가 실행되고 서버가 종료될 때까지 실행되는 전역영역 서블릿에 대한 세팅들이 다 되어있는 객체
 * 거기다 setAttribute 는 전역영역이니까 언제든지 꺼내쓸 수 있음. 안에 다 오브젝트이기 때문에 아무거나 다 넣어도
 * 괜찮음. 초기화를 시키고 나서 서비스 부분이 계속 호출되다가 프로젝트 재생 버튼을 누르면 서버가 종료되는데
 * 서버가 종료되기 전 디스트로이가 일어남. 저장하거나 로그를 정리할 일이 생기면 하면 되고...
 *
 *
 *
 */