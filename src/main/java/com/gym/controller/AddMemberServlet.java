package com.gym.controller;

import com.gym.model.Member;
import com.gym.dao.MemberDAO;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class AddMemberServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String membership = request.getParameter("membership");

        Member m = new Member();
        m.setName(name);
        m.setAge(age);
        m.setMembership(membership);

        MemberDAO.addMember(m);

        // Correct redirect for Maven project
        response.sendRedirect(request.getContextPath() + "/list-members");
    }
}
