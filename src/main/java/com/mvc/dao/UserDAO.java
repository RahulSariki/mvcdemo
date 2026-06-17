package com.mvc.dao;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.mvc.exceptions.RegistrationException;
import com.mvc.model.User;

public class UserDAO {
	public boolean registerUser(User user) throws RegistrationException {
		boolean flag =false;
		String query="insert into User_Master values(?,?,?)";
		try(Connection connection = createConnection();
				PreparedStatement pstmt=connection.prepareStatement(query);){
			pstmt.setString(1, user.getEmailId());
			pstmt.setString(2, user.getUserName());
			pstmt.setString(3, user.getPassword());
			int rows=pstmt.executeUpdate();
			if(rows>0) {
				flag=true;
			}
		}
		catch(SQLException e) {
			throw new RegistrationException("Error ...."+e.getMessage());
		}
		return flag;
	}
	
	public boolean isEmailExist(User user) throws RegistrationException {
		boolean flag =false;
		String query="select * from User_Master where email_id=?";
		try(Connection connection = createConnection();
				PreparedStatement pstmt=connection.prepareStatement(query);){
			pstmt.setString(1, user.getEmailId());
			try(ResultSet result=pstmt.executeQuery();){
				if(result.next()) {
					flag=true;
				}
			}
		}
			catch(SQLException e) {
				throw new RegistrationException("Error ...."+e.getMessage());
			}
			return flag;
	}
	
	public Connection createConnection() throws SQLException {
		final String USER="system";
		final String PASSWORD="India12345";
		final String URL="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
		Driver driver=new oracle.jdbc.OracleDriver();
		DriverManager.registerDriver(driver);
		Connection connection=DriverManager.getConnection(URL, USER, PASSWORD);
		return connection;
	}

}
