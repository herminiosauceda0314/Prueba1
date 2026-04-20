/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

import java.util.Scanner;

/**
 *
 * @author hermi
 */
public class JavaLook {
    
    private static EmailAccount[] cuentas= new EmailAccount[100];
    private static EmailAccount cuentaActiva= null;
    private static Scanner teclado= new Scanner(System.in);
    
    private static EmailAccount buscarCuenta(String email){
        for(EmailAccount cuenta : cuentas){
            if (cuenta != null && cuenta.getEmail().equalsIgnoreCase(email)) {
                return cuenta;
            }
        }
        return null;
    }
    
    private static int siguienteEspacio(){
        for(int contador=0;contador<cuentas.length;contador++){
            if(cuentas[contador]==null)
                return contador;
        }
        return -1;
    }
    
    private static void menuInicial() {
        while (true) {
            System.out.println("\n========== MENU INICIAL ==========");
            System.out.println("1. Login");
            System.out.println("2. Crear cuenta");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            String opcion = teclado.nextLine().trim();
 
            switch (opcion) {
                case "1":
                    login();
                    break;
                case "2":
                    crearCuenta();
                    break;
                case "0":
                    System.out.println("Hasta luego!");
                    return;
                default:
                    System.err.println("Opcion invalida. Intente de nuevo.");
                    break;
            }

            if (cuentaActiva != null) {
                menuPrincipal();
            }
        }
    }
    
    private static void login() {
        System.out.println("Email: ");
        String email = teclado.nextLine().trim();
        System.out.println("Contraseña: ");
        String password = teclado.nextLine().trim();
 
        EmailAccount cuenta = buscarCuenta(email);
        if (cuenta != null && cuenta.getPassword().equals(password)) {
            cuentaActiva = cuenta;
            System.out.println("Sesion iniciada. Bienvenido,"+ cuenta.getNombreCompleto()+".");
        } else {
            System.out.println("Credenciales incorrectas. Intente de nuevo.");
        }
    }
    
    private static void crearCuenta() {
        int espacio = siguienteEspacio();
        if (espacio == -1) {
            System.out.println("No hay espacio disponible para nuevas cuentas.");
            return;
        }
 
        System.out.println("Email: ");
        String email = teclado.nextLine().trim();
 
        if (buscarCuenta(email) != null) {
            System.out.println("Esa direccion de correo ya esta registrada.");
            return;
        }
 
        System.out.println("Nombre: ");
        String nombreCompleto = teclado.nextLine().trim();
        System.out.println("Contraseña: ");
        String password = teclado.nextLine().trim();
 
        cuentas[espacio] = new EmailAccount(email, password, nombreCompleto);
        cuentaActiva = cuentas[espacio];
        System.out.println("Cuenta creada exitosamente. Bienvenido,"+nombreCompleto+".");
    }
    
    private static void menuPrincipal() {
        while (cuentaActiva != null) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1. Ver bandeja de entrada");
            System.out.println("2. Enviar correo");
            System.out.println("3. Leer un correo");
            System.out.println("4. Limpiar bandeja");
            System.out.println("5. Cerrar sesion");
            System.out.print("Opcion: ");
            String opcion = teclado.nextLine().trim();

            switch (opcion) {
                case "1":
                    cuentaActiva.mostrarInbox();
                    break;
                case "2":
                    enviarCorreo();
                    break;
                case "3":
                    leerCorreo();
                    break;
                case "4":
                    cuentaActiva.eliminarEmailsLeidos();
                    break;
                case "5":
                    cerrarSesion();
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }
    }
    
    public static void enviarCorreo(){
        System.out.println("Destinatario: ");
        String destino= teclado.nextLine().trim();
        
        EmailAccount destinatario = buscarCuenta(destino);
        if(destinatario == null){
            System.out.println("El destinatario no existe.");
            return;
        }
        
        System.out.print("Asunto: ");
        String asunto = teclado.nextLine().trim();
        System.out.print("Mensaje: ");
        String contenido = teclado.nextLine().trim();
 
        Email mail = new Email(cuentaActiva.getEmail(), asunto, contenido);
        boolean enviado = destinatario.recibirEmail(mail);
            if (enviado) {
                System.out.println("Correo enviado exitosamente.");
            } else {
                System.out.println("No se pudo enviar, la bandeja del destinatario esta llena.");
        }
    }

    private static void leerCorreo() {
        System.out.print("Posicion del correo: ");
        int posicion = Integer.parseInt(teclado.nextLine().trim());
        cuentaActiva.readEmail(posicion);
    } 
    
    private static void cerrarSesion() {
        System.out.println("Sesion cerrada. Hasta luego,"+cuentaActiva.getNombreCompleto()+".");
        cuentaActiva = null;
    }
    
    public static void main(String[] args){
        menuInicial();
    }
}
