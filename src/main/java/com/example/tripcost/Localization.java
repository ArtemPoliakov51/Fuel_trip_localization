package com.example.tripcost;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Localization {

    public static String getText(String key, String lang) {
        try (Connection conn = Database.connect()) {

            String sql = "SELECT value FROM localization_strings WHERE `key`=? AND language=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, key);
            stmt.setString(2, lang);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("value");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return key;
    }
}