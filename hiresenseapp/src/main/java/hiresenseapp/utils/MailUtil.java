package hiresenseapp.utils;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailUtil {
	public static void sendTextEmail(String recepientEmailId, String subject, String body)throws MessagingException{
		Session sess = MailConfig.getSession();
		Message message = new MimeMessage(sess);
	
		InternetAddress [] addr = InternetAddress.parse(recepientEmailId);  // jo Register Karega(jisko Mail jayega)
		message.setRecipients(Message.RecipientType.TO, addr);
		message.setSubject(subject);
		message.setText(body);
		Transport.send(message);
	}
	
	public static void sendApplicationConfirmation(String name, String toEmail, String jobTitle , String company)throws MessagingException{
		String subject = "✔️ Application Submitted -"+jobTitle;
		String body = "\n\nDear "+name +",\n\nYou have succesfully applied for the position of "+jobTitle+"at "+company+"\n";
		body+="We wish you best of Luck\n\n";
		body+="Regards, Team HireSense";
		sendTextEmail(toEmail, subject, body);
	}
	
	public static void sendNewApplicationNotificationToEmployer(String employerName, String toEmail, String applicantName , String jobTitle)throws MessagingException{
		String subject = "✔️ New Application Received";
		String body = "\n\nDear "+employerName +",\n\nA New Candidate ("+applicantName+") has applied for "+jobTitle;
		body+="\n\nYou can review the applicant's details in your DashBoard.\n\n";
		body+="Regards, Team HireSense";
		sendTextEmail(toEmail, subject, body);
	}
}
