<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Main</title>
</head>
<body>
    <h1>${message}</h1>

    <a href="${pageContext.request.contextPath}/board?page=list">게시글 목록 보기</a>
</body>
</html>