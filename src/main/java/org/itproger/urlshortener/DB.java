package org.itproger.urlshortener;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DB {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "itproger_url_shortener";
    private static final String LOGIN = "root";
    private static final String PASS = "root";

    private Connection getDbConnection() throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
                + "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, LOGIN, PASS);
    }

    public boolean isShortNameExists(String shortName) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(*) FROM links WHERE short_name = ?";
        try (Connection conn = getDbConnection();
             PreparedStatement prSt = conn.prepareStatement(sql)) {
            prSt.setString(1, shortName);
            ResultSet res = prSt.executeQuery();
            if (res.next()) {
                return res.getInt(1) > 0;
            }
        }
        return false;
    }

    public void addLink(String fullUrl, String shortName) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO links (full_url, short_name) VALUES (?, ?)";
        try (Connection conn = getDbConnection();
             PreparedStatement prSt = conn.prepareStatement(sql)) {
            prSt.setString(1, fullUrl);
            prSt.setString(2, shortName);
            prSt.executeUpdate();
        }
    }

    public List<Link> getAllLinks() throws SQLException, ClassNotFoundException {
        List<Link> links = new ArrayList<>();
        String sql = "SELECT id, full_url, short_name FROM links ORDER BY id DESC";
        try (Connection conn = getDbConnection();
             Statement statement = conn.createStatement();
             ResultSet res = statement.executeQuery(sql)) {
            while (res.next()) {
                links.add(new Link(
                        res.getInt("id"),
                        res.getString("full_url"),
                        res.getString("short_name")
                ));
            }
        }
        return links;
    }
}
