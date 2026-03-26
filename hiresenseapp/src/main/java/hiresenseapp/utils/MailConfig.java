package hiresenseapp.utils;

import java.util.Properties;

import javax.mail.Session;

public class MailConfig {
	
	private final static String USERNAME = "psdance856@gmail.com";  //Jiski Application hai (user)
	private final static String PASSWORD = "bvoe bssp ygkx qnfr";   //APP PASSWORD
	public static Session getSession() {
		Properties prop = new Properties();
		prop.put("mail.smtp.host", "smtp.gmail.com");
		prop.put("mail.smtp.port", "465");
		prop.put("mail.smtp.auth", "true");
		prop.put("mail.smtp.socketFactory.port", "465");
		prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
		MyAuthenticator auth = new MyAuthenticator(USERNAME,PASSWORD);
		return Session.getInstance(prop, auth);
	}
}
