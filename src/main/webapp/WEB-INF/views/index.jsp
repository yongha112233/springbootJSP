<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<% pageContext.setAttribute("ctp", request.getContextPath()); %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <jsp:include page="/WEB-INF/views/include/bs5.jsp" />
  <title>index.jsp</title>
</head>
<body>
<p><br/></p>
<div class="container">
	<h2>안녕하세요.</h2>
	<h3>${message}</h3>
	<hr class="border-secondary">
	<div><img src="/images/1.jpg" width="400px"/></div>
	<hr class="border-secondary">
	<div>
		<a href="/user/userList" class="btn btn-success">userList</a>
	</div>
	<hr class="border-secondary">
	<div>
		<a href="/upload/upload" class="btn btn-primary">업로드 연습</a>
	</div>
</div>
<p><br/></p>
</body>
</html>