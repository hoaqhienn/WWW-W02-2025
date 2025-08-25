<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hello World!" %>
</h1>
<br/>
<a href="hello-servlet">Hello Servlet</a>
<form action="${pageContext.request.contextPath}/uploadmulti" method="post" enctype="multipart/form-data">
    File #1: <input type="file" name="file"/><br/><br/>
    File #2: <input type="file" name="file"/><br/><br/>
    File #3: <input type="file" name="file"/><br/><br/>
    File #4: <input type="file" name="file"/><br/><br/>
    File #5: <input type="file" name="file"/><br/><br/>
    <input type="submit" value="Upload">
    <input type="reset" value="Reset">
</form>
<br/><br/><br/>
<form method="post" action="${pageContext.request.contextPath}/sendMail"  enctype="multipart/form-data" >

    <label>
        Nguoi nhan:
        <input type="email" name="to" required/><br/>
    </label>
    <label>
        Tieu de:
        <input type="text" name="subject" required/><br/>
    </label>
    <label>
        Noi dung:
        <input type="text" aria-multiline="true" name="content" required/><br/>
    </label>
    <label>
        File dinh kem:
        <input type="file" value="Chon tep" name="file" required/><br/>
    </label>
    <input type="submit" value="Gui mail">
</form>
</body>
</html>