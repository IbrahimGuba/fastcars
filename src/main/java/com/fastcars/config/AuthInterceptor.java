package com.fastcars.config;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.fastcars.model.User;
import com.fastcars.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Runs before every page request. It finds the logged-in user and blocks protected pages.
@Component
public class AuthInterceptor implements HandlerInterceptor {

    // Pages that need a login. Anything under /admin also needs the ADMIN role
    private static final List<String> LOGIN_REQUIRED = List.of("/trips", "/profile", "/change-password", "/booking", "/admin");

    private final UserService userService;

    public AuthInterceptor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // getSession(false): do not create a session for visitors who are not logged in
        HttpSession session = request.getSession(false);
        Long userId = (session == null) ? null : (Long) session.getAttribute("userId");
        User user = (userId == null) ? null : userService.findById(userId);

        // Templates read this as ${currentUser}; it is null for guests
        request.setAttribute("currentUser", user);

        String path = request.getRequestURI();
        boolean protectedPage = LOGIN_REQUIRED.stream().anyMatch(path::startsWith);

        if (protectedPage && user == null) {
            // Remember where the visitor was going, so login can send them back
            if (request.getMethod().equals("GET")) {
                request.getSession().setAttribute("returnTo", path);
            }
            response.sendRedirect("/login");
            return false;   // stop: the page itself is not shown
        }

        if (path.startsWith("/admin") && !user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }
}