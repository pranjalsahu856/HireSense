package hiresenseapp.controllers;

import java.io.IOException;
import java.util.List;

import hiresenseapp.dao.JobDao;
import hiresenseapp.dao.UserDao;
import hiresenseapp.pojo.JobPojo;
import hiresenseapp.pojo.UserPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminPanelServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userId") == null
				|| !"admin".equals((String) session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
		}
		String search =request.getParameter("search");
		String role =request.getParameter("role");
		String status =request.getParameter("status");
		try {
			List<UserPojo> userList = UserDao.getFilteredUsers(search, role, status);
			List<JobPojo> jobList = JobDao.getAllJobsWithEmpolyerAndApplicantCount();
			
			request.setAttribute("userList", userList);
			request.setAttribute("jobList", jobList);
			
			RequestDispatcher rd = request.getRequestDispatcher("adminPanel.jsp");
			rd.forward(request, response);

		}catch(Exception ex) {
			ex.printStackTrace();
			response.sendRedirect("error.jsp");
		}
		
		
	}

}
