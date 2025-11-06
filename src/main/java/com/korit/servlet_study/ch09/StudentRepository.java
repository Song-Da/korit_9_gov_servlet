package com.korit.servlet_study.ch09;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StudentRepository {
    private List<Student> students = new ArrayList<>();
    private int autoId = 20250001;

    public void insert(Student student) {
        student.setId(autoId++);
        students.add(student);
        System.out.println(students);
    }

    public List<Student> findAllBySearchNameValue (String searchNameValue) {
        if (Objects.isNull(searchNameValue)) {
            return students;
        }
        return students.stream()
                .filter(student -> student.getName().contains(searchNameValue))
                .toList();
    }
}

// 서블릿이 다 하던 걸 떼와서 붙이는 곳이 레포지토리

/**
 * 여기서 왜 굳이 싱글톤을 쓰냐하면 바로 알아볼 수 있으니까.
 * 아무도 말해주지 않아도 혼자 알 수 있고 더이상 외부에서 생성이 불가하게 걸어뒀으니까
 * 낭비가 생기지 않음. 똑같은 주소를 참조하면 실수없이 재사용이 가능하지만 동작이 이상하게 작동하기는 함.
 *
 */