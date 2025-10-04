package com.web.dao;

import java.util.List;

public interface ProductoDAO {
	void crear(Producto producto);
    List<Producto> obtenerTodos();
    void eliminar(int id);

}
