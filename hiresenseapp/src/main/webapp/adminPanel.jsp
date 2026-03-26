<%@ page
	import="hiresenseapp.pojo.UserPojo,hiresenseapp.pojo.JobPojo,java.util.List"
	language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AdminPanel | <%=application.getAttribute("appname")%></title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
	crossorigin="anonymous" />
<link href="css/style.css" rel="stylesheet">
</head>
<body>
	<%@ include file="includes/header.jsp"%>
	<%
	if (session == null || session.getAttribute("userId") == null
			|| !"admin".equals((String) session.getAttribute("userRole"))) {
		response.sendRedirect("login.jsp");
		return;
	}
	%>
	<main class="container py-5">
		<h2 class="mb-4">Admin Dashboard</h2>

		<!-- filter section start -->
		<div class="p-4 mb-4">
			<h5>Filter Users</h5>
			<form action="AdminPanelServlet" method="get">
				<div class="row g-2">
					<div class="col-md-4">
						<input type="text" name="search" class="form-control"
							value="${param.search}" placeholder="Search by name or email"
							required>
					</div>
					<div class="col-md-3">
						<select name="role" class="form-control">
							<option value="">All Roles</option>
							<option value="employer"
								${param.satus=='employer' ? 'selected':''}>Employer</option>
							<option value="user" ${param.satus=='user' ? 'selected':''}>User</option>
						</select>
					</div>
					<div class="col-md-3">
						<select name="status" class="form-control">
							<option value="active" ${param.satus=='active' ? 'selected':''}>Active</option>
							<option value="blocked" ${param.satus=='blocked' ? 'selected':''}>Blocked</option>
						</select>
					</div>
					<div class="col-md-2">
						<button type="submit" class="btn btn-login">Apply</button>
					</div>
				</div>
			</form>
		</div>
		<!-- filter section end -->
		<%
		List<UserPojo> userList = (List<UserPojo>) request.getAttribute("userList");
		if (userList != null && !userList.isEmpty()) {
		%>
		<!-- User table Start -->
		<div class="card p-4 mb-5">
			<h5>Users</h5>
			<table class="table">
				<thead>
					<tr>
						<th>Name</th>
						<th>Email</th>
						<th>Role</th>
						<th>Status</th>
						<th>Action</th>
					</tr>
				</thead>
				<tbody>
					<%
					for (UserPojo user : userList) {
					%>
					<tr>
						<td><%=user.getName()%></td>
						<td><%=user.getEmail()%></td>
						<td><%=user.getRole()%></td>
						<td><%=user.getStatus()%></td>
						<td><a href="BlockUserServlet?userId=<%=user.getId() %>" class="btn btn-danger">Block</a> 
						<a href="BlockUserServlet?userId=<%=user.getId() %>" class="btn btn-success">Unblock</a></td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
		</div>
		<%
		} else {
		%>
		<p class="text-center text-warning">No User Found</p>
		<%
		}
		%>
		<!-- User table End -->

		<%
		List<JobPojo> jobList = (List<JobPojo>) request.getAttribute("jobList");
		if (jobList != null && !jobList.isEmpty()) {
		%>
		<!-- Manage Job liteneing table start -->
		<div class="card p-5 mb-4">
			<h5>Manage Job Listing</h5>
			<table class="table">
				<thead>
					<tr>
						<th>job Title</th>
						<th>Company</th>
						<th>Applicants</th>
						<th>Action</th>
					</tr>
				</thead>
				<tbody>
					<% for(JobPojo job : jobList){ %>
					<tr>
						<td><%= job.getTitle() %></td>
						<td><%= job.getCompany() %></td>
						<td><%= job.getApplicantCount() %></td>
						<td><a href="RemoveJobServlet?jobId=<%=job.getId() %>" class="btn btn-danger">Remove</a></td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
		</div>
		<%
		} else {
		%>
		<p class="text-center text-warning">No jobs Found</p>
		<%
		}
		%>
		<!-- Manage Job liteneing table end -->
	</main>
	<%@ include file="includes/footer.jsp"%>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
		crossorigin="anonymous"></script>
</body>
</html>