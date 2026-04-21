package App.GestionEtudiant;

import jakarta.servlet.ServletException;
 
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.SQLException;

import Database.EtudiantImplementation;

/**
 * Servlet implementation class dashbord
 */
@WebServlet(urlPatterns={"/dashbord","/Home"})
public class dashbord extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public dashbord() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out =response.getWriter();
		out.println("<html>"
				+ "<title>Gestion Etudiant</title>"
				+ "<body>"
				+ "<h1>liste des etudiant</h1>"
				+ "<form action='"+request.getContextPath()+"/Home' method='get'><input type= 'text' name='recherche' placeholder='recherche'/>"
				+ "<input type= 'submit' value='recherche'/></form>"
				+ "<table border=2>"
				+ "<tr>"
				+ "<td>Cin</td>"
				+ "<td>Nom</td>"
				+ "<td>Prenom</td>"
				+ "<td>Moyenne</td>"
				+ "</tr>");
				String req;
		        String rech=request.getParameter("recherche");
		        if(rech!=null && rech.isEmpty())
		        	req="select * from etudient";
		        else
		        	req="select * from etudient where Cin="+rech+" or Nom="+rech+" or Prenom="+rech+"";
				EtudiantImplementation imp=new EtudiantImplementation();
				ResultSet rs=imp.selectEtudiant(req);
				
					try {
						while(rs.next()) {
							int cin=rs.getInt(1);
							String nom=rs.getString(2);
							String prenom=rs.getString(3);
							double moyenne=rs.getDouble(4);
							out.println("<tr>"
									+ "<td>"+cin+"</td>"
									+ "<td>"+nom+"</td>"
									+ "<td>"+prenom+"</td>"
									+ "<td>"+moyenne+"</td>"
									+ "</tr>");
							
							
						}
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				
				
		        out.println(
				 "</table>"
				+ "</body>"
				+ "</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
