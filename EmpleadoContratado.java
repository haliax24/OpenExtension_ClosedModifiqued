public class EmpleadoContratado extends Empleado implements Impuesto{
    public EmpleadoContratado(String nombre, String puesto, double salario){
        super(nombre,puesto,salario);
    }

    @Override
    public double calcularImpuesto() {
        double impuesto= (super.getSalario()*0.15)/100;
        return impuesto;
    }
}
