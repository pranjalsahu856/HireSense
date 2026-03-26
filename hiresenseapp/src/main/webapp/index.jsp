<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Index Page | <%= application.getAttribute("appname") %></title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
	crossorigin="anonymous" />
<link href="css/style.css" rel="stylesheet">
</head>
<body>
	<%@ include file="includes/header.jsp"%>

	<!-- .Frontened content Start -->
	<main>
		<div class="hero">
			<h1>Get Hired Smarter with AI</h1>
			<p>AI-powered resume analysis and smart job matching in one
				platform.</p>
			<a href="#" class="btn btn-cta mt-4">Get started</a>
		</div>

		<!-- Feature Content Start -->
		<div class="container py-5">
			<div class="row text-center">
				<div class="col-md-4 mb-4">
					<div class="feature-card">
						<h4> 🧠 AI Resume Insights</h4>
						<p>Let our AI anaylze your resume and extract deep insights
							like skils, experienxe, and summary</p>
					</div>
				</div>

				<div class="col-md-4 mb-4">
					<div class="feature-card">
						<h4>🧠 Skill Gap Analyzer</h4>
						<p>Identify missing skiils by comparing your resume with job
							requirement - instantly</p>
					</div>
				</div>

				<div class="col-md-4 mb-4">
					<div class="feature-card">
						<h4>🧠 Smart Job Matching</h4>
						<p>Get job suggestions that best match your resumse, skills,
							and goals - powered by Intelligent AI</p>
					</div>
				</div>
			</div>
		</div>
		<!-- Feature Content End -->
	</main>
	<%@ include file="includes/footer.jsp"%>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
		crossorigin="anonymous"></script>
</body>
</html>