package hiresenseapp.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import hiresenseapp.dao.UserDao;
import hiresenseapp.pojo.UserPojo;


public class VerifyRegisterOTPServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String inputOtp = request.getParameter("otp");
		HttpSession session = request.getSession();
		String actualOtp = (String)session.getAttribute("regOtp");   //getting otp from session object
		if(inputOtp.equals(actualOtp)) {
			String name = (String)session.getAttribute("regName");
			String password = (String)session.getAttribute("regPassword");
			String email = (String)session.getAttribute("regEmail");
			String role = (String)session.getAttribute("regRole");
			UserPojo user = new UserPojo(0, name, email, password, role, "active", null);  //other parameters are by default set in DB
			try {
				UserDao.registerUser(user);
				session.removeAttribute("regOtp");  // deleting otp from session
				response.sendRedirect("login.jsp?registered=true");     //go to login jsp if otp is correct
			}catch(Exception ex) {
				throw new ServletException("Error in OTP Verification/Registation:"+ex.getMessage());
			}
		}
		else {
			response.sendRedirect("register.jsp?showOtp=true&error=invalid");   //go to register jsp if otp is wrong
		}
	}

}
