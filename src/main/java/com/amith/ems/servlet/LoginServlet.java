package com.amith.ems.servlet;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{req.getRequestDispatcher("/login.jsp").forward(req,res);}
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException {
  String password=System.getenv("ADMIN_PASSWORD"),username=System.getenv().getOrDefault("ADMIN_USERNAME","admin");
  if(password!=null&&!password.isBlank()&&username.equals(req.getParameter("username"))&&password.equals(req.getParameter("password"))){req.getSession(true).setAttribute("admin",username);res.sendRedirect(req.getContextPath()+"/employees");}
  else{req.setAttribute("error","Invalid credentials or ADMIN_PASSWORD is not configured.");req.getRequestDispatcher("/login.jsp").forward(req,res);}
 }
}
