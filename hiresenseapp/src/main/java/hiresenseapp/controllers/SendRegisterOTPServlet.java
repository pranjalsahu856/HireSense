package hiresenseapp.controllers;

import java.io.IOException;

import javax.mail.MessagingException;

import hiresenseapp.utils.MailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SendRegisterOTPServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();    //get session object
		String name = request.getParameter("name");     //get info. from frontend
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String role = request.getParameter("role");
		String otp = String.valueOf((int)(Math.random()*900000)+100000);     //generating otp of 6 digits
		session.setAttribute("regOtp", otp);      //set details in session
		session.setAttribute("regName", name);
		session.setAttribute("regEmail", email);
		session.setAttribute("regPassword", password);
		session.setAttribute("regRole", role);
		String appName = (String)super.getServletContext().getAttribute("appname");  //getting appName from AppInitializer
		try{
			MailUtil.sendTextEmail(email,"Your Otp for "+appName +" Registration","Hi "+ name +"\n\nYour Otp to complete the Registration process is "+ otp);
			response.sendRedirect("register.jsp?showOtp=true");
		}catch(MessagingException ex) {
			throw new ServletException("Error in sending Mail"+ ex.getMessage());
		}
		
	}

}
