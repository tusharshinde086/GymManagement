package com.gym.controller;

import com.gym.dao.MemberDAO;
import com.gym.model.Member;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ListMemberServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Member> list = MemberDAO.getAllMembers();
        request.setAttribute("members", list);

        // Correct forward path (MUST start with /)
        RequestDispatcher rd = request.getRequestDispatcher("/list-members.jsp");
        rd.forward(request, response);
    }
}
