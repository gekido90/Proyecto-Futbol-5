/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorcanchas;

/**
 *
 * @author Walter
 */
public class Reserva {
    
    private Cliente cliente;
    private Cancha cancha;
    private String fecha;
    private String hora;
    private int tiempoJuego;  // en horas
    private double totalPagar;
    
    public Reserva() {
    }
    
    public Reserva(Cliente cliente, Cancha cancha, String fecha, 
                   String hora, int tiempoJuego, double totalPagar) {
        this.cliente = cliente;
        this.cancha = cancha;
        this.fecha = fecha;
        this.hora = hora;
        this.tiempoJuego = tiempoJuego;
        this.totalPagar = totalPagar;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public Cancha getCancha() {
        return cancha;
    }
    
    public void setCancha(Cancha cancha) {
        this.cancha = cancha;
    }
    
    public String getFecha() {
        return fecha;
    }
    
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public String getHora() {
        return hora;
    }
    
    public void setHora(String hora) {
        this.hora = hora;
    }
    
    public int getTiempoJuego() {
        return tiempoJuego;
    }
    
    public void setTiempoJuego(int tiempoJuego) {
        this.tiempoJuego = tiempoJuego;
    }
    
    public double getTotalPagar() {
        return totalPagar;
    }
    
    public void setTotalPagar(double totalPagar) {
        this.totalPagar = totalPagar;
    }
    
    public void calcularTotal() {
        if (cancha != null && hora != null) {
            double precioPorHora = cancha.getPrecioPorHorario(hora);
            totalPagar = precioPorHora * tiempoJuego;
        } else {
            totalPagar = 0;
        }
    }
    
    public String mostrarInfo() {
        String infoCliente = "Cliente: " + cliente.getNombre() + " (" + cliente.getTelefono() + ")";
        String infoCancha = "Cancha #" + cancha.getNumeroCancha();
        
        return "DATOS DE LA RESERVA \n" +
               infoCliente + "\n" +
               "Cancha: " + infoCancha + "\n" +
               "Fecha: " + fecha + "\n" +
               "Hora: " + hora + "\n" +
               "Tiempo de juego: " + tiempoJuego + " hora(s)\n" +
               "Total a pagar:" + totalPagar;
    }
}