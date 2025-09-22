package com.example.web;

import com.example.db.UserDAO;
import com.example.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class RegisterServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    public void init() throws ServletException {
        try {
            dao.createTableIfNotExists();
        } catch (Exception e) {
            throw new ServletException("DB init failed", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Map<String, String[]> p = req.getParameterMap();

        String firstName = param(p, "firstName");
        String lastName = param(p, "lastName");
        String email = param(p, "email");
        String username = param(p, "username");
        String password = param(p, "password");
        String role = param(p, "role");
        String birthDate = param(p, "birthDate");
        String country = param(p, "country");

        Map<String, Object> out = new HashMap<>();
        try {
            if (firstName.isBlank() || lastName.isBlank() || email.isBlank() || username.isBlank()
                    || password.isBlank() || role.isBlank() || birthDate.isBlank() || country.isBlank()) {
                Json.send(resp, 400, Map.of("error", "Preencha todos os campos."));
                return;
            }

            User u = new User();
            u.firstName = firstName.trim();
            u.lastName = lastName.trim();
            u.email = email.trim();
            u.username = username.trim();
            u.passwordHash = BCrypt.hashpw(password, BCrypt.gensalt(12));
            u.role = role.trim();
            u.birthDate = LocalDate.parse(birthDate);
            u.country = country.trim();

            long id = dao.insert(u);
            out.put("ok", true);
            out.put("id", id);
            Json.send(resp, 201, out);
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg != null && msg.toLowerCase().contains("unique")) {
                Json.send(resp, 409, Map.of("error", "E-mail ou usuário já existe."));
            } else {
                Json.send(resp, 500, Map.of("error", "Erro ao cadastrar."));
            }
        }
    }

    private String param(Map<String, String[]> map, String key) {
        if (!map.containsKey(key)) return "";
        String[] vals = map.get(key);
        return vals != null && vals.length > 0 ? vals[0] : "";
    }
}
