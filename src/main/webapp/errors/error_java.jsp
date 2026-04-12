<%-- 
    Document   : error_java
    Created on : Apr 11, 2026, 11:32:36 AM
    Author     : Tiam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sự cố hệ thống</title>
</head>
<body style="text-align: center; font-family: sans-serif; padding-top: 50px; background-color: #fdfefe;">
    <h1 style="color: #d35400;">Hệ thống gặp sự cố</h1>
    <p>Chúng tôi xin lỗi vì sự bất tiện này. Một ngoại lệ không mong muốn đã xảy ra.</p>
    <p>Thông tin chi tiết đã được gửi đến đội ngũ kỹ thuật để xử lý.</p>
    
    <hr style="width: 50%; border: 0.5px solid #eee;">
    <a href="${pageContext.request.contextPath}/home" style="color: #2980b9;">Quay lại trang chủ</a>
</body>
</html>