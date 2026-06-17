package com.mycompany.practicoprogramacionb;

public class Empleado {
    private int id;
    private String nombre;
    private String departamento;

    // Constructor vacío obligatorio para POJO
    public Empleado() {
    }

    // Constructor con parámetros
    public Empleado(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String puesto) {
        this.departamento = puesto;
    }

}