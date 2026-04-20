import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/display_books")
public class display_books extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<book_info> booklist = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/books", "root", "anm@#$19");

            // Query: Check karo ki ye user database mein hai?
            String sql = "SELECT * FROM books_record";
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                String name = rs.getString("name");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String isbn = rs.getString("isbn");
                int quantity = rs.getInt("quantity");
                booklist.add(new book_info(name, title, author, isbn, quantity));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Servlet Chal Gaya!2");
        req.setAttribute("ALLBOOKS",booklist);
        req.getRequestDispatcher("showBook.jsp").forward(req,res);
    }
}