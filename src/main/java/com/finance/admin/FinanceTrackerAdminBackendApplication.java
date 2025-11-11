package com.finance.admin;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.sql.DriverManager;

@SpringBootApplication
public class FinanceTrackerAdminBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceTrackerAdminBackendApplication.class, args);
	}

	@PostConstruct
	public void printDatabaseFileUsed() {
		try {
			// Use DB URL from your application.properties
			String dbUrl = "jdbc:sqlite:D:/2nd YEAR Practicals/DM2/DM2cw/sqlite db/sqlite db/finance_local.db"; // OR read from Spring config
			Connection connection = DriverManager.getConnection(dbUrl);
			System.out.println("Connected to SQLite DB: " + connection.getMetaData().getURL());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
