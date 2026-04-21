package App.GestionEtudiant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Authentification
 */
@WebServlet(urlPatterns={"/Authentification","/auth"})
public class Authentification extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Authentification() {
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
				+ "<title>welcom</title>"
				+ "<body>"
				+ "<h1>welcom,identifier vous"
				+ "<form action='"+request.getContextPath()+"/auth' method='post'>"
				+ "<input type= 'email' name='email' placeholder='saisir votr email'/>"
				+ "<br>"
				+ "<input type= 'password' name='password' placeholder='saisir votr password'/>"
				+ "<br>"
				+ "<input type= 'submit' value='sign in'/>"
				+ "</form>"
				+ "</body>"
				+ "</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		if(email.equals("test@gmail.com") &&password.equals("111")) {
			response.sendRedirect(request.getContextPath()+"/Home");
			
		}
		else {
			response.getWriter().print("<script>alert('verfier votre donner')</script>");
			doGet(request, response);
		}
	}

}
