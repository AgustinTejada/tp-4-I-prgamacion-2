/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopractico4semana1;

/**
 *
 * @author Agustin
 */
public class TrabajoPractico4Semana1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Instanciamos 2 empleados
        Empleado emp1 = new Empleado(0, "Agustin", "dev", 900);
        System.out.println("Total de empleados >> " + Empleado.getTotalEmpleados() );
        Empleado emp2 = new Empleado("Andres", "PM");
        System.out.println("Total de empleados >> " + Empleado.getTotalEmpleados() );
        
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println("");
        
        emp1.actualizarSalario(10);
        emp2.actualizarSalario(100.0);
        
        System.out.println(emp1);
        System.out.println(emp2);
    }
    
}
