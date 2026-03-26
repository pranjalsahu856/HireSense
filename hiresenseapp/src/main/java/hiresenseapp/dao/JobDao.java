package hiresenseapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import hiresenseapp.dbutils.DBConnection;
import hiresenseapp.pojo.JobPojo;

public class JobDao {

	public static boolean postJob(JobPojo job) throws Exception {
		Connection conn = null;
		PreparedStatement ps = null;
		int count = 0;
		try {
			conn = DBConnection.getConnection();
			ps = conn.prepareStatement(
					"Insert into jobs (title,description,company,location,experience,package_lpa,vacancies,employer_id,skills) values(?,?,?,?,?,?,?,?,?)");
			ps.setString(1, job.getTitle());
			ps.setString(2, job.getDescription());
			ps.setString(3, job.getCompany());
			ps.setString(4, job.getLocation());
			ps.setString(5, job.getExperience());
			ps.setString(6, job.getPackageLpa());
			ps.setInt(7, job.getVacancies());
			ps.setInt(8, job.getEmployerId());
			ps.setString(9, job.getSkills());
			count = ps.executeUpdate();
		} finally {
			if (ps != null) {
				ps.close();
			}
			if (count != 0) {
				return false;
			} else {
				return true;
			}
		}
	}

	public static JobPojo getJobById(int jobId) throws Exception {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		JobPojo job = null;
		try {
			conn = DBConnection.getConnection();
			ps = conn.prepareStatement("Select * from jobs where id = ?");
			ps.setInt(1, jobId);
			rs = ps.executeQuery();
			if (rs.next()) {
				job = new JobPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescription(rs.getString("description"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLpa(rs.getString("package_lpa"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreatedAt(rs.getTimestamp("created_at"));
				job.setStatus(rs.getString("status"));
				job.setSkills(rs.getString("skills"));
			}
		} finally {
			if (rs != null) {
				rs.close();
			}
			if (ps != null) {
				ps.close();
			}
			return job;
		}
	}

	public static List<JobPojo> getJobsByEmployer(int employerId, String search, String status, String sort)
			throws Exception {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		// Create a list to hold the resulting JobPojo objects
		List<JobPojo> list = new ArrayList<>();

		try {
			// Get a connection to the database
			conn = DBConnection.getConnection();

			// Base SQL query to fetch job details along with the count of applicants
			// StringBuilder because we will add extra query according to Parameters
			// Conditions
			StringBuilder sql = new StringBuilder(
					"SELECT j.*, (SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
							+ "FROM jobs j WHERE j.employer_id = ?");

			// Prepare list of parameters for the query
			// Different type of Parameters to store so we make it 'Object' type
			List<Object> params = new ArrayList<>();
			params.add(employerId); // First parameter is always employerId

			// Add search condition if the search term is provided
			// 'search.trim()' clear the spaces in query and give only alphabets
			if (search != null && !search.trim().isEmpty()) {
				sql.append(" AND j.title LIKE ?");
				params.add("%" + search + "%");
			}

			// Add job status filter if provided
			// 'search.trim()' clear the spaces in query and give only alphabets
			if (status != null && !status.trim().isEmpty()) {
				sql.append(" AND j.status = ?");
				params.add(status);
			}

			// Handle sorting based on applicant count or created_at
			if ("asc".equalsIgnoreCase(sort)) {
				sql.append(" ORDER BY applicant_count ASC");
			} else if ("desc".equalsIgnoreCase(sort)) {
				sql.append(" ORDER BY applicant_count DESC");
			} else {
				sql.append(" ORDER BY j.created_at DESC");
			}

			// Also can write it like this
			// =================================================
			// if (sort != null) {
			// if (sort.equalsIgnoreCase("asc")) {
			// sql.append(" ORDER BY applicant_count ASC");
			// } else if (sort.equalsIgnoreCase("desc")) {
			// sql.append(" ORDER BY applicant_count DESC");
			// }
			// }
			// =================================================

			// Prepare and bind parameters to the SQL statement
			ps = conn.prepareStatement(sql.toString());
			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i)); // Set the values of "?"
			}

			// Execute the query and process the result set
			rs = ps.executeQuery();
			while (rs.next()) {
				// Populate the JobPojo object with data from result set
				JobPojo job = new JobPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescription(rs.getString("description"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLpa(rs.getString("package_lpa"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreatedAt(rs.getTimestamp("created_at"));
				job.setStatus(rs.getString("status"));
				job.setApplicantCount(rs.getInt("applicant_count"));
				list.add(job); // Add job to the list
			}

		} finally {
			// Clean up resources to avoid memory leaks
			if (rs != null)
				rs.close();
			if (ps != null)
				ps.close();
			// Return the final list of jobs
			return list;
		}
	}

	public static void toggelJobStatus(int jobId) throws Exception {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DBConnection.getConnection();
			ps = conn.prepareStatement(
					"Update jobs set status=CASE WHEN staus='active' THEN 'inactive' ELSE 'active' END Where id = ?");
			ps.setInt(1, jobId);
			ps.executeUpdate();
		} finally {
			if (ps != null) {
				ps.close();
			}
		}
	}

	public static boolean deleteJob(int jobId) throws Exception {
		Connection conn = null;
		PreparedStatement ps1 = null, ps2 = null;
		int rowsEffected = 0;
		try {
			conn = DBConnection.getConnection();
			conn.setAutoCommit(false);
			ps1 = conn.prepareStatement("Delete from applications where job_id = ?");
			ps1.setInt(1, jobId);
			ps1.executeUpdate();

			ps2 = conn.prepareStatement("Delete from jobs where id = ?");
			ps2.setInt(1, jobId);
			rowsEffected = ps2.executeUpdate();
			conn.commit();
		} catch (Exception ex) {
			if (conn != null) {
				conn.close();
				throw ex;
			}
		} finally {
			if (ps1 != null) {
				ps1.close();
			}
			if (ps2 != null) {
				ps2.close();
			}
			return rowsEffected > 0;
		}
	}

	public static List<JobPojo> getAllJobsForUserDashboard(String search, String sort, String location,
			String experience, String packageLpa) throws Exception {

		List<JobPojo> jobs = new ArrayList<>();
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			// Step 1: Establish DB connection
			Connection conn = DBConnection.getConnection();

			// Step 2: Build base SQL query to fetch active jobs and applicant count
			StringBuilder sql = new StringBuilder(
					"SELECT j.*, " + "(SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
							+ "FROM jobs j WHERE j.status = 'active'");

			List<Object> params = new ArrayList<>();

			// Step 3: Add optional filters based on provided parameters

			if (search != null && !search.trim().isEmpty()) {
				sql.append(" AND (j.title LIKE ? OR j.company LIKE ?)"); // Search on Title or Company name
				String keyword = "%" + search.trim() + "%";
				params.add(keyword);
				params.add(keyword);
			}

			if (location != null && !location.trim().isEmpty()) {
				sql.append(" AND j.location LIKE ?");
				params.add("%" + location.trim() + "%");
			}

			if (experience != null && !experience.trim().isEmpty()) {
				sql.append(" AND j.experience = ?");
				params.add(experience.trim());
			}

			if (packageLpa != null && !packageLpa.trim().isEmpty()) {
				sql.append(" AND j.package_lpa = ?");
				params.add(packageLpa.trim());
			}

			// Step 4: Add sorting logic
			if ("asc".equalsIgnoreCase(sort)) {
				sql.append(" ORDER BY j.vacancies ASC");
			} else if ("desc".equalsIgnoreCase(sort)) {
				sql.append(" ORDER BY j.vacancies DESC");
			} else {
				sql.append(" ORDER BY j.created_at DESC"); // Default: latest first
			}

			// Step 5: Prepare and execute SQL statement
			ps = conn.prepareStatement(sql.toString());
			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i));
			}

			rs = ps.executeQuery();

			// Step 6: Parse result set into JobPojo list
			while (rs.next()) {
				JobPojo job = new JobPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescription(rs.getString("description"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreatedAt(rs.getTimestamp("created_at"));
				job.setStatus(rs.getString("status"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLpa(rs.getString("package_lpa"));
				job.setApplicantCount(rs.getInt("applicant_count"));
				jobs.add(job);
			}
		} finally {
			// Step 7: Close resources
			if (rs != null) {
				rs.close();
			}
			if (ps != null) {
				ps.close();
			}
			return jobs;
		}
	}

	public static List<JobPojo> getAllJobsWithEmpolyerAndApplicantCount() throws Exception {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<JobPojo> jobList = new ArrayList<>();
		try {
			conn = DBConnection.getConnection();
			String sql = new String("Select j.*"
					+ "(Select (Count *) from applicants a where a.job_id = j.id)As applicant_count FROM jobs j");
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				JobPojo job = new JobPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescription(rs.getString("description"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreatedAt(rs.getTimestamp("created_at"));
				job.setStatus(rs.getString("status"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLpa(rs.getString("package_lpa"));
				job.setApplicantCount(rs.getInt("applicant_count"));
				jobList.add(job);
			}
		} finally {
			// Step 7: Close resources
			if (rs != null) {
				rs.close();
			}
			if (ps != null) {
				ps.close();
			}
			return jobList;
		}
	}
}
