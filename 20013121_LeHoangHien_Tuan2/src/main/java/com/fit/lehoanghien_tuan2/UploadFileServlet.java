package com.fit.lehoanghien_tuan2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;

@WebServlet("/uploadmulti")
@MultipartConfig
        (
                fileSizeThreshold = 1024 * 1024,
                maxFileSize = 1024 * 1024 * 10,
                maxRequestSize = 1024 * 1024 * 50
        )
public class UploadFileServlet extends HttpServlet {
        private static final long serialVersionUID = 1L;
        private String path;

        public UploadFileServlet() {}
        private static final String UPLOAD_DIR = "uploads";

        @Override
        protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
                String path = getServletContext().getRealPath("")+ UPLOAD_DIR;
                File uploadDir = new File(path);
                if (!uploadDir.exists()) {
                        uploadDir.mkdir();
                }
                for (Part part : req.getParts()) {
                        String fName = getFileName(part);
                    assert fName != null;
                    if (!fName.isEmpty()) {
                                part.write(path + File.separator + fName);
                        }
                }
                resp.setContentType("text/html;charset=UTF-8");
                resp.getWriter().println("<h3>File uploaded successfully to " + path + "</h3>");

        }

        private String getFileName(Part part) {
                String contentDisp = part.getHeader("content-disposition");
                String[] tokens = contentDisp.split(";");
                for (String token : tokens) {
                        if (token.trim().startsWith("filename")) {
                                return token.substring(token.indexOf("=") + 2, token.length() -1 );
                        }
                }
                return null;
        }
}
