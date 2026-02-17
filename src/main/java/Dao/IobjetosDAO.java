/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import java.util.List;

/**
 *
 * @author le0jx
 */
public interface IobjetosDAO<T> {
    public boolean agregar(T t);
    public boolean actualizar(T t);
    public boolean eliminar (Long id);
    public T consultar(Long id);
    public List<T> consultarTodos();
}
