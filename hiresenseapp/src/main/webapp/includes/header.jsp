<!-- Nav Bar Code Start Here -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container-fluid">
        <a href="./index.jsp" class="navbar-brand fw-bold"><%= application.getAttribute("appname") %></a>

        <button
          type="button"
          class="navbar-toggler"
          data-bs-toggle="collapse"
          data-bs-target="#mynav"
        >
          <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mynav">
          <ul class="navbar-nav ms-auto">
          <%
          String role = (String)session.getAttribute("userRole");
          if(role==null){
          %>
            <li class="nav-item">
              <a href="./login.jsp" class="nav-link">Login</a>
            </li>
            <li class="nav-item">
              <a href="./register.jsp" class="nav-link">Register</a>
            </li>
		 <%
           }else if(role.equals("user")){
		 %>
            <!-- Hiring Person Links Start -->
            <li class="nav-item">
              <a href="./userDashboard.jsp" class="nav-link">DashBoard</a>
            </li>
            <li class="nav-item">
              <a href="./LogOutServlet" class="nav-link">Logout</a>
            </li>
            <!-- Hiring Person Links End -->
		 <%
			}else if(role.equals("employer")){
	     %>
            <!-- Employer Links Start -->
            <li class="nav-item">
              <a href="./employeDashboard.jsp" class="nav-link">DashBoard</a>
            </li>
            <li class="nav-item">
              <a href="./LogOutServlet" class="nav-link">Logout</a>
            </li>
            <!-- Employer Links End -->
		 <%
			}else if(role.equals("admin")){
		 %>
            <!-- Admin Links Start -->
            <li class="nav-item">
              <a href="./adminPanel.jsp" class="nav-link">Admin Panel</a>
            </li>
            <li class="nav-item">
              <a href="./LogOutServlet" class="nav-link">Logout</a>
            </li>
            <!-- Admin Links Start -->
         <%
            }
         %>
          </ul>
        </div>
      </div>
    </nav>
    <!-- Nav Bar Code Ends Here -->
