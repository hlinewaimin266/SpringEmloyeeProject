package com.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.examlpe.model.Employee;
import com.example.config.DBConnection;

@Repository
public class EmployeeDAO {

	public static void addEmployee(Employee employee) throws SQLException {

		String sql = "insert into employee(name,dob,position,department_id) values(?,?,?,?)";
		int row = 0;
		Connection con;
		try {
			con = DBConnection.myConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDob());
			ps.setString(3, employee.getPosition());
			ps.setInt(4, employee.getDepartmentId());
			ps.executeUpdate();
			System.out.println("Data add sucessful");
			if (row > 0) {
				System.out.println("Inseret data sucessful");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public List<Employee> getAllDepartments() throws SQLException {
		List<Employee> employees = new ArrayList<Employee>();

		String sql = "select e.id, e.name, e.dob, e.position, e.department_id, d.name as department "
				+ "from employee e left join department d on e.department_id = d.id";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartmentId(rs.getInt("department_id"));
			emp.setDepartment(rs.getString("department"));
			employees.add(emp);
		}
		return employees;
	}

	public static Employee getByEmployeeId(int id) throws ClassNotFoundException, SQLException {
		Employee emp = null;
		String sql = "SELECT e.id, e.name, e.dob, e.position, e.department_id, d.name AS department "
				+ "FROM employee e LEFT JOIN department d ON e.department_id = d.id "
				+ "WHERE e.id = ?";
		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartmentId(rs.getInt("department_id"));
			emp.setDepartment(rs.getString("department"));
		}
		return emp;
	}
	public boolean updateEmployee(Employee emp) throws SQLException {
		String sql = "UPDATE employee SET name = ?, dob = ?, position = ?, department_id = ? WHERE id = ?";

		Connection con = DBConnection.myConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, emp.getName());
		ps.setString(2, emp.getDob());
		ps.setString(3, emp.getPosition());
		ps.setInt(4, emp.getDepartmentId());
		ps.setInt(5, emp.getId());

		int row = ps.executeUpdate();
		if (row > 0) {
			System.out.println("Employee updated successfully");
			return true;
		} else {
			System.out.println("Employee ID not found");
			return false;
		}
	}

}