/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package labu4.pkg01;
import java.util.Scanner;
/**
 *
 * @author megac
 */
public class LabU401 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Laboratorio de Sonidos Secretos...");
        //Se crea objeto para los sonidos
        LogicaSonidos sonidos = new LogicaSonidos();
        
        Scanner sc = new Scanner(System.in);
        
        //Guardar opción
        int opcion;
        
        //do while para que el menú se repita hasta que el usuario le ponga 0 
        do{
            System.out.println("-------MENU DEL LABORATORIO-------");
            System.out.println("1. Visualizar el mensaje ");
            System.out.println("2. Identificacion de ruidos ");
            System.out.println("3. Limpieza de senial ");
            System.out.println("4. Ordenando el mensaje");
            System.out.println("5. Buscando patrones ");
            System.out.println("6. Estadisticas finales del mensaje");
            System.out.println("7. Comparacion con nueva senial");
            System.out.println("0. Salir");
            System.out.println("-----------------------------------");
            System.out.println("Ingrese el numero de la opcion deseada: ");
            
            opcion = sc.nextInt();
            
            System.out.println("");
            
            switch(opcion){
                case 1:
                    sonidos.verMensaje(); 
                    break;
                case 2:
                     sonidos.identificarRuidos();
                     break;
                case 3:
                     sonidos.limpiezaSeñal();
                     break;
                case 4:
                    sonidos.ordenarMensaje();
                    break;
                case 5:
                    sonidos.buscarPatron();
                    break;
                case 6:
                    sonidos.statsFinales();
                    break;
                case 7:
                    sonidos.retoOpcional();
                    break;
                    
                    
                case 0:
                    System.out.println("Cerrando laboratorio...Hasta Pronto");
                    break;
                default:
                    System.out.println("Opcion no valida, intentelo de nuevo");
                    break;     
                   
            }
            System.out.println("");
        }while (opcion !=0);
        
       
        
        
    }

}
