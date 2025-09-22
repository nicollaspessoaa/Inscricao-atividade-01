package com.example.web;

import com.example.db.UserDAO;
import com.example.model.User;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

public class MeServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Object id = req.getSession(false) == null ? null : req.getSession(false).getAttribute("uid");
        if (id == null) {
            Json.send(resp, 401, Map.of("error", "Não autenticado."));
            return;
        }
        try {
            User u = dao.findById((Long) id);
            if (u == null) {
                Json.send(resp, 404, Map.of("error", "Usuário não encontrado."));
                return;
            }
            Json.send(resp, 200, Map.of(
                    "id", u.id,
                    "firstName", u.firstName,
                    "lastName", u.lastName,
                    "email", u.email,
                    "username", u.username,
                    "role", u.role,
                    "birthDate", u.birthDate.toString(),
                    "country", u.country
            ));
        } catch (Exception e) {
            Json.send(resp, 500, Map.of("error", "Erro ao carregar perfil."));
        }
    }
}
