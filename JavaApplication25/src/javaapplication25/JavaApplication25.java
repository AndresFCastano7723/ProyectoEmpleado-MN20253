package javaapplication25;

public class JavaApplication25 {

    public static void main(String[] args) {
        Empleado x = new Empleado("Pedro Perez", 121212, "Operario", 2100000);
        System.out.println("Nombre: " + x.getNombre());
        System.out.println("ID: " + x.getId());
        System.out.println("Cargo: " + x.getCargo());
        System.out.println("Salario: " + x.getSalario());
    }
    
}
