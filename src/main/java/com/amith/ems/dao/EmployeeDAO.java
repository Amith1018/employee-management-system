package com.amith.ems.dao;
import com.amith.ems.model.Employee;import com.amith.ems.util.DBUtil;import java.sql.*;import java.util.*;
public class EmployeeDAO {
 public List<Employee> findAll(String search)throws SQLException {
  List<Employee> list=new ArrayList<>();String sql="SELECT * FROM employees WHERE name LIKE ? OR email LIKE ? OR department LIKE ? ORDER BY id DESC";
  try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement(sql)){String q="%"+(search==null?"":search)+"%";for(int i=1;i<=3;i++)p.setString(i,q);try(ResultSet r=p.executeQuery()){while(r.next())list.add(map(r));}}return list;
 }
 public Employee findById(int id)throws SQLException {try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM employees WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}}
 public void save(Employee e)throws SQLException {boolean insert=e.getId()==0;String sql=insert?"INSERT INTO employees(name,email,department,salary) VALUES(?,?,?,?)":"UPDATE employees SET name=?,email=?,department=?,salary=? WHERE id=?";try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,e.getName());p.setString(2,e.getEmail());p.setString(3,e.getDepartment());p.setBigDecimal(4,e.getSalary());if(!insert)p.setInt(5,e.getId());p.executeUpdate();}}
 public void delete(int id)throws SQLException {try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM employees WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
 public int count()throws SQLException {try(Connection c=DBUtil.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM employees")){r.next();return r.getInt(1);}}
 private Employee map(ResultSet r)throws SQLException{return new Employee(r.getInt("id"),r.getString("name"),r.getString("email"),r.getString("department"),r.getBigDecimal("salary"));}
}
