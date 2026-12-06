package kr.ac.kopo.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

	public Connection getConnection() {
		
		Connection conn = null;
		try {
			
			// 1단계 : 드라이버 로딩
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			// 2단계 : DB 접속 후 Connection객체 얻기
			// 수업 환경에 맞게 url, user, password 만 바꿔서 사용
			// (FitDiary 전용 계정 : docs/2_DB설계/sql/00_계정생성.sql 로 생성)
			String url 		= "jdbc:oracle:thin:@localhost:1521/FREE";
			String user 	= "fitdiary";
			String password = "fitdiary";
			
			conn = DriverManager.getConnection(url, user, password);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return conn;
	}
	
}
