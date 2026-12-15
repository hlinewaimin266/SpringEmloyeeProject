package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.examlpe.model.Department;
import com.example.config.DBConnection;

@Repository
public class DepartmentDAO {
	

	public List<Department> getDepartments() throws SQLException {
		List<Department> departments = new ArrayList<Department>();
		
		String sql = "SELECT * FROM department";
		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		
		while (rs.next()) {
			Department dep = new Department();
			dep.setId(rs.getInt("id"));
			dep.setName(rs.getString("name"));
			dep.setDescription(rs.getString("description"));
		
			departments.add(dep);
		} 
	
	return departments;
}
}