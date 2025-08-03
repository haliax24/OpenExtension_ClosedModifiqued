import java.util.ArrayList;
import java.util.List;

public class GestorEmpleados {
    private List<Empleado> empleadoList;
    public GestorEmpleados(){
        empleadoList= new ArrayList<>();
    }
    public void agregarEmpleado(Empleado empleado){
        empleadoList.add(empleado);
    }
    public void mostrarEmpleados(){
        for (Empleado em: empleadoList){
            System.out.println(em);
        }
    }
    public void calcularImpuesto(){
        for (Empleado em: empleadoList){
            if (em instanceof Impuesto){
                Impuesto impuesto= (Impuesto) em;
                System.out.println("Impuesto de: "+em.getNombre()+" : "+((Impuesto) em).calcularImpuesto());
            }
        }
    }
}
