<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<form action="issueServlet" method="post">
Enter Student Name:<input type="text" name="sname"><br><br>
Enter Student rollno:<input type="text" name="rolno"><br><br>
Enter Student Email:<input type="text" name="email"><br><br>
Enter Book Name:<input type="text" name="bnam"><br><br>
Enter Book Title:<input type="text" name="btitle"><br><br>
Enter Book Author:<input type="text" name="bauthor"><br><br>
Enter Book Isbn:<input type="text" name="bisbn"><br><br>
Enter Book Quantity:<input type="text" name="bquantity"><br><br>
<input type="submit" value="ISSUE">
</form>
<c:if test="${not empty msg}">
    <div style="color: green; border: 1px solid green; padding: 10px; background-color: #e6fffa;">
        ${msg}
    </div>
</c:if>