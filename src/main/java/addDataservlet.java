import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
@WebServlet("/addDataservlet")
public class addDataservlet extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
        jdbcConnection cj=new jdbcConnection();
        holdData hd=new holdData();

        hd.Bname=req.getParameter("bname");
        hd.Btitle=req.getParameter("btitle");
        hd.Bauthor=req.getParameter("bauthor");
        hd.Bisbn=req.getParameter("bisbn");
        hd.Bquantity=Integer.parseInt(req.getParameter("bquantity"));
        cj.conect(hd.Bname,hd.Btitle,hd.Bauthor,hd.Bisbn,hd.Bquantity,req,res);
    }
}
class jdbcConnection
{
    Connection con=null;
    public void conect(String name,String title,String author,String isbn,int quantity,HttpServletRequest req2,HttpServletResponse res2) throws ServletException, IOException {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");

            // Query: Check karo ki ye user database mein hai?
            String sql = "INSERT INTO books_record(name,title,author, isbn,quantity) VALUES (?, ?, ?,?,?)";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, name);
            st.setString(2, title);
            st.setString(3, author);
            st.setString(4, isbn);
            st.setInt(5, quantity);
            int result = st.executeUpdate(); // Ye asali kaam karega aur 1 ya 0 return karega
            if (result > 0)
            {
                req2.setAttribute("msg", "Book added Successfully!");
                req2.getRequestDispatcher("add_data_in_library.jsp").forward(req2, res2);
            }
            else
            {
                req2.setAttribute("msg", "Error: Data add nahi ho paya.");
                req2.getRequestDispatcher("add_data_in_library.jsp").forward(req2, res2);
            }
            st.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();;
            req2.setAttribute("msg", "Database Error: " + e.getMessage());
            req2.getRequestDispatcher("adminDashbord.jsp").forward(req2, res2);
        }
        }
    }
class holdData
{
    String Bname;
    String Bid;
    String Btitle;
    String Bauthor;
    String Bisbn;
    int Bquantity;
}