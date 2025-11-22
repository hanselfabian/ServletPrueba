package com.jmic;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class controller extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        if (usuario.equals("admin") && password.equals("123")) {
            request.setAttribute("mensaje", "Bienvenido " + usuario + "!");
        } else {
            request.setAttribute("mensaje", "Usuario o contraseña incorrectos.");
        }

        request.getRequestDispatcher("respuesta.jsp").forward(request, response);
    }
}

