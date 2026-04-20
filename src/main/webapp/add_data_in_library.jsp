<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<h1>welcome admin</h1>
<form action="addDataservlet" method="post">
Book Name:<input type="text" name="bname">
<br><br>
Book Title:<input type="text" name="btitle">
<br><br>
Book Author:<input type="text" name="bauthor">
<br><br>
Book Isbn:<input type="text" name="bisbn">
<br><br>
Book Quantity:<input type="text" name="bquantity">
<br><br><br>
<input type="submit" value="OK">
</form>
<c:if test="${not empty msg}">
    <div style="color: green; border: 1px solid green; padding: 10px; background-color: #e6fffa;">
        ${msg}
    </div>
</c:if>