package com.gym.controller;

import com.gym.dao.MemberDAO;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteMemberServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        MemberDAO.deleteMember(id);

        response.sendRedirect(request.getContextPath() + "/list-members");
    }
}
