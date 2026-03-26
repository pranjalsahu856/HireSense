package hiresenseapp.dbutils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppInitializer implements ServletContextListener{
	
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext ctxt = sce.getServletContext();        
		String dburl= ctxt.getInitParameter("dburl");   //getting data from web.xml
		String username= ctxt.getInitParameter("username");
		String password= ctxt.getInitParameter("password");
		DBConnection.openConnection(dburl, username, password);
		String appName= ctxt.getInitParameter("appname");
		ctxt.setAttribute("appname", appName);	//giving appName to other Servlets
	}
	
	public void contextDestroyed(ServletContextEvent sce) {
		DBConnection.closeConnection();
	}
}

