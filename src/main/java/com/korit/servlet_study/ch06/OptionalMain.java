package com.korit.servlet_study.ch06;

import java.util.NoSuchElementException;
import java.util.Optional;

public class OptionalMain {
    public static void main(String[] args) {
        // Optional 객체 생성
        Optional<String> stringOptional1 = Optional.empty();
        Optional<String> stringOptional2 = Optional.of("데이터");
        Optional<String> stringOptional3 = Optional.ofNullable(null);

        boolean flag = true;
        Optional<String> op = Optional.ofNullable(flag ? "데이터1" : null); // flag 가 true 인지 false 인지에 따라서 값을 줌.
        System.out.println(op);

        // optional 에서 값 가져오기 (get 자체가 불가능)
//        System.out.println(op.get());   // null 인 경우에는 값을 가져오지 못함.
        System.out.println(op.orElseGet(() -> "데이터")); // 없으면 null 을 반환하고 있으면 데이터를 가져옴
        System.out.println(op.orElseGet(() -> null));
        System.out.println(op.orElse("데이터3")); // 대체될 수 있는 것.

        // 조건부로 값 가져오기 (비었는지 줄 수 있는지 확인함)
        System.out.println(op.isEmpty());
        System.out.println(op.isPresent());
        if (op.isPresent()) {
            System.out.println(op.get());
        } else {
            System.out.println("null");
        }

        // 조건부 + Optional (만약에 값이 있으면)
        op.ifPresent(value -> System.out.println("값이 있으면 " + value));
        op.ifPresentOrElse(
                value -> System.out.println("값이 있으면 " + value),
                () -> System.out.println("값이 없어서 이거 실행됨")
        );

        try {
            String data = op.orElseThrow();
            System.out.println("예외 안 터지고 살행됨: " + data);
        } catch (NoSuchElementException e) {
            System.out.println("예외 터짐");
        }

        try {
            String data = op.orElseThrow(() -> new RuntimeException("내가 생성한 예외"));
        } catch (NoSuchElementException e) {
            e.printStackTrace();
            System.out.println("이쪽으로 예외 처리함");
        }

    }
}

/**
 * Optional 은 기본적으로 제네릭 타입을 가지고 있음.
 * new 가 되지 않고 . 을 찍어서 3가지 ofNullValue, empty()
 * empty 처럼 비어있는 상태로 만들 수도 있고 of 에는 null 을 쓸 수 없고 값을 넣어줘야 한다. ofNullable 은 값을 넣어줘도
 * 안 넣어줘도 되는 것. 그럼 보통 가장 뭐가 많이 쓰이나?
 * 3번째인 ofNullable 을 많이 쓴다.
 *
 */