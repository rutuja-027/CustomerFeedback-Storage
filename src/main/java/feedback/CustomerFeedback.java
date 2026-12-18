package feedback;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class CustomerFeedback extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        int rating = Integer.parseInt(req.getParameter("rating"));
        String comments = req.getParameter("comments");

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root123");

            ArrayList<String> details = new ArrayList<String>();
            details.add(name);
            details.add(email);
            details.add(comments);

            String query1 = "CREATE TABLE feedback "
                    + "(id INT PRIMARY KEY, name VARCHAR(50), "
                    + "email VARCHAR(50), rating INT, comments VARCHAR(255))";

            ps = con.prepareStatement(query1);
            ps.executeUpdate();
            ps.close();

            String query2 = "INSERT INTO feedback "+ "(id, name, email, rating, comments) "+ "VALUES (?, ?, ?, ?, ?)";

            ps = con.prepareStatement(query2);

            ps.setInt(1, id);
            ps.setString(2, details.get(0));
            ps.setString(3, details.get(1));
            ps.setInt(4, rating);
            ps.setString(5, details.get(2));

            ps.executeUpdate();

            PrintWriter pw = res.getWriter();

            pw.println("<html><body bgcolor='lightblue'>");
            pw.println("<h1>Feedback Submitted Successfully!</h1>");
            pw.println("<h3>Feedback ID: " + id + "</h3>");
            pw.println("<h3>Customer Name: " + name + "</h3>");
            pw.println("<h3>Email: " + email + "</h3>");
            pw.println("<h3>Rating: " + rating + "</h3>");
            pw.println("<h3>Comments: " + comments + "</h3>");
            pw.println("</body></html>");

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();

        } finally {

            try {
                if (ps != null)
                    ps.close();

                if (con != null)
                    con.close();

            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
    }
}
