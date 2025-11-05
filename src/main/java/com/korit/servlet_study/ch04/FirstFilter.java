package com.korit.servlet_study.ch04;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter("/ch04/*") // ch04 로 시작되는 어떠한... * 은 모든 걸 의미할 때 씀.
public class FirstFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("필터(전처리)");
        filterChain.doFilter(servletRequest, servletResponse); // 다음 필터를 실행하라. 체이닝...
        System.out.println("필터(후처리)");
    }
}
