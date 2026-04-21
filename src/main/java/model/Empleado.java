package model;

public abstract class Empleado {

    protected String nombre;
    protected String documento;
    protected int edad;
    protected float salarioBase;
    protected CategoriaEmpleado categoria;
    protected float descuentoSalud;
    protected float descuentoPension;

    public Empleado(String nombre, String documento, int edad,
                    float salarioBase,
                    CategoriaEmpleado categoria,
                    float descuentoSalud,
                    float descuentoPension) {

        if (salarioBase <= 0) {
            throw new IllegalArgumentException("El salario base no puede ser negativo");
        }

        if (descuentoSalud < 0 || descuentoSalud > 100) {
            throw new IllegalArgumentException("Descuento salud inválido");
        }

        if (descuentoPension < 0 || descuentoPension > 100) {
            throw new IllegalArgumentException("Descuento pensión inválido");
        }

        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.categoria = categoria;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public float getSalarioBase() {
        return salarioBase;
    }

    public void setSalario(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public CategoriaEmpleado getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEmpleado categoria) {
        this.categoria = categoria;
    }

    public float getDescuentoSalud() {
        return descuentoSalud;
    }

    public void setDescuentoSalud(float descuentoSalud) {
        this.descuentoSalud = descuentoSalud;
    }

    public float getDescuentoPension() {
        return descuentoPension;
    }

    public void setDescuentoPension(float descuentoPencion) {
        this.descuentoPension = descuentoPencion;
    }

    public abstract float calcularSalarioBruto();


    //  Bonificación por categoría
    public float calcularBonificacionCategoria() {
        switch (categoria) {
            case JUNIOR:
                return salarioBase * 0.05f;
            case SEMI_SENIOR:
                return salarioBase * 0.10f;
            case SENIOR:
                return salarioBase * 0.15f;
            default:

        }
        return 0;
    }


        // Descuentos
        public float calcularDescuentos() {
            float salud = calcularSalarioBruto() * (descuentoSalud / 100);
            float pension = calcularSalarioBruto() * (descuentoPension / 100);
            return salud + pension;
        }


        // Salario neto
        public float calcularSalarioNeto() {
            return calcularSalarioBruto() - calcularDescuentos();
        }

    public float mostrarInformacion(){
        return 0;
    }
    public ResumenPago generarResumenPago() {
        return new ResumenPago(
                documento,
                nombre,
                this.getClass().getSimpleName(),
                calcularSalarioBruto(),
                calcularDescuentos(),
                calcularSalarioNeto()
        );
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nDocumento: " + documento +
                "\nEdad: " + edad +
                "\nCategoría: " + categoria +
                "\nSalario Base: " + salarioBase +
                "\nSalario Neto: " + calcularSalarioNeto() +
                "\n---------------------------";
    }
    }


