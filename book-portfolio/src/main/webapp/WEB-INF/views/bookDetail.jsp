<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>도서 상세정보</title>
</head>
<body>
    <c:choose>
        <c:when test="${empty book}">
            <h1>없는 도서입니다</h1>
            <c:url var="listUrl" value="/books"></c:url>
            <a href="${listUrl}">목록으로 돌아가기</a>
        </c:when>
        <c:otherwise>
            <h1>도서 상세정보</h1>
            <hr>
            
            <h3><c:out value="${book.title}" /></h3>
            <c:if test="${not empty book.savedFilename}">
                <c:url var="imageUrl" value="/books/image">
                    <c:param name="filename" value="${book.savedFilename}" />
                </c:url>
                <img src="${imageUrl}"
                    alt="${book.title}"
                    width="200">
            </c:if>
            <p></p>
            <p>도서번호: <c:out value="${book.bookId}" /></p>
            <p>저자: <c:out value="${book.author}" /></p>
            <p>출판사: <c:out value="${book.publisher}" /></p>
            <p>설명: <c:out value="${book.description}" /></p>
            <p>등록일: <c:out value="${createAt}" /></p>
            <hr>
            <c:url var="listUrl" value="/books"></c:url>
            <a href="${listUrl}">목록으로 돌아가기</a>
        </c:otherwise>
    </c:choose>
</body>
</html>