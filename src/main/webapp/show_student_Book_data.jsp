<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<table border="1" cellpadding="10">
    <tr style="background-color: #eee;">
        <th>Student Name</th>
        <th>Student Rollno</th>
        <th>Student Email</th>
        <th>NAME</th>
        <th>Title</th>
        <th>Author</th>
        <th>ISBN</th>
        <th>Quantity</th>
    </tr>
    <c:forEach var="dt" items="${detail}">
        <tr>
            <td>${dt.sname}</td>
            <td>${dt.srolno}</td>
            <td>${dt.semail}</td>
            <td>${dt.name}</td>
            <td>${dt.title}</td>
            <td>${dt.author}</td>
            <td>${dt.isbn}</td>
            <td>${dt.quantity}</td>
        </tr>
    </c:forEach>
</table>
<h1>END STUDENT</h1>