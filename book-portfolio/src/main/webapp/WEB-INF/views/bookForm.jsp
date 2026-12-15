<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>도서 등록</title>
</head>
<body>
    <h1>도서 등록</h1>
    <hr>
    <c:if test="${not empty errMsg}">
        <p style="color: red;">${errMsg}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/books/new" method="post" enctype="multipart/form-data">
        <p>제목 <input name="title" type="text" value="${title}"></p>
        <p>저자 <input name="author" type="text" value="${author}"></p>
        <p>출판사 <input name="publisher" type="text" value="${publisher}"></p>
        <p>가격 <input name="price" type="text" value="${price}"></p>
        <p>설명 <input name="description" type="textarea" value="${description}"></p>
        <p>(PNG · JPG, 2MB 이하) <input name="image" type="file" accept="image/png, image/jpeg"></p>
        <p><button type="submit">등록</button></p>
    </form>
    <hr>
    <c:url var="listUrl" value="/books"></c:url>
    <a href="${listUrl}">목록으로 돌아가기</a>
</body>
</html>