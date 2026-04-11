<%@page contentType="text/html" pageEncoding="utf-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Hệ thống có lỗi xảy ra</title>
        <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    </head>
    <body>
        <h1>Rất tiếc!</h1>
        <p>Đã có lỗi xảy ra trong quá trình xử lý yêu cầu của bạn.</p>
        <p>Vui lòng quay lại trang chủ hoặc thử lại sau vài phút.</p>
        <a href="${pageContext.request.contextPath}/home">Quay về trang chủ</a>
    </body>
</html>