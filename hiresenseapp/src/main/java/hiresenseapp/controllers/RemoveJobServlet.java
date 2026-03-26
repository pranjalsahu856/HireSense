package hiresenseapp.controllers;

import java.io.IOException;

import hiresenseapp.dao.JobDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class RemoveJobServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null
				|| !"admin".equals((String) session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
		}
		int jobId = Integer.parseInt(request.getParameter("jobId"));
		try {
			JobDao.deleteJob(jobId);
			response.sendRedirect("AdminPanelServlet");			
		}catch(Exception ex) {
			ex.printStackTrace();
			response.sendRedirect("AdminPanelServlet?error=1");
		}
	}

}
