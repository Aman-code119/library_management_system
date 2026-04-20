import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/loginServlet_student")
public class loginServlet_student extends HttpServlet
{
    @Override
    public void service(HttpServletRequest req2, HttpServletResponse res2) throws ServletException, IOException {
        jdbc jc=new jdbc();
        data hd=new data();
        hd.rn = req2.getParameter("rollno");
        hd.pass = req2.getParameter("password");
        if (hd.rn != null && hd.pass != null) {
            boolean valid = jc.conect(hd.rn, hd.pass);
            if (valid) {
                res2.sendRedirect("studentDashbord.jsp");
            }
            else {
                res2.setContentType("text/html");
                PrintWriter out = res2.getWriter();
                out.println("<script>alert('Wrong ID or Pass'); location='student.jsp';</script>");
            }
        }
    }
}
class jdbc {
    Connection con = null;
    public boolean conect(String id, String pass) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");

            // Query: Check karo ki ye user database mein hai?
            String sql = "SELECT * FROM student WHERE rollno=? AND password=?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, id);
            st.setString(2, pass);

            java.sql.ResultSet rs = st.executeQuery();
            return rs.next(); // Agar data mila toh true, warna false
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
class data
{
    String rn;
    String pass;
}