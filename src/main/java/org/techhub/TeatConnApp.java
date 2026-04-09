package org.techhub;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class TeatConnApp {

	public static void main(String[] args) {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataSource.setUsername("root");
		dataSource.setPassword("root");
		dataSource.setUrl("jdbc:mysql://localhost:3306/mysql");
		if (dataSource != null) {
			System.out.println("Database is Connected");
		} else {
			System.out.println("Database is not Connected");
		}

	}

}
