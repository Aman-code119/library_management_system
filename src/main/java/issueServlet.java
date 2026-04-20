import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
@WebServlet("/issueServlet")
public class issueServlet extends HttpServlet
{
//    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
//        // Yahan aap sirf form wala JSP dikhao
//        req.getRequestDispatcher("issue_book.jsp").forward(req, res);
//    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
        connection cn=new connection();
        store_DATA d=new store_DATA();
        d.sname = req.getParameter("sname");
        d.srolno = req.getParameter("rolno");
        d.semail = req.getParameter("email");
        d.name = req.getParameter("bname");
        d.title = req.getParameter("btitle");
        d.author = req.getParameter("bauthor");
        d.isbn = req.getParameter("bisbn");
        d.qnty = Integer.parseInt(req.getParameter("bquantity"));
        cn.conect(d.sname,d.srolno,d.semail,d.name,d.title,d.author,d.isbn,d.qnty,req,res);
    }
}
class connection
{
    Connection con=null;
    public void conect(String sName,String sRolno,String sEmail,String bName,String bTitle,String bAuthor,String bIsbn,int bQyt,HttpServletRequest req2,HttpServletResponse res2) throws ServletException, IOException {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");
            // Query: Check karo ki ye user database mein hai?
            String sql = "INSERT INTO student_book_account(Student_name,Student_rollno,Student_email,bookn,book_title,book_author,book_isbn,quantity) VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, sName);
            st.setString(2, sRolno);
            st.setString(3, sEmail);
            st.setString(4, bName);
            st.setString(5, bTitle);
            st.setString(6, bAuthor);
            st.setString(7, bIsbn);
            st.setInt(8, bQyt);
            int result = st.executeUpdate(); // Ye asali kaam karega aur 1 ya 0 return karega
            if (result > 0)
            {
                req2.setAttribute("msg", "Book issue Successfully!");
                req2.getRequestDispatcher("issue_book.jsp").forward(req2, res2);
            }
            else
            {
                req2.setAttribute("msg", "Error: Book not issue!.");
                req2.getRequestDispatcher("issue_book.jsp").forward(req2, res2);
            }
            st.close();
            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();;
            req2.setAttribute("msg", "Database Error: " + e.getMessage());
            req2.getRequestDispatcher("issue_book.jsp").forward(req2, res2);
        }
    }
}
class store_DATA
{
    String sname;
    String srolno;
    String semail;
    String name;
    String title;
    String author;
    String isbn;
    int qnty;
}
