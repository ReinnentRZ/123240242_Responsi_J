/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Lab Informatika
 */
public class Connector {
	
	public static Connection connection;
	private static final String DB_NAME = "cattrycare";
	
	private static final String URL = "jdbc:mysql:localhost:3306/cattycare?useSSL=false&serverTimezone=UTC";
	
	private static final String USER = "root";
	private static final String PASS = "";
	
	public Connector() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver"); 
			
			connection = DriverManager.getConnection(
				URL,
				USER,
				PASS
			);
			
			System.out.println("Koneksi berhasil");
		} catch (Exception e) {
			
			System.out.println("Koneksi GAGAl");
			
			System.out.println(e.getMessage());
		}
	}
	
}
