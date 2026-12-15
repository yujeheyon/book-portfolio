<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="utf-8">
    <title>도서 목록</title>
    <style>
        table { border-collapse: collapse; }
        th, td { border: 1px solid #ccd; padding: 4px 8px;}
    </style>
</head>
<body>
    <h1>도서 목록</h1>
    <!-- <form action="<c:url value='/book/bookList.jsp'/>" method="get">
        <input name="q" value="${fn.escapeXml(param.q)}"><button>검색</button>
    </form>
    <c:if test="${not empty param.q}">
        <p>검색어 '<c:out value="${param.q}" />'의 결과 ${fn:length(posts)}건</p>
    </c:if> -->
    <c:url var="formUrl" value="/books/new"></c:url>
    <button onclick="location.href='${formUrl}'">도서 등록</button>
    <hr>
    <c:choose>
        <c:when test="${empty books}">
            <p>게시글이 없습니다.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>도서번호</th>
                    <th>제목</th>
                    <th>저자</th>
                    <th>출판사</th>
                    <th>가격</th>
                </tr>
                <c:forEach var="p" items="${books}">
                    <tr>
                        <td>${p.bookId}</td>
                        <td>
                            <c:url var="detailUrl" value="/books/detail"><c:param name="id" value="${p.bookId}" /></c:url>
                            <a href="${detailUrl}"><c:out value="${p.title}" /></a>
                        </td>
                        <td><c:out value="${p.author}" /></td>
                        <td><c:out value="${p.publisher}" /></td>
                        <td><fmt:formatNumber value="${p.price}" pattern="#,##0"/></td>
                        </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
    <hr>
    <footer>© 2026 book-portfoilo</footer>
</body>
</html>