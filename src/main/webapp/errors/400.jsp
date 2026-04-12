<%-- 
    Document   : 400
    Created on : Apr 11, 2026, 3:11:58 PM
    Author     : Tiam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>400 - Yêu cầu không hợp lệ</title></head>
<body>
    <div style="text-align: center; margin-top: 100px;">
        <h2>400 - Bad Request</h2>
        <p>Máy chủ không thể xử lý yêu cầu của bạn do cú pháp không hợp lệ hoặc kích thước Header vượt quá quy định.</p>
        <a href="${pageContext.request.contextPath}/home">Quay về trang an toàn</a>
    </div>
</body>
</html>