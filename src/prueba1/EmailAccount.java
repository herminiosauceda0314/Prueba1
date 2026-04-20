/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author hermi
 */
public class EmailAccount {
    private String email;
    private String password;
    private String nombreCompleto;
    private Email[] inbox;

    public EmailAccount(String email, String password, String nombreCompleto, Email[] inbox) {
        this.email = email;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.inbox = new Email[100];
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public boolean recibirEmail(Email mail){
        for(int contador=0;contador<inbox.length;contador++){
            if(inbox[contador]==null){
                inbox[contador]=mail;
                return true;
            }
        }
        return false;
    }
    
    public void mostrarInbox(){
        System.out.println("========================");
        System.out.println("Cuenta: "+email);
        System.out.println("Usuario: "+nombreCompleto);
        System.out.println("========================");
        
        int total=0;
        int noleido=0;
        
        for(int contador=0;contador<inbox.length;contador++){
            if(inbox[contador] != null){
                total++;
                String estado= inbox[contador].isLeido() ? "LEIDO" : "SIN LEER";
                if(!inbox[contador].isLeido())
                    noleido++;
                System.out.printf("%d - %s - %s - %s%n",
                        contador, inbox[contador].getEmisor(), inbox[contador].getAsunto(), estado);
            }
        }
        System.out.println("==========================");
        System.out.println("Sin leer: "+noleido);
        System.out.println("Total: "+total);
        System.out.println("===========================");
    }
    
    public void readEmail(int posicion){
        if(posicion<0||posicion>=inbox.length||inbox[posicion]==null){
            System.out.println("Correo no existe");
            return;
        }
        inbox[posicion].imprimir();
        inbox[posicion].marcarLeido();
    }
    
    public void eliminarEmailsLeidos(){
        int eliminados=0;
        for(int contador=0;contador<inbox.length;contador++){
            if(inbox[contador] != null && inbox[contador].isLeido()){
                inbox[contador] = null;
                eliminados++;
            }
        }
        System.out.println("Correos eliminados: "+eliminados);
    }
}
