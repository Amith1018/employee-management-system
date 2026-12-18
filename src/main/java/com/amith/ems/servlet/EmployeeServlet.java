package com.amith.ems.servlet;
import com.amith.ems.dao.EmployeeDAO;import com.amith.ems.model.Employee;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;
import java.io.IOException;import java.math.BigDecimal;import java.sql.SQLException;
@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
 private final EmployeeDAO dao=new EmployeeDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
  try {String action=req.getParameter("action");
   if("delete".equals(action)){dao.delete(Integer.parseInt(req.getParameter("id")));res.sendRedirect(req.getContextPath()+"/employees");return;}
   if("edit".equals(action)){req.setAttribute("employee",dao.findById(Integer.parseInt(req.getParameter("id"))));req.getRequestDispatcher("/employee-form.jsp").forward(req,res);return;}
   req.setAttribute("employees",dao.findAll(req.getParameter("search")));req.setAttribute("count",dao.count());req.getRequestDispatcher("/employees.jsp").forward(req,res);
  }catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
  try {Employee e=new Employee();String id=req.getParameter("id");if(id!=null&&!id.isBlank())e.setId(Integer.parseInt(id));
   e.setName(req.getParameter("name").trim());e.setEmail(req.getParameter("email").trim());e.setDepartment(req.getParameter("department").trim());e.setSalary(new BigDecimal(req.getParameter("salary")));
   if(e.getName().isBlank()||e.getEmail().isBlank()||e.getDepartment().isBlank()||e.getSalary().signum()<0)throw new IllegalArgumentException("Enter valid employee details.");
   dao.save(e);res.sendRedirect(req.getContextPath()+"/employees");
  }catch(IllegalArgumentException e){req.setAttribute("error",e.getMessage());req.getRequestDispatcher("/employee-form.jsp").forward(req,res);}catch(SQLException e){throw new ServletException(e);}
 }
}
