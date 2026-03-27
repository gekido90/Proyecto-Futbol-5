/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestorcanchas;

/**
 *
 * @author Walter
 */

import javax.swing.JOptionPane;

public class GestorCanchas {
    

    static Cliente[] clientes = new Cliente[10];
    static int contadorClientes = 0;
    
    static Cancha[] canchas = new Cancha[3];
    
    static Reserva[] reservas = new Reserva[20];
    static int contadorReservas = 0;
    

    public static void main(String[] args) {
        inicializarCanchas();
        menuPrincipal();
    }
    
 
    public static void inicializarCanchas() {
        canchas[0] = new Cancha(1, 20000, 25000, true);
        canchas[1] = new Cancha(2, 20000, 25000, true);
        canchas[2] = new Cancha(3, 20000, 25000, true);
    }
    

    
    public static void menuPrincipal() {
        int opcion = 0;
        
        do {
            String menu = "BIENVENIDO A RESERVAS FÚTBOL 5\n" +
                         "1. Registrar cliente\n" +
                         "2. Reservar cancha\n" +
                         "3. Ver reservas\n" +
                         "4. Ver canchas disponibles\n" +
                         "5. Salir\n" +
                         "Seleccione una opción:";
            
            String input = JOptionPane.showInputDialog(menu);
            
            if (input == null) {
                int confirmar = JOptionPane.showConfirmDialog(
                    null,
                    "¿Desea salir del programa?",
                    "Confirmar salida",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirmar == JOptionPane.YES_OPTION) {
                    opcion = 5;
                } else {
                    continue;
                }
            } else {
                opcion = Integer.parseInt(input);
            }
            
            switch(opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    reservarCancha();
                    break;
                case 3:
                    verReservas();
                    break;
                case 4:
                    verCanchasDisponibles();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "¡Saliendo de Sistema Buen dia!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }
            
        } while(opcion != 5);
    }
    
    
    public static void registrarCliente() {
        if (contadorClientes < clientes.length) {
            
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
            if (nombre == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado.");
                return;
            }
            
            String telefono = JOptionPane.showInputDialog("Ingrese el teléfono del cliente:");
            if (telefono == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado.");
                return;
            }
            
            Cliente nuevoCliente = new Cliente(nombre, telefono);
            clientes[contadorClientes] = nuevoCliente;
            contadorClientes++;
            
            JOptionPane.showMessageDialog(null, "Cliente registrado correctamente.\n" +
                                          "Total clientes: " + contadorClientes);
            
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más clientes. Límite: " + clientes.length);
        }
    }
    

    
    public static void reservarCancha() {
        
        if (contadorClientes == 0) {
            JOptionPane.showMessageDialog(null, "No hay clientes registrados.\nPrimero registre un cliente (Opción 1)");
            return;
        }
        
        boolean hayDisponibles = false;
        for (int i = 0; i < canchas.length; i++) {
            if (canchas[i].consultarDisponibilidad()) {
                hayDisponibles = true;
                break;
            }
        }
        
        if (!hayDisponibles) {
            JOptionPane.showMessageDialog(null, "No hay canchas disponibles en este momento.");
            return;
        }
        
        String[] opcionesClientes = new String[contadorClientes];
        for (int i = 0; i < contadorClientes; i++) {
            opcionesClientes[i] = (i + 1) + ". " + clientes[i].getNombre() + " - " + clientes[i].getTelefono();
        }
        
        int seleccionCliente = JOptionPane.showOptionDialog(
            null,
            "Seleccione el cliente que realiza la reserva:",
            "Seleccionar cliente",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcionesClientes,
            opcionesClientes[0]
        );
        
        if (seleccionCliente == -1) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        
        Cliente clienteSeleccionado = clientes[seleccionCliente];
        
        int disponiblesCount = 0;
        for (int i = 0; i < canchas.length; i++) {
            if (canchas[i].consultarDisponibilidad()) {
                disponiblesCount++;
            }
        }
        
        String[] opcionesCanchas = new String[disponiblesCount];
        int[] indicesCanchas = new int[disponiblesCount];
        int pos = 0;
        
        for (int i = 0; i < canchas.length; i++) {
            if (canchas[i].consultarDisponibilidad()) {
                opcionesCanchas[pos] = "Cancha #" + canchas[i].getNumeroCancha() + 
                                       "\n  Día:" + canchas[i].getPrecioDia() + 
                                       " | Noche:" + canchas[i].getPrecioNoche();
                indicesCanchas[pos] = i;
                pos++;
            }
        }
        
        int seleccionCancha = JOptionPane.showOptionDialog(
            null,
            "Seleccione la cancha que desea reservar:",
            "Seleccionar cancha",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcionesCanchas,
            opcionesCanchas[0]
        );
        
        if (seleccionCancha == -1) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        
        Cancha canchaSeleccionada = canchas[indicesCanchas[seleccionCancha]];
        
        String fecha = JOptionPane.showInputDialog("Ingrese la fecha (ej: 25/03/2025):");
        if (fecha == null) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        
        String hora = JOptionPane.showInputDialog("Ingrese la hora (ej: 20:00):");
        if (hora == null) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        
        String inputTiempo = JOptionPane.showInputDialog("Ingrese el tiempo de juego en horas (1, 2, 3...):");
        if (inputTiempo == null) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        int tiempoJuego = Integer.parseInt(inputTiempo);
        
        double precioPorHora = canchaSeleccionada.getPrecioPorHorario(hora);
        double total = precioPorHora * tiempoJuego;
        
        String horario;
        int horaInt = Integer.parseInt(hora.substring(0, 2));
        if (horaInt >= 18) {
            horario = "Noche (con recargo)";
        } else {
            horario = "Día (precio normal)";
        }
        
        String confirmacion = "CONFIRMAR RESERVA\n" +
                             "Cliente: " + clienteSeleccionado.getNombre() + "\n" +
                             "Cancha: #" + canchaSeleccionada.getNumeroCancha() + "\n" +
                             "Fecha: " + fecha + "\n" +
                             "Hora: " + hora + " (" + horario + ")\n" +
                             "Tiempo: " + tiempoJuego + " hora(s)\n" +
                             "Precio por hora: " + precioPorHora + "\n" +
                             "Total a pagar: " + total + "\n\n" +
                             "¿Desea confirmar la reserva?";
        
        int confirmar = JOptionPane.showConfirmDialog(
            null,
            confirmacion,
            "Confirmar reserva",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmar != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Reserva cancelada.");
            return;
        }
        
        if (contadorReservas < reservas.length) {
            Reserva nuevaReserva = new Reserva(clienteSeleccionado, canchaSeleccionada, 
                                               fecha, hora, tiempoJuego, total);
            reservas[contadorReservas] = nuevaReserva;
            contadorReservas++;
            
            canchaSeleccionada.setDisponible(false);
            
            JOptionPane.showMessageDialog(null, "¡Reserva realizada con éxito!\n" +
                                          "Total a pagar:" + total);
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más reservas. Límite alcanzado.");
        }
    }
    

    public static void verReservas() {
        if (contadorReservas == 0) {
            JOptionPane.showMessageDialog(null, "No hay reservas registradas.");
            return;
        }
        
        String mensaje = " LISTA DE RESERVAS \n\n";
        
        for (int i = 0; i < contadorReservas; i++) {
            Reserva r = reservas[i];
            mensaje += "Reserva #" + (i + 1) + "\n";
            mensaje += "Cliente: " + r.getCliente().getNombre() + "\n";
            mensaje += "Cancha: #" + r.getCancha().getNumeroCancha() + "\n";
            mensaje += "Fecha: " + r.getFecha() + "\n";
            mensaje += "Hora: " + r.getHora() + "\n";
            mensaje += "Tiempo: " + r.getTiempoJuego() + " hora(s)\n";
            mensaje += "Total: " + r.getTotalPagar() + "\n";
            mensaje += "----------------------------\n";
        }
        
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    public static void verCanchasDisponibles() {
        if (canchas.length == 0) {
            JOptionPane.showMessageDialog(null, "No hay canchas registradas.");
            return;
        }
        
        String mensaje = " CANCHAS DISPONIBLES \n\n";
        boolean hayDisponibles = false;
        
        for (int i = 0; i < canchas.length; i++) {
            Cancha c = canchas[i];
            mensaje += c.mostrarInfo() + "\n";
            
            if (c.consultarDisponibilidad()) {
                hayDisponibles = true;
            }
        }
        
        if (!hayDisponibles) {
            mensaje += "\nNo hay canchas disponibles en este momento.";
        }
        
        JOptionPane.showMessageDialog(null, mensaje);
    }
}