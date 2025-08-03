public class EmpleadoFijo extends Empleado implements Impuesto {
    public EmpleadoFijo(String nombre, String puesto, double salario){
        super(nombre,puesto,salario);
    }
    @Override
    public double calcularImpuesto() {
        double impuesto= (super.getSalario()*0.10)/100;
        return impuesto;
    }
}
