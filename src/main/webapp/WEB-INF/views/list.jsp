<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="prac.vo.BoardVo" %>

<%
    List<BoardVo> boardList = (List<BoardVo>) request.getAttribute("boardList");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List</title>
</head>
<body>
    <h1>게시글 목록</h1>

    <%
        if (boardList != null) {
            for (BoardVo item : boardList) {
    %>
                <div>
                    번호: <%= item.getPostNo() %><br>
                    제목:
                    <a href="<%= request.getContextPath() %>/board?page=detail&postNo=<%= item.getPostNo() %>">
                        <%= item.getTitle() %>
                    </a><br>
                    등록일: <%= item.getRegDate() %>
                    <hr>
                </div>
    <%
            }
        }
    %>

    <a href="<%= request.getContextPath() %>/board?page=main">메인으로 이동</a>
</body>
</html>