package com.fit.lehoanghien_tuan2;

import jakarta.activation.DataHandler;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.mail.util.ByteArrayDataSource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@WebServlet("/sendMail")
@MultipartConfig
public class SendMailServlet extends HttpServlet {
    private final String USERNAME = "hoanghien.personal@gmail.com";
    private final String PASSWORD = "vfdn iexs dgdq ucoy"; // app password Gmail

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String to = req.getParameter("to");
        String subject = req.getParameter("subject");
        String content = req.getParameter("content");
        Part filePart = req.getPart("file");

        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(USERNAME, PASSWORD);
                }
            });

            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject, "UTF-8");

            // body text
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(content, "UTF-8");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);

            // nếu có file thì thêm file đính kèm
            if (filePart != null && filePart.getSize() > 0) {
                MimeBodyPart attachPart = new MimeBodyPart();
                String fileName = filePart.getSubmittedFileName();
                InputStream fileContent = filePart.getInputStream();

                // tránh null mimeType
                String mimeType = getServletContext().getMimeType(fileName);
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }

                attachPart.setFileName(fileName);
                attachPart.setDataHandler(new DataHandler(new ByteArrayDataSource(fileContent, mimeType)));
                multipart.addBodyPart(attachPart);
            }

            // luôn set multipart cho message
            message.setContent(multipart);

            Transport.send(message);

            resp.setContentType("text/html; charset=UTF-8");
            resp.getWriter().println("<h3>Send mail successfully!</h3>");

        } catch (MessagingException e) {
            throw new ServletException("Send mail error: " + e.getMessage(), e);
        }
    }
}

