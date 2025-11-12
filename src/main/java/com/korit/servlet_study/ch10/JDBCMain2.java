package com.korit.servlet_study.ch10;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class JDBCMain2 {
    public static void main(String[] args) {

        final String URL = "jdbc:mysql://localhost:3309/student_db";
        final String USERNAME = "root";
        final String PASSWORD = "1q2w3e4r";

        String searchData = "프로그래밍언어론"; // 빈칸을 주면... 모든 걸 포함하기 때문에 과목에 대한 걸로 다 출략됨

        try {
            // 1. DB Connection
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            // 2. SQL 작성
            String sql = """
                    select 
                        ct.course_id,
                        ct.course_code,
                        ct.course_name,
                        pt.professor_id,
                        pt.professor_name,
                        ct.credit,
                        ct.enrollment_capacity,
                        ct.classroom
                    from
                        course_tb ct
                    join professor_tb pt on pt.professor_id = ct.professor_id
                    where
                        ct.course_name = ?
                    """; // 위의 코드 뒤에 like concat('%', ?, '%')를 붙이면 ~처럼 생긴 게 나옴. concat 에 의해서 작은 따옴표가 붙은 상태.
            // 3. SQL문 실행을 위한 PreparedStatement 생성
            PreparedStatement ps = connection.prepareStatement(sql);
            // 4. ? 와일드카드 위치에 값 맵핑(1 = 몇 번째 물음표인지)
            ps.setString(1, searchData);
            // 5. 결과를 ResultSet 객체로 가져오기
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
//                Map<String, Object> resultMap = Map.of(
//                        "course_id", rs.getInt("course_id"),
//                        "course_code", rs.getString("course_code"),
//                        "course_name", rs.getString("course_name"),
//                        "professor_name", rs.getString("professor_name"),
//                        "credit", rs.getInt("credit"),
//                        "enrollment_capacity", rs.getInt("enrollment_capacity"),
//                        "classroom", rs.getString("classroom")
                Map<String, Object> resultMap = new LinkedHashMap<>();
                resultMap.put("course_id", rs.getInt("course_id"));
                resultMap.put("course_code", rs.getString("course_code"));
                resultMap.put("course_name", rs.getString("course_name"));
                resultMap.put("professor_name", rs.getString("professor_name"));
                resultMap.put("credit", rs.getInt("credit"));
                resultMap.put("enrollment_capacity", rs.getInt("enrollment_capacity"));
                resultMap.put("classroom", rs.getString("classroom"));
                System.out.println(resultMap);
//                );
//                System.out.println(resultMap);

                @Data
                @AllArgsConstructor
                class Professor {
                    private int professorId;
                    private String professorName;
                }

                @Data
                @AllArgsConstructor
                class Course {
                    private int courseId;
                    private String courseCode;
                    private String courseName;
                    private Professor professor;
                    private int credit;
                    private int enrollmentCapacity;
                    private String classroom;
                }

                Course course = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_code"),
                        rs.getString("course_name"),
                        new Professor(rs.getInt("course_id"), rs.getString("professor_name")),
                        rs.getInt("credit"),
                        rs.getInt("enrollment_capacity"),
                        rs.getString("classroom")
                );
                System.out.println(course);
                // 객체로 만드는 편이 좀 보기가 편한가?
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("데이터 베이스 연결 실패.");
        }
    }
}
