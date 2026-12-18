package com.amith.ems.filter;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import java.io.IOException;
@WebFilter("/employees")
public class AuthFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException {
  HttpServletRequest request=(HttpServletRequest)req;HttpSession session=request.getSession(false);
  if(session==null||session.getAttribute("admin")==null){((HttpServletResponse)res).sendRedirect(request.getContextPath()+"/login");return;}
  chain.doFilter(req,res);
 }
}
