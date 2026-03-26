package hiresenseapp.controllers;

import java.io.IOException;

import hiresenseapp.dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BlockUserServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int userId = Integer.parseInt(request.getParameter("userId"));
		try{
			UserDao.updateStatus(userId,"inactive");
			response.sendRedirect("AdminPanelServlet");	
		}catch(Exception ex){
			ex.printStackTrace();
			response.sendRedirect("AdminPanelServlet?error=1");
		}
	}

}

