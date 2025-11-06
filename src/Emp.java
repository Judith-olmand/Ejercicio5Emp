public class Emp {
    public  String nombre;
    public double salario;
    public String departamento;

    public Emp(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        setSalario(salario);
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario < 0){
            System.out.println("El salario no puede ser negativo");
            this.salario = 0;
        }else {
            this.salario = salario;
        }
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Salario: " + this.salario);
        System.out.println("Departamento: " + this.departamento);
    }
}
