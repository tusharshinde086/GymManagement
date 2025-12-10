package com.gym.controller;

import com.gym.dao.MemberDAO;
import com.gym.model.Member;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateMemberServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String membership = request.getParameter("membership");

        Member m = new Member();
        m.setId(id);
        m.setName(name);
        m.setAge(age);
        m.setMembership(membership);

        MemberDAO.updateMember(m);

        // Redirect properly
        response.sendRedirect(request.getContextPath() + "/list-members");
    }
}
