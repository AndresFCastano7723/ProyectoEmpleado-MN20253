
package javaapplication25;


public class Empleado {
    public String nombre;
    public int id;
    public String cargo;
    public int salario;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public Empleado(String nombre, int id, String cargo, int salario) {
        this.nombre = nombre;
        this.id = id;
        this.cargo = cargo;
        this.salario = salario;
    }
   
    

 
    
   
   

  
    
}
