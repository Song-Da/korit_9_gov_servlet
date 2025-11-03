package com.korit.servlet_study.ch02;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//@EqualsAndHashCode
@Data // 이게 G,S,S,E 다 포함하고 있음.
@Builder // Builder 패턴 쓸 수 있음.

// 코드에 직접 안 넣어도 이거 쓰면 깔끔하게 사용이 가능함.

public class User {
    private String username;
    private String password;
    private String name;
    private String email;
    private String phone;

}
