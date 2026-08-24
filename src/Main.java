public class Main {
    public static void main(String[] args) {
        Empleado carlos = new Empleado(23456345, "Carlos", "Gutiérrez", 25000);
        Empleado ana = new Empleado(34234123, "Ana", "Sánchez", 27500);

        System.out.println(carlos);
        System.out.println(ana);

        carlos.aumentarSalario(15);

        System.out.println("Salario anual de carlos: " + carlos.calcularSalarioAnual());
        }
    }
