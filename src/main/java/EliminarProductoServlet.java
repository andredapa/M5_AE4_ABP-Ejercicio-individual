import com.web.dao.ProductoDAO;
import com.web.dao.ProductoDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class EliminarProductoServlet
 */
@WebServlet("/EliminarProductoServlet")
public class EliminarProductoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProductoDAO productoDAO = new ProductoDAOImpl();
 
 
    public EliminarProductoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
        productoDAO.eliminar(id);
        response.sendRedirect("listarProductos");
	}

}
