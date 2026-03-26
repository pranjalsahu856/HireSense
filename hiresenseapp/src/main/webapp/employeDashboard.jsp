<%@ page import = "hiresenseapp.pojo.JobPojo,java.util.List" language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employer DashBoard | <%=application.getAttribute("appname")%></title>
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
			|| !"employer".equals((String)session.getAttribute("userRole"))) {
		response.sendRedirect("login.jsp");
		return;
	}
	%>
	<main class="container py-5">
		<h2 class="mb-4">
			Welcome,<%=session.getAttribute("userName")%></h2>

		<div class="p-4 mb-4 job-form-card">
			<h5>Post a New Job</h5>
			<form action="./PostJobServlet" method="post">
			<div class="mb-3">
				<input type="text" class="form-control" placeholder="Job Title"
					required>
			</div>
			<div class="mb-3">
				<textarea name="description" class="form-control"
					placeholder="Job Description" required></textarea>
			</div>
			<div class="mb-3">
				<input type="text" name="skills" class="form-control"
					placeholder="Required Skills (comma separated)" required>
			</div>
			<div class="mb-3">
				<input type="text" name="company" class="form-control"
					placeholder="Company Name" reequired>
			</div>
			<div class="mb-3">
				<select name="location" class="form-select">
					<option value="" disabled selected>Select Location</option>
					<option value="banglore">Banglore</option>
					<option value="mumbai">Mumbai</option>
					<option value="pune">Pune</option>
					<option value="delhi">Delhi</option>
					<option value="chennai">Chennai</option>
					<option value="hyderabad">Hyderabad</option>
					<option value="kolkata">Kolkata</option>
				</select>
			</div>
			<div class="mb-3">
				<select name="experience" class="form-select">
					<option value="" disabled selected>Experience Level</option>
					<option value="fresher">Fresher</option>
					<option value="1-3 years">1-3 Years</option>
					<option value="3-5 years">3-5 Years</option>
					<option value="5+ years">5+ Years</option>
				</select>
			</div>
			<div class="mb-3">
				<select name="packageLpa" class="form-select">
					<option value="" disabled selected>Package (LPA)</option>
					<option value="1-3 lpa">1-3 LPA</option>
					<option value="3-5 lpa">3-5 LPA</option>
					<option value="5-7 lpa">5-7 LPA</option>
					<option value="7-10 lpa">7-10 LPA</option>
					<option value="10+ lpa">10+ LPA</option>
				</select>
			</div>
			<div class="mb-3">
				<input type="number" name="vacancies" class="form-control"
					placeholder="Number of Vacancies" required>
			</div>
			<button type="submit" class="btn btn-login">Post Job</button>
			</form>
		</div>

		<!-- Search and Filter job Start -->
		<form action="EmployerDashboardServlet" method="post">
			<div class="row g-2">
				<div class="col-md-4">
					<input type="text" name="search" class="form-control"
						placeholder="Search by title" value="${param.search}" required>  <!--  request.getParameter("search") -->
				</div>
				<div class="col-md-3">
					<select name="status" class="form-select">
						<option value="" disabled selected>Filter by Status</option>
						<option value="active" ${param.satus=='active' ? 'selected':''}>Active</option>
						<option value="inactive"
							${param.satus=='inactive' ? 'selected':''}>Inactive</option>
					</select>
				</div>
				<div class="col-md-3">
					<select name="sort" class="form-select">
						<option value="" disabled selected>Sort by Applicants</option>
						<option value="asc" ${param.sort=='asc' ? 'selected':''}>Least
							to most</option>
						<option value="desc" ${param.sort=='desc' ? 'selected':''}>most
							to least</option>
					</select>
				</div>
				<div class="col-md-2">
					<button type="submit" class="btn btn-login">Search</button>
				</div>
			</div>
		</form>
		<!-- Search and Filter job End -->
		<%
		List<JobPojo> jobList = (List<JobPojo>) request.getAttribute("jobList");   //getting "jobList" from EmployerDashboardServlet
		if (jobList != null && !jobList.isEmpty()) {
		%>
		<!-- Jobs table start -->
		<div class="card bg-glass p-5 m-4 ">
			<h5><%=jobList.get(0).getCompany()%>'s Posted Job
			</h5>
			<table class="table text-white mt-3">
				<thead>
					<tr>
						<th>Job Title</th>
						<th>Applicants</th>
						<th>Status</th>
						<th>Action</th>
					</tr>
				</thead>
				<tbody>
					<%
					for (JobPojo pojo : jobList) {
					%>
					<tr>
						<td><%=pojo.getTitle()%></td>
						<td><%=pojo.getApplicantCount()%></td>
						<td><%=pojo.getStatus().toUpperCase()%></td>
						<td>
							<a href="ViewApplicantsServlet?jobId=<%=pojo.getId()%>"	class="btn btn-sm btn-info">View</a>
							<a href="ToggleJobStatusServlet?jobId=<%=pojo.getId()%>" class="btn btn-sm <%="active".equals(pojo.getStatus()) ? "btn-warning" : "btn-success"%>"><%="active".equals(pojo.getStatus()) ? "Deactivate" : "Activate"%></a>
						</td>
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
		<p class="text-center pt-5">No jobs Posted</p>
		<%
		}
		%>
		<!-- Jobs table end -->
	</main>
	<%
	String success = request.getParameter("success");  //getting "success" from PostJobServlet with the help of EmployeeDashBoardServlet 
	if ("1".equals(success)) {
	%>
	<script>
		Swal.fire({
			title : "Job Posted",
			text : "Your Job has been Posted succesfully! ",
			timer : 2000,
			icon : "success",
			showConfirmButton : false
		});
	</script>
	<%
	}
	String error = request.getParameter("error");   //getting "error" from PostJobServlet with the help of EmployeeDashBoardServlet 
	if ("1".equals(error)) {
	%>
	<script>
		Swal.fire({
			title : "Failed!",
			text : "Something went wrong! Please try again",
			icon : "error",
			ConfirmButtonText : "Okay"
		});
	</script>
	<%
	}
	%>
	<%@ include file="includes/footer.jsp"%>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
		crossorigin="anonymous"></script>
</body>
</html>