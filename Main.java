
public class Main {

    public static void main(String []args){
        GestorEmpleados gestor= new GestorEmpleados();

        Empleado fijo= new EmpleadoFijo("Sam","Desarrollador",35000000.0);
        Empleado contratado= new EmpleadoContratado("Sax","otromas",100000.0);

        gestor.agregarEmpleado(fijo);
        gestor.agregarEmpleado(contratado);

        gestor.mostrarEmpleados();
        gestor.calcularImpuesto();
    }

}