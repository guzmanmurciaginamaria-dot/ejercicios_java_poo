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

public class Matricula {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Mostrar menú de carreras
        System.out.println("SISTEMA DE MATRICULA");
        System.out.println("Seleccione una carrera:");
        System.out.println("1. Ingenieria de Sistemas");
        System.out.println("2. Administracion de Empresas");
        System.out.println("3. Contaduria Publica");
        System.out.print("Opcion: ");
        int opcionCarrera = entrada.nextInt();
        entrada.nextLine();
        
        String carrera = "";
        switch(opcionCarrera) {
            case 1:
                carrera = "Ingenieria de Sistemas";
                break;
            case 2:
                carrera = "Administracion de Empresas";
                break;
            case 3:
                carrera = "Contaduria Publica";
                break;
            default:
                System.out.println("Opcion invalida");
                return;
        }
        
        System.out.println("DATOS DEL ESTUDIANTE");
        System.out.print("Nombres: ");
        String nombres = entrada.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = entrada.nextLine();
        System.out.print("Documento: ");
        String documento = entrada.nextLine();
        System.out.print("Direccion: ");
        String direccion = entrada.nextLine();
        System.out.print("Telefono: ");
        String telefono = entrada.nextLine();
        System.out.print("Semestre (1-10): ");
        int semestre = entrada.nextInt();
        System.out.print("¿El curso es en linea? (true/false): ");
        boolean enLinea = entrada.nextBoolean();
        
        Estudiante estudiante = new Estudiante(nombres, apellidos, documento, 
                                               direccion, telefono, carrera, 
                                               semestre, enLinea);
        
        double totalPagar = 0;
        
        if(enLinea) {
            totalPagar = estudiante.calcularMatricula();
        } else {
            System.out.print("¿Cuantas materias tiene aplazadas? ");
            int numMaterias = entrada.nextInt();
            int totalCreditos = 0;
            for(int i = 1; i <= numMaterias; i++) {
                System.out.print("Creditos de la materia " + i + ": ");
                int creditos = entrada.nextInt();
                totalCreditos += creditos;
            }
            
            totalPagar = estudiante.calcularMatriculaConMaterias(totalCreditos);
        }
        
        estudiante.imprimirRecibo(totalPagar, enLinea);
        
        entrada.close();
    }
}
class Estudiante {
    
    private String nombres;
    private String apellidos;
    private String documento;
    private String direccion;
    private String telefono;
    private String carrera;
    private int semestre;
    private boolean enLinea;
    
    public Estudiante(String nombres, String apellidos, String documento,
                     String direccion, String telefono, String carrera,
                     int semestre, boolean enLinea) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.carrera = carrera;
        this.semestre = semestre;
        this.enLinea = enLinea;
    }
    
    public double calcularMatricula() {
        double matriculaBase = 1500;
        
        if(semestre >= 5) {
            matriculaBase = matriculaBase + (matriculaBase * 0.05);
        }
        
        return matriculaBase;
    }
   
    public double calcularMatriculaConMaterias(int totalCreditos) {
        double costoSemestre = calcularMatricula();
        double costoCredito = 0;
        if(semestre >= 1 && semestre <= 3) {
            costoCredito = 20;
        } else if(semestre >= 4 && semestre <= 6) {
            costoCredito = 25;
        } else {
            costoCredito = 30;
        }
        
        double costoMaterias = totalCreditos * costoCredito;
        
        return costoSemestre + costoMaterias;
    }
    public void imprimirRecibo(double total, boolean esEnLinea) {
        System.out.println("========================================");
        System.out.println("       RECIBO DE INSCRIPCION");
        System.out.println("========================================");
        System.out.println("Estudiante: " + nombres + " " + apellidos);
        System.out.println("Documento: " + documento);
        System.out.println("Direccion: " + direccion);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
        System.out.println("Modalidad: " + (esEnLinea ? "En Linea" : "Presencial"));
        System.out.println("----------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + total + " USD");
        System.out.println("========================================");
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
}
