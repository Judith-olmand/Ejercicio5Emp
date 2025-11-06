public class Ejercicio5Emp {
    public static void main(String[] args) {
        Emp empleado1 = new Emp("Ismael", 1589.33, "Desarrollo");
        empleado1.mostrarInfo();
        System.out.println(empleado1.getNombre() + " " + empleado1.getSalario() + " " +empleado1.getDepartamento());

        Emp empleado2 = new Emp("Juan", -1589.33, "Programación");
        empleado2.mostrarInfo();
        System.out.println(empleado2.getNombre() + " " + empleado2.getSalario() + " " +empleado2.getDepartamento());
    }
}
