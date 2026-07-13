package org.example.modelo;

public class Alumno {

    private int numExpediente;
    private String nombre;
    private int edad;
    private String carrera;
    private int cuatrimestres;


    public int getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(int numExpediente) {
        this.numExpediente = numExpediente;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }


    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }


    public int getCuatrimestres() {
        return cuatrimestres;
    }

    public void setCuatrimestres(int cuatrimestres) {
        this.cuatrimestres = cuatrimestres;
    }


    @Override
    public String toString(){

        return "Alumno{" +
                "Número de expediente=" + numExpediente +
                ", Nombre='" + nombre + '\'' +
                ", Edad=" + edad +
                ", Carrera='" + carrera + '\'' +
                ", Cuatrimestres=" + cuatrimestres +
                '}';

    }

}