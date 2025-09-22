package com.example.web;

import com.example.db.UserDAO;
import com.example.model.User;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.util.Map;

public class LoginServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            User u = dao.findByUsername(username);
            if (u == null || !BCrypt.checkpw(password, u.passwordHash)) {
                Json.send(resp, 401, Map.of("error", "Usuário ou senha inválidos."));
                return;
            }
            req.getSession(true).setAttribute("uid", u.id);
            Json.send(resp, 200, Map.of("ok", true));
        } catch (Exception e) {
            Json.send(resp, 500, Map.of("error", "Erro no login."));
        }
    }
}
