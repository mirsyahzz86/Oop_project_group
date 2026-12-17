package Oop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.sql.Connection;

public class SubGuard_database {
	    String driver;
	    String dbName;
	    String connectionURL;
	    String username;
	    String password;
	    Connection conn;
	    int lastCount = 0;

	    public SubGuard_database() {
	        connectionURL = "jdbc:mysql://127.0.0.1:3306/";
	        dbName = "oop_group";
	        username = "root";
	        password = "";
	    }

	    public Connection getConnection() throws Exception {
	        Connection connection = DriverManager.getConnection(connectionURL + dbName, username, password);
	        return connection;
	    }

	    public Subscription[] getSubscriptions(Statement stmt, int userId) throws java.sql.SQLException {
	        Subscription[] arr = new Subscription[100];
	        int count = 0;

	        String sqlStatement = "SELECT * FROM subscriptions WHERE user_id = " + userId + " AND deleted = FALSE";
	        ResultSet result = stmt.executeQuery(sqlStatement);

	        while (result.next() && count < arr.length) {
	            Subscription s = new Subscription(
	                    result.getInt("id"),
	                    result.getString("name"),
	                    result.getString("category"),
	                    result.getString("cycle"),
	                    result.getDouble("price"),
	                    result.getString("next_date"),
	                    result.getString("status"),
	                    result.getBoolean("deleted")
	            );
	            arr[count] = s;
	            count++;
	        }

	        lastCount = count;
	        return arr;
	    }

	    public void insert(Statement stmt, int id, int userId, String name, String category, String cycle,
	                       double price, String nextDate, String status) throws SQLException {
	        String sqlStatement = "INSERT INTO subscriptions (id, user_id, name, category, cycle, price, next_date, status, deleted) VALUES ("
	                + id + ", " + userId + ", '" + name + "', '" + category + "', '" + cycle + "', "
	                + price + ", '" + nextDate + "', '" + status + "', FALSE)";
	        int rows = stmt.executeUpdate(sqlStatement);
	        System.out.println(rows + " row(s) added to the table.");
	    }

	    public void updateStatus(Statement stmt, int id, String status) throws SQLException {
	        String sqlStatement = "UPDATE subscriptions SET status = '" + status + "' WHERE id = " + id;
	        int rows = stmt.executeUpdate(sqlStatement);
	        System.out.println(rows + " row(s) updated.");
	    }

	    public void softDelete(Statement stmt, int id) throws SQLException {
	        String sqlStatement = "UPDATE subscriptions SET deleted = TRUE WHERE id = " + id;
	        int rows = stmt.executeUpdate(sqlStatement);
	        System.out.println(rows + " row(s) deleted.");
	    }
	}