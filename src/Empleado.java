//Modele el objeto Empleado que posee las siguientes características, dni, nombre, apellido y salario. El mismo debe contar con la posibilidad de calcular el salario anual. A su vez se requiere otro método que permita aumentar el salario dependiendo del porcentaje que se le pase por parámetro. Considere crear un método que facilite imprimir por pantalla las características del objeto de la siguiente forma: Empleado[dni=?, nombre=?, apellido=?, salario=?]

public class Empleado {

    private final int dni;
    private final String nombre;
    private final String apellido;
    private double salario;

    public Empleado(int dni, String nombre, String apellido, double salario){
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
    }

    public double calcularSalarioAnual(){
        return salario * 12;
    }

    public void aumentarSalario(double porcentaje){
        salario = salario + (salario * porcentaje / 100);
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "dni=" + dni +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", salario=" + salario +
                '}';
    }
}
