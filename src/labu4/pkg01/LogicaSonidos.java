/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labu4.pkg01;
import java.util.Random;
/**
 *
 * @author megac
 */

//Parte 1
//Arreglo que guardara 10 sonidos aleatorios
public class LogicaSonidos {
    private int[] sonidos;
//Constructor
    public LogicaSonidos() {
        
//Arreglo con 10 espacios
        this.sonidos = new int[10];
//Crear objeto random        
         Random ran = new Random();
         
 //Llenar el arreglo
         for(int i = 0; i< this.sonidos.length; i++){
         //Crea numeros del 0 al 100
         this.sonidos[i] = ran.nextInt(101);
        
        
}
    }
 //Act. 1 Visualizar el mensaje 
    //Metodos para ver el mensaje
    public void verMensaje(){
        System.out.println("---Observando Senial Actual---");
        //Bucle For para recorrer el arreglo
        for(int i = 0; i<this.sonidos.length; i++){
            //Acceder a la posicion del contador
            System.out.print(this.sonidos[i] + " ");
        }
        //Salto de linea para la siguiente act
        System.out.println();
    }
    
    
//Act. 2 Identificación de ruidos 
    public void identificarRuidos(){
        System.out.println("---Identificando Ruidos Mayores a 85---");
        //Contador de ruidos>85
        int numdeRuidos = 0;
        //Uso de For para guardar la posición (i)
        for(int  i = 0; i<this.sonidos.length; i++ ){
            //Uso de if para verificar si sonido en la posición del contador es mayor a 85
            if(this.sonidos[i]>85){
                System.out.println("Se ha detectado un ruido en la posicion: " + i + " con valor de: " + this.sonidos[i]);
                //Incremento al contador
                numdeRuidos++;
            }
        }
        
    //Mostrar el resumen fuera del bucle
    if(numdeRuidos == 0){
        System.out.println("No se han encontrado Ruidos :(");
    }
    else{
        System.out.println("Se han encontrado: " + numdeRuidos +  " ruido(s)");
    }
    
   }
    
    
//Act. 3 Modificar valores dentro del arreglo 
    public void limpiezaSeñal(){
        System.out.println("---Iniciando Limpieza de Senial---");
        //Ciclo for para recorrer el arreglo
        for(int i = 0; i<this.sonidos.length; i++ ){
           //if que nos permite identificar los sonidos menores de 20
            if(this.sonidos[i]<20){
                //Mensaje para observar el cambio
                System.out.println("Suavizando posicion " + i + " Valor anterior: " + this.sonidos[i]);
                //Suma de 10 a los sonidos
                 this.sonidos[i] = this.sonidos[i] + 10;

            }
        }
        //Impresión del msj
        System.out.println("Senial Limpiada y Actualizada");
        //Se imprime el arreglo actualizado para ver los resultados
        for (int i = 0; i<this.sonidos.length; i++){
            System.out.print(this.sonidos[i] + " ");
        }
        //Salto de linea para la siguiente act
        System.out.println();      
    }
    
    
  //Act 4 Ordenando el mensaje 
    public void ordenarMensaje(){
        System.out.println("---Ordenando El Mensaje---");
        //n = tamaño del arreglo
        int n = this.sonidos.length;
        //Variable auxiliar para intercambiar valores
        int aux;
        /*
       Bucle externo controla cuántas pasadas hacemos
       (Después de cada pasada, el siguiente número más grande
       queda "fijo" al final, por eso i < n - 1)
        */
        for(int i = 0; i<n-1; i++){
       /*
      Bucle interno: hace las comparaciones y swaps
      Compara cada elemento con el siguiente
      (por eso j < n - i - 1, para no revisar la parte ya ordenada)      
       */     
       for(int j=0; j<n-i-1; j++ ){
       //Se compara el num actual [j] con el siguiente [j+1]
       if(this.sonidos[j] > this.sonidos[j+1]){
         //Si el actual es mayor que el siguiente se intercambia
         //aux tiene el valor de j y j esta vacio
         aux = this.sonidos[j];
         //j tiene el valor de j+1. La posición j es correcta
         this.sonidos[j] = this.sonidos[j+1];
         //j+1 tiene el valor que originalmente estaba en j (se recorrio)
         this.sonidos[j+1] = aux;
            }
          }
       }
        //Impresión del arreglo ya ordenado
        System.out.println("---Senial Ordenada De Menor A Mayor---");
        for(int i = 0; i<n; i++){
            System.out.print(this.sonidos[i] + " ");
        }
        //Salto de linea para la siguiente act.
        System.out.println();
    }
    
    
//Act 5 Encontrar el número más repetido 
    public void buscarPatron(){
        int modo = -1; //num que más se repite
        int maxCont = 0; //Cuantas veces se repite
        //Este bucle elige que número se va a revisar sonidos[i], recorre el arreglo
        for(int i = 0; i<this.sonidos.length; i++){
            int contActual = 0; //Variable para contar repeticiones del ciclo actual
        //Bucle interno para comparar sonidos[i] con sonidos [j]
        for(int j = 0; j<this.sonidos.length; j++){
            
            //Si hay un num igual se incrementa el contador
            if(this.sonidos[i] == this.sonidos[j]){
                contActual++;
            }
        }
        //Se compara con el maximo que se tenía
        if(contActual > maxCont){
            maxCont = contActual; //nuevo conteo maximo
            modo = this.sonidos[i]; //guarda el num de moda
            
            }
        
        }
            
        //Se imprime el resultado
        //si maxCont = 1, significa que todos los num eran únicos
        if(maxCont <= 1){
            System.out.println("Resultado: Sin Patron, Ningun Numero Se Repite");
        }
        else{
            System.out.println("Resultado: El Patron es: " + modo + " Se repite " + maxCont + " veces");
        }
        //Salto de línea
        System.out.println();
    }
    
//Act. 6 Estadísticas finales del mensaje 
    public void statsFinales(){
        System.out.println("---Estadisticas Finales De La Senial (ya ordenada)---");
       
        //Calculo máx y minimo
        //Minimo es el primer elemento 0
        int min = this.sonidos[0];
        //Max es el ultimo elemento
        int max = this.sonidos[this.sonidos.length - 1];
        
        //Calculo del rango
        int rango = max - min;
        
        //Calculo promedio y Conteo de valores entre 30 y 70
        double suma = 0;
        int cont30y70 = 0;
        
        for(int i =0; i<this.sonidos.length; i++){
            //Se suman los valores para sacar el promedio
            suma += this.sonidos[i];
            
            //Se cuentas los que están entre 30 y 70
            if(this.sonidos[i] >= 30 && this.sonidos[i] <= 70){
                cont30y70++;
                
            }
        }
        double promedio = suma / this.sonidos.length;
        System.out.println("Promedio de Intensidad: " + promedio);
       System.out.println("Valor Maximo: " + max);
        System.out.println("Valor Minimo: " + min);
        System.out.println("Rango (max - min): " + rango);
        System.out.println("Cantidad de valores entre 30 y 70: " + cont30y70);
        
        System.out.println();
    }
    
