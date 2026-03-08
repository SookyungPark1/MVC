<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="prac.vo.BoardVo" %>
<%
    BoardVo board = (BoardVo) request.getAttribute("board");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detail</title>
</head>
<body>
    <h1>게시글 상세</h1>

    <%
        if (board != null) {
    %>
            <p>번호: <%= board.getPostNo() %></p>
            <p>제목: <%= board.getTitle() %></p>
            <p>내용: <%= board.getContent() %></p>
            <p>등록일: <%= board.getRegDate() %></p>
    <%
        } else {
    %>
            <p>게시글이 없습니다.</p>
    <%
        }
    %>

    <a href="<%= request.getContextPath() %>/board?page=list">목록으로 이동</a>
</body>
</html>