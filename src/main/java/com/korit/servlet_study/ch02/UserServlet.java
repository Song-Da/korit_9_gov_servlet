package com.korit.servlet_study.ch02;

import lombok.AllArgsConstructor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

@WebServlet("/ch02/users")
public class UserServlet extends HttpServlet {

    private List<User> users;

    @Override
    public void init() throws ServletException {
        users = new ArrayList<>();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // username == "test"
        // 찾으면 User 객체 응답 (200), 못찾으면 해당 username 은 존재하지 않습니다 (404)
        List<User> foundUsers = users.stream()
                .filter(user -> user.getUsername().equals(req.getParameter("username")))
                .toList();

        User foundUser = foundUsers.isEmpty() ? null : foundUsers.get(0);

        resp.setCharacterEncoding(StandardCharsets.UTF_8.name()); // 캐릭터인코딩은 꼭 들어간다고 생각하면 됨
        if (Objects.isNull(foundUser)) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().println("해당 username 은 존재하지 않습니다.");
            return;
        }
        resp.getWriter().println(foundUser);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setName(name);
        user.setEmail(email);
        user.setPhone(phone);

//        User user = new User(username, password, name, email);

//        User user = User.builder()
//                .username(username)
//                .password(password)
//                .name(name)
//                .email(email)
//                .build();

        Map<String, String> error = validUser(user);

        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        if (!error.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println(error);
            return;
        }

        users.add(user);
        System.out.println(users);
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getWriter().println("사용자 등록 완료");
    }

    private Map<String, String> validUser(User user) {
        Map<String, String> error = new HashMap<>();

        Arrays.stream(user.getClass().getDeclaredFields()).forEach(f -> {
            f.setAccessible(true);
            String fieldName = f.getName();
            System.out.println(fieldName);
            try {
                Object fieldValue = f.get(user);
                System.out.println(fieldValue);
                if (Objects.isNull(fieldValue)) {
                    throw new RuntimeException();
                }
                if (Objects.toString(fieldValue).isBlank()) {
                    throw new RuntimeException();
                }
            } catch (IllegalAccessException e) {
                System.out.println("필드에 접근할 수 없습니다.");
            } catch (RuntimeException e) {
                error.put(fieldName, "빈 값일 수 없습니다.");
            }
        });

        return error;
    }

}

/**
 * 이를 리플렉션이라고 함.
 * 클래스 안에 든 모든 정보들을 다 다룰 수 있게 됨.
 * 변수명을 가져올 수 있고 그 안에 든 값을 가져올 수 있고 메서드 강제 실행도 가능함. private 를 강제로 반대로 바꿀 수 있다거나...
 * Object 는 리플렉션 강의를 보아라.
 *
 * 서블릿을 하나 만들면 doGet 을 여러개 정의할 수 없다 (메서드 2개 똑같이 정의X)
 * doPost
 * 내가 클라이언트고 요청을 했는데 만약에 서블릿 2개를 만들었다 치면 요청 시 어느쪽으로 가나? a, b 서블릿이 있는데
 * 주소를 보고 찾아가는데 서로 다른 주소에는 존재할 수 있음. 요청할 때 Get 은 조회를 위한 기능을 가지고 있다.
 * 요청을 하면 무조건 응답을 주어야 한다.
 * 
 * 포스트맨에서 사용자이름 조회할 때 달리 나오지 않고 그냥 생으로 나오는데 이는 toString 때문에 이렇게 출력이 됨.
 *
 *
 *
 *
 */