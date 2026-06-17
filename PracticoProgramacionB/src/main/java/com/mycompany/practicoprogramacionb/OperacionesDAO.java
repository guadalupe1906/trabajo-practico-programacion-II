package com.mycompany.practicoprogramacionb;


import java.util.ArrayList;
   
public interface OperacionesDAO<T> {
    boolean insertar(T objeto);
    boolean actualizar(T objeto);
    boolean eliminar(int id);
    ArrayList<T> consultarTodos();
}
    

