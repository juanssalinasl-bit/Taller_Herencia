package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class Empresa {

    private String nombre;
    private List<Empleado> listaEmpleados;

    public Empresa(String nombre) {
        this.nombre = nombre;
        listaEmpleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }
    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    public String registrarEmpleado(Empleado empleado) {
        String respuesta = "";
        Optional<Empleado> optionalEmpleado = buscarEmpleado(empleado.getDocumento());

        if(optionalEmpleado.isPresent()){
            Empleado empleadoEncontrado = optionalEmpleado.get();
            respuesta = "El empleado ya existe";
        }else{
            listaEmpleados.add(empleado);
        }

        return respuesta;

    }

    private Optional<Empleado> buscarEmpleado(String documento) {
        return listaEmpleados.stream().
                filter(empleado -> empleado.getDocumento().equals(documento)).findAny();
    }
    public Empleado buscarEmpleadoPorDocumento(String documento) {
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getDocumento().equals(documento)) {
                return empleado;
            }
        }
        return null;
    }

    //  Actualizar
    public String actualizarEmpleado(String documento, String nuevoNombre) {
        Empleado e = buscarEmpleadoPorDocumento(documento);
        if (e != null) {
            e.setNombre(nuevoNombre);
            return "Empleado actualizado";
        }
        return "Empleado no encontrado";
    }

    //  Eliminar
    public String eliminarEmpleado(String documento) {
        Empleado e = buscarEmpleadoPorDocumento(documento);
        if (e != null) {
            listaEmpleados.remove(e);
            return "Empleado eliminado";
        }
        return "Empleado no encontrado";
    }

    //  Mayor salario
    public Empleado mayorSalario() {
        if (listaEmpleados.isEmpty()) return null;

        Empleado mayor = listaEmpleados.get(0);

        for (Empleado e : listaEmpleados) {
            if (e.calcularSalarioNeto() > mayor.calcularSalarioNeto()) {
                mayor = e;
            }
        }
        return mayor;
    }

    //  Nómina total
    public float nominaTotal() {
        float total = 0;
        for (Empleado e : listaEmpleados) {
            total += e.calcularSalarioNeto();
        }
        return total;
    }

    //  Resumen de pagos
    public String mostrarResumenPagos() {
        if (listaEmpleados.isEmpty()) return "No hay empleados";

        StringBuilder sb = new StringBuilder("RESUMEN DE PAGOS\n\n");

        for (Empleado e : listaEmpleados) {
            sb.append(e.generarResumenPago()).append("\n\n");
        }

        return sb.toString();
    }

    // Buscar empleado Planta
    public void listarEmpleadosTipoPlanta(){

        for (Empleado empleado : listaEmpleados) {
            if(empleado instanceof EmpleadoPlanta){
                System.out.println(empleado.getNombre());
            }
        }
    }

    //Buscar EMpleado Temporal
    public void listarEmpleadosTipoTemporal(){

        for (Empleado empleado : listaEmpleados) {
            if(empleado instanceof EmpleadoTemporal){
                System.out.println(empleado.getNombre());
            }


        }
    }

}