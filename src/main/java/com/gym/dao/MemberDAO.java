package com.gym.dao;

import com.gym.model.Member;
import com.gym.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    // ADD MEMBER ----------------------------------------------------
    public static int addMember(Member m) {
        int status = 0;
        String sql = "INSERT INTO members(name, age, membership) VALUES (?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setInt(2, m.getAge());
            ps.setString(3, m.getMembership());

            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }


    // GET ALL MEMBERS ----------------------------------------------
    public static List<Member> getAllMembers() {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Member m = new Member();
                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setAge(rs.getInt("age"));
                m.setMembership(rs.getString("membership"));
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // GET MEMBER BY ID ---------------------------------------------
    public static Member getMemberById(int id) {
        Member m = null;
        String sql = "SELECT * FROM members WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                m = new Member();
                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setAge(rs.getInt("age"));
                m.setMembership(rs.getString("membership"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return m;
    }


    // UPDATE MEMBER -------------------------------------------------
    public static int updateMember(Member m) {
        int status = 0;
        String sql = "UPDATE members SET name=?, age=?, membership=? WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setInt(2, m.getAge());
            ps.setString(3, m.getMembership());
            ps.setInt(4, m.getId());

            status = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }


    // DELETE MEMBER --------------------------------------------------
    public static int deleteMember(int id) {
        int status = 0;
        String sql = "DELETE FROM members WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            status = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}
