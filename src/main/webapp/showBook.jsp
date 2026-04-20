<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<table border="1" cellpadding="10">
    <tr style="background-color: #eee;">
        <th>NAME</th>
        <th>Title</th>
        <th>Author</th>
        <th>ISBN</th>
        <th>Quantity</th>
    </tr>
    <c:forEach var="b" items="${ALLBOOKS}">
        <tr>
            <td>${b.name}</td>
            <td>${b.title}</td>
            <td>${b.author}</td>
            <td>${b.isbn}</td>
            <td>${b.quantity}</td>
        </tr>
    </c:forEach>
</table>
<h1>END STUDENT</h1>