package com.example.lab8.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Component // 👉 Đánh dấu đây là Bean để Spring quản lý
public class LogInterceptor implements HandlerInterceptor {

    // 👉 Chạy TRƯỚC khi vào Controller
    @Override
    public boolean preHandle(
            HttpServletRequest request,   // request người dùng gửi lên
            HttpServletResponse response,  // response trả về
            Object handler                // handler (controller method)
    ) {

        // 👉 Lấy session nếu có (false = KHÔNG tự tạo mới)
        HttpSession session = request.getSession(false);

        // 👉 Lấy user từ session (nếu đã login)
        Object user = (session != null) ? session.getAttribute("user") : null;

        // 👉 Nếu có user → lấy username
        // 👉 Nếu không → là khách (GUEST)
        String username = (user != null)
                ? user.toString()
                : "GUEST";

        // 👉 In log ra console
        System.out.println(
                "[LOG] User: " + username +
                        " | URL: " + request.getRequestURI() +
                        " | Time: " + LocalDateTime.now()
        );

        // 👉 Trả true = KHÔNG chặn request
        return true;
    }
}
