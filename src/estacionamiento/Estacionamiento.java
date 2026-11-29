
//Elaborado por JUGA

package estacionamiento;

import java.util.InputMismatchException;

import java.util.Scanner;

public class Estacionamiento {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        
        // constante que define la capacidad máxima del estacionamiento
        final int CAPACIDAD = 5;
        
        //arreglo de objetos para almacenar los vehículos
        Vehiculo[] vehiculos = new Vehiculo[CAPACIDAD];
        
        // contador de vehiculos registrados
        int contador = 0;
        
        //variable para controlar el menu
        int opcion;
        
        // menu principal del sistema
        do{
            System.out.println("\n===== ESTACIONAMIENTO RAPIDO Y FURIOSO\n");
            
            System.out.println("1. Registrar Vehículo");
            System.out.println("2. Mostrar reporte del día");
            System.out.println("3. Salir");
            
            System.out.print("Serleccione una opción: ");
            
            try { 

            opcion = teclado.nextInt();
            } catch (InputMismatchException e){
                System.out.println("\nError: Debe ingresar un número.");
                
                teclado.nextLine();
                
                opcion = 0;
            }
            
            switch (opcion){
                
                //Registrar Vehiculo
                case 1:
                    
                    //validar capacidad maxima
                    if (contador >= CAPACIDAD){
                        
                        System.out.println("\nEl estacionamiento esta lleno.");
                        
                        break;
                    }
                    
                        
                        //variables para capturar los datos
                        String placa;
                        String marca;
                        double horas;
                        int tipo;
                        
                        System.out.println("\n---Registro de vehículo ---");
                        
                        System.out.println("\n1. Moto         $10 por hora");
                        System.out.println("2. Auto Compacto  $20 por hora");
                        System.out.println("3. Auto Grande    $35 por hora");
                        
                        // Solicitar el tipo de vehículo
                        try {

                        System.out.print("\nTipo de vehiculo: ");
                        tipo = teclado.nextInt();
                        teclado.nextLine();

                        } catch (InputMismatchException e) {

                        System.out.println("Error: Debe ingresar un numero entre 1 y 3.");

                        teclado.nextLine();

                        break;

                        }
                        
                        
                        if (tipo < 1 || tipo > 3){
                            
                            System.out.println("Error: Tipo de vehículo invalido.");
                            
                            break;
                        }
                        
                         
                            System.out.print("Ingresa la placa: ");
                            placa = teclado.nextLine();
                            
                            if (placa.trim().isEmpty()){
                                
                                System.out.println("Error: El dato no puede estar vacio.");
                                
                                break;
                            }
                            
                                
                                System.out.print("ingresa la marca: ");
                                marca = teclado.nextLine();
                                
                                if (marca.trim().isEmpty()){
                                     System.out.println("Error: El dato no puede estar vacio. ");
                                     
                                     break;
                                     
                                }
                                
                                // Solicitar las horas de estacionamiento
                                try {

                                System.out.print("Horas estacionado (puede usar decimales): ");
                                horas = teclado.nextDouble();

                                } catch (InputMismatchException e) {

                                System.out.println("Error: Debe ingresar un numero valido para las horas.");

                                teclado.nextLine();

                                break;

                                }

                                // Validar que las horas sean mayores a cero
                                if (horas <= 0) {

                                System.out.println("Error: Las horas deben ser mayores a cero.");

                                break;

                                }
                                     
                                     
                                     
                                     //crear el objeto segun el tipo de vehiculo
                                     if (tipo == 1){
                                         
                                         vehiculos[contador] = new Moto(placa, marca,horas);
                                         
                                     } else if (tipo == 2){
                                         
                                         vehiculos[contador] = new AutoCompacto(placa, marca, horas);
                                         
                                     } else {
                                         
                                         vehiculos[contador] = new AutoGrande(placa, marca, horas);
                                         
                                     }
                                     
                                     //incrementar el contador de vehiculos registrados 
                                     contador++;
                                     
                                     //confirmar registro exitoso
                                     System.out.println("\nVehiculo registrado correctamente. ");
                                     
                                     if (horas <= 0){
                                         
                                         System.out.println("Error: Las horas deben de ser mayores a cero. ");
                                         
                                         break;
                                         
                                     
                                     }
                    //mostra reporte del dia                  
                    case 2:
                    
                        //validar si existen registros
                        if (contador == 0){
                            
                            System.out.println("\nNo existen vehiculos registrados. ");
                            
                            break;
                           
                        }
                        
                        //variables para acumular ganancias
                        double totalGanancias = 0;
                        
                        System.out.println("\n===== REPORTE DEL DIA =====");
                        System.out.printf("\n%-10s %-10s %-15s %-10s %s%n",
                         "Placa",
                         "Marca",
                         "Tipo",
                         "Horas",
                         "Cobro");
                        
                        //recorrer los vehiculos registrados
                        for (int i = 0; i < contador; i++){
                            
                            double cobro = vehiculos[i].calcularCobro();
                            
                            System.out.printf(
                            "%-10s %-10s %-15s %-10.1f $%.1f%n",
                            vehiculos[i].placa,
                            vehiculos[i].marca,
                            vehiculos[i].getTipo(),
                            vehiculos[i].horas, 
                            cobro
                            );
                            totalGanancias += cobro;
                            
                        }
                        //Mostrar resumen final
                        System.out.println("\nTotal de vehículos: " + contador);
                        
                        System.out.println("Ganancias del dia: $" + totalGanancias);
                         
                        break;
                        
                    
                   
                    
                case 3:
                    
                    System.out.println("\nPrograma Finalizado.");
                    
                    break;
                    
                default:
                    
                    System.out.println("\nOpción no valida.");
            } 
        } 
            while (opcion != 3);
    }
}
//calse abstracta que representa un vehiculo
abstract class Vehiculo {
    
    //atributos comunes a todos los vehiculos
    protected String placa;
    protected String marca;
    protected double horas;
    
    //constructor
    
    public Vehiculo(String placa, String marca, double horas){
        
        this.placa = placa;
        this.marca = marca;
        this.horas = horas;
    }
    //metodo abstracto que calcula el cobro
    public abstract double calcularCobro();
    
    //metodo que devolvera el tipo de vehiculo
    public abstract String getTipo();
}
        
    //clase hija moto
    class Moto extends Vehiculo{
        
        public Moto(String placa, String marca, double horas){
            
            super(placa, marca, horas);
            
        }
        
        @Override
        public double calcularCobro(){
            
            return  horas * 10;
            
        }
        
        @Override
        public String getTipo(){
            
            return "Moto";
            
        }
    }
    
    //clase hija AutoCompacto
    class AutoCompacto extends Vehiculo{
        
        public AutoCompacto(String placa, String marca, double horas){
            
            super(placa, marca, horas);
            
        }
        
        @Override
        public double calcularCobro(){
            
            return horas * 20;
            
        }
        
        @Override
        public String getTipo(){
            
            return "Auto Compacto";
            
        }
    }
    
    // Clase hija AutoGrande
    class AutoGrande extends  Vehiculo{
        
        public AutoGrande(String placa, String marca, double horas){
            
            super(placa, marca, horas);
            
        }
        
        @Override
        public double calcularCobro(){
            
            return horas * 35;
            
        }
        
        @Override
        public String getTipo(){
            
            return "Auto Grande";
        }
    }



