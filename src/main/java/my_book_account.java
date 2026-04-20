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
import java.util.ArrayList;
import java.util.List;
@WebServlet("/my_book_account")
public class my_book_account extends HttpServlet
{
        public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            List<student_book> student_booklist = new ArrayList<>();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");

                // Query: Check karo ki ye user database mein hai?
                String sql = "SELECT * FROM student_book_account";
                PreparedStatement st = con.prepareStatement(sql);
                ResultSet rs = st.executeQuery();
                while (rs.next()) {
                    String sname = rs.getString("Student_name");
                    String srolno = rs.getString("Student_rollno");
                    String semail = rs.getString("Student_email");
                    String name = rs.getString(4);
                    System.out.println("DEBUG: Database se aaya naam -> " + name);
                    String title = rs.getString("book_title");
                    String author = rs.getString("book_author");
                    String isbn = rs.getString("book_isbn");
                    int quantity = rs.getInt("quantity");
                    student_booklist.add(new student_book(sname,semail,srolno,name, title, author, isbn, quantity));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            req.setAttribute("xdetail",student_booklist);
            req.getRequestDispatcher("show_student_Book_data.jsp").forward(req,res);
        }
}
