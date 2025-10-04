

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.web.dao.Producto;
import com.web.dao.ProductoDAO;
import com.web.dao.ProductoDAOImpl;


@WebServlet("/ListarProductosServlet")
public class ListarProductosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProductoDAO productoDAO = new ProductoDAOImpl();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListarProductosServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Producto> productos = productoDAO.obtenerTodos();
        request.setAttribute("productos", productos);
        request.getRequestDispatcher("listarProductos.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
