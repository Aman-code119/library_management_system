import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.io.PrintWriter;
@WebServlet("/loginServlet_admin")
public class loginServlet_admin extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
        jdbc_connection jc = new jdbc_connection();
        info data = new info();
        data.id = req.getParameter("userid");
        data.pass = req.getParameter("userpassword");
        if (data.id != null && data.pass != null)
        {
            boolean valid=jc.conect(data.id,data.pass);
            if(valid)
            {
                res.sendRedirect("adminDashbord.jsp");
            }
            else
            {
                res.setContentType("text/html");
                PrintWriter out = res.getWriter();
                out.println("<script>alert('Wrong ID or Pass'); location='Admin.jsp';</script>");
            }
        }
        else if(data.id!=null|| data.pass!=null)
        {
            // 1. Content type set karo taaki browser ko pata chale hum HTML/JS bhej rahe hain
            res.setContentType("text/html");
            PrintWriter out=res.getWriter();
            // 2. JavaScript ka code print karwao
            out.println("<script type=\"text/javascript\">");
            out.println("alert('Opps! wrong ID or Password');"); // Ye popup dikhayega
            out.println("location='Admin.jsp';"); // OK dabate hi wapas login page par bhej dega
            out.println("</script>");
        }
    }
}
class info
{
    String id;
    String pass;
}
class jdbc_connection
{
    Connection con=null;
    public boolean conect(String id, String pass)
    {
            try
            {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");

                // Query: Check karo ki ye user database mein hai?
                String sql = "SELECT * FROM admins WHERE adminId=? AND adminPassword=?";
                java.sql.PreparedStatement st = con.prepareStatement(sql);
                st.setString(1, id);
                st.setString(2, pass);

                java.sql.ResultSet rs = st.executeQuery();
                return rs.next(); // Agar data mila toh true, warna false
            }
            catch (Exception e)
            {
                e.printStackTrace();
                return false;
            }
    }
}
