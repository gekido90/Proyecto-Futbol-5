/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorcanchas;

/**
 *
 * @author Walter
 */

public class Cancha {
    
    private int numeroCancha;
    private double precioDia;   
    private double precioNoche; 
    private boolean disponible;
    
    
    public Cancha() {
    }
    
    
    public Cancha(int numeroCancha, double precioDia, double precioNoche, boolean disponible) {
        this.numeroCancha = numeroCancha;
        this.precioDia = precioDia;
        this.precioNoche = precioNoche;
        this.disponible = disponible;
    }
    
    
    public int getNumeroCancha() {
        return numeroCancha;
    }
    
    public void setNumeroCancha(int numeroCancha) {
        this.numeroCancha = numeroCancha;
    }
    
    public double getPrecioDia() {
        return precioDia;
    }
    
    public void setPrecioDia(double precioDia) {
        this.precioDia = precioDia;
    }
    
    public double getPrecioNoche() {
        return precioNoche;
    }
    
    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public double getPrecioPorHorario(String hora) {
        String horaStr = hora.substring(0, 2);
        int horaInt = Integer.parseInt(horaStr);
        
        if (horaInt >= 18) {
            return precioNoche;  
        } else {
            return precioDia;    
        }
    }
    
    public String mostrarInfo() {
        String estado;
        if (disponible) {
            estado = "Disponible";
        } else {
            estado = "Ocupada";
        }
        
        return "Cancha #" + numeroCancha + 
               "\nPrecio dia: " + precioDia + 
               "\nPrecio noche: " + precioNoche +
               "\nEstado: " + estado;
    }
    
    public boolean consultarDisponibilidad() {
        return disponible;
    }
}