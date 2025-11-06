package com.korit.servlet_study.ch08;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Board {
    private String title;
    private String content;
    private String writer;
}

/**
 * 노아규를 걸어주는 순간 빌더는 에러가 뜬다.
 * 빌더쓰려면 올아규도 필요해 그래야 빌더를 쓸 수 있다 그래서 추가를 하는 것.
 * 깡통으로 노아규로 생성하고 나면 깡통으로 쓸수가 없다.
 * private 로 걸어줬으니까 게터세터가 필요함
 * 이게 인터페이스를 맞춰준다.
 *
 * 잭슨은 라이브러리고 직접 만드는 것보단 만들어진 걸 써야 함. 세터 게터를 이 라이브러리에서
 * 리플렉션을 통해서 만들어지게끔 함
 * 게터세터없으면 쓸 수가 없으니까 모든 변수는 프라이빗 걸어두고 게터세터 쓰자고 약속을 함.
 *
 *
 *
 */