package com.quiz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.quiz.model.DBConnection;

public class ResultDAO {

    public void saveResult(int userId, int score) {

        String sql = "INSERT INTO results (user_id, score) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, score);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