  //Metodo que calcula el rango de la cualquier arreglo que se recuba (para el bonus)
  private int  obtRango(int[] sonidos2){
      int max = sonidos2[0];
      int min = sonidos2[0];
      
      //Recorre el arreglo sonidos2 para encontrar max y min
      for(int i = 1; i<sonidos2.length; i++){
          if(sonidos2[i] > max){
              max = sonidos2[i];
          }
          if(sonidos2[i]<min){
              min = sonidos2[i];
          }
      }
      return max - min;
  }
    
  //Reto opcional
  public void retoOpcional (){
      System.out.println("---Reto Final--- ");
      
      //Creación de la segunda señal
      int[] sonidos2 = new int[10];
      Random ran = new Random();
      for(int i = 0; i< sonidos2.length; i++){
          sonidos2[i] = ran.nextInt(101);
      }
      
      //Mostrar ambas señales para ver la diferencia
      System.out.println("Senial 1 Original: ");
      for(int sonido: this.sonidos){
          System.out.print(sonido + " ");
      }
      System.out.println();
      
      System.out.println("Senial 2 Reto: ");
      for(int sonido: sonidos2){
          System.out.print(sonido + " ");
      }
      
      System.out.println();
       
      //Calculo del rango/dispersión
      int rango1 = obtRango(this.sonidos);
      int rango2 = obtRango(sonidos2);
      
      System.out.println("---Cual tiene mayor dispersion?---");
      System.out.println("Dispersion (Rango) Senial 1: " + rango1);
      System.out.println("Dispersion (Rango) Senial 2: " + rango2);
      
      if(rango1>rango2){
          System.out.println("La senial 1 tiene mayor dispersion");
      }
      else if(rango2>rango1){
          System.out.println("La senial 2 tiene mayor dispersion");
      }
      else{
          System.out.println("Ambas seniales tienen la misma dispersion");
      }
      //Salto de linea 
      System.out.println();
  }
  
  
    
}
