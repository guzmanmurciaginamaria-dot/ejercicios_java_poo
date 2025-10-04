package javapoo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.ArrayList;

public class Amarres {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Alquiler> alquileres = new ArrayList<>();
        
        System.out.println("SISTEMA DE ALQUILER DE AMARRES");
        
        System.out.print("Nombre del cliente: ");
        String nombreCliente = entrada.nextLine();
        
        System.out.print("Cuantos amarres desea alquilar? ");
        int numAmarres = entrada.nextInt();
        entrada.nextLine(); 
        
        for(int i = 1; i <= numAmarres; i++) {
            System.out.println("\n AMARRE " + i);
            
            System.out.print("Matricula del barco: ");
            String matricula = entrada.nextLine();
            
            System.out.print("Eslora (metros del barco): ");
            double eslora = entrada.nextDouble();
            
            System.out.print("Año de fabricacion: ");
            int anioFabricacion = entrada.nextInt();
            entrada.nextLine(); 
            
            Barco barco = new Barco(matricula, eslora, anioFabricacion);
            
            System.out.print("Posicion del amarre: ");
            String posicion = entrada.nextLine();
            
            System.out.print("Fecha inicial (dd/mm/aaaa): ");
            String fechaInicial = entrada.nextLine();
            
            System.out.print("Fecha final (dd/mm/aaaa): ");
            String fechaFinal = entrada.nextLine();
            
            System.out.print("Numero de dias de ocupacion: ");
            int dias = entrada.nextInt();
            entrada.nextLine(); 
            
            Alquiler alquiler = new Alquiler(nombreCliente, fechaInicial, 
                                            fechaFinal, posicion, barco, dias);
            alquileres.add(alquiler);
        }
        
        System.out.println("RECIBOS DE ALQUILER");
        for(int i = 0; i < alquileres.size(); i++) {
            System.out.println("RECIBO #" + (i + 1));
            alquileres.get(i).imprimirRecibo();
        }
        
        entrada.close();
    }
}

class Barco {
    private String matricula;
    private double eslora;
    private int anioFabricacion;
    
    public Barco(String matricula, double eslora, int anioFabricacion) {
        this.matricula = matricula;
        this.eslora = eslora;
        this.anioFabricacion = anioFabricacion;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public double getEslora() {
        return eslora;
    }
    
    public int getAnioFabricacion() {
        return anioFabricacion;
    }
}

class Alquiler {
    private String nombreCliente;
    private String fechaInicial;
    private String fechaFinal;
    private String posicionAmarre;
    private Barco barco;
    private int diasOcupacion;
    private static final double COSTO_DIA = 25000; 
    private static final double IMPUESTOS = 0.19; 
    
    public Alquiler(String nombreCliente, String fechaInicial, String fechaFinal,
                   String posicionAmarre, Barco barco, int diasOcupacion) {
        this.nombreCliente = nombreCliente;
        this.fechaInicial = fechaInicial;
        this.fechaFinal = fechaFinal;
        this.posicionAmarre = posicionAmarre;
        this.barco = barco;
        this.diasOcupacion = diasOcupacion;
    }

    public double calcularCostoTotal() {
        double costoBase = diasOcupacion * COSTO_DIA;
        double totalImpuestos = costoBase * IMPUESTOS;
        return costoBase + totalImpuestos;
    }
    
    public void imprimirRecibo() {
        double costoBase = diasOcupacion * COSTO_DIA;
        double totalImpuestos = costoBase * IMPUESTOS;
        double total = calcularCostoTotal();
        
        System.out.println("========================================");
        System.out.println("     RECIBO DE ALQUILER DE AMARRE");
        System.out.println("========================================");
        System.out.println("DATOS DEL CLIENTE:");
        System.out.println("Nombre: " + nombreCliente);
        System.out.println("DATOS DEL BARCO:");
        System.out.println("Matricula: " + barco.getMatricula());
        System.out.println("Eslora: " + barco.getEslora() + " metros");
        System.out.println("Año de fabricacion: " + barco.getAnioFabricacion());
        System.out.println("\nDATOS DEL ALQUILER:");
        System.out.println("Posición del amarre: " + posicionAmarre);
        System.out.println("Fecha inicial: " + fechaInicial);
        System.out.println("Fecha final: " + fechaFinal);
        System.out.println("Dias de ocupacion: " + diasOcupacion);
        System.out.println("----------------------------------------");
        System.out.println("Costo base: $" + costoBase + " COP");
        System.out.println("Impuestos (19%): $" + totalImpuestos + " COP");
        System.out.println("TOTAL A PAGAR: $" + total + " COP");
        System.out.println("========================================");
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public int getDiasOcupacion() {
        return diasOcupacion;
    }
}
