package com.microintern.controller;

import com.microintern.model.User;
import com.microintern.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "EmployerSettingsServlet", urlPatterns = {"/employer/settings"})
public class EmployerSettingsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = SessionUtil.getLoggedInUser(request);
        if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }

        String[] flash = SessionUtil.getFlashMessage(request);
        if (flash != null) { request.setAttribute("flashMessage", flash[0]); request.setAttribute("flashType", flash[1]); }

        request.getRequestDispatcher("/WEB-INF/views/employer/settings.jsp").forward(request, response);
    }
}
