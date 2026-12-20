
public class ProductoPersonalizado {

    private String nombre;
    private String tipoTrabajo;
    private int cantidad;
    private double costoMateriales;
    private double manoObra;
    private double otrosGastos;

    public ProductoPersonalizado(String nombre, String tipoTrabajo,
            int cantidad, double costoMateriales,
            double manoObra, double otrosGastos) {

        setNombre(nombre);
        setTipoTrabajo(tipoTrabajo);
        setCantidad(cantidad);
        setCostoMateriales(costoMateriales);
        setManoObra(manoObra);
        setOtrosGastos(otrosGastos);
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre del producto es obligatorio.");
        }
        this.nombre = nombre;
    }

    public void setTipoTrabajo(String tipoTrabajo) {
        if (tipoTrabajo == null || tipoTrabajo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Debe seleccionar un tipo de trabajo.");
        }
        this.tipoTrabajo = tipoTrabajo;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero.");
        }
        this.cantidad = cantidad;
    }

    public void setCostoMateriales(double costoMateriales) {
        if (costoMateriales < 0) {
            throw new IllegalArgumentException(
                "El costo de materiales no puede ser negativo.");
        }
        this.costoMateriales = costoMateriales;
    }

    public void setManoObra(double manoObra) {
        if (manoObra < 0) {
            throw new IllegalArgumentException(
                "La mano de obra no puede ser negativa.");
        }
        this.manoObra = manoObra;
    }

    public void setOtrosGastos(double otrosGastos) {
        if (otrosGastos < 0) {
            throw new IllegalArgumentException(
                "Los otros gastos no pueden ser negativos.");
        }
        this.otrosGastos = otrosGastos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoTrabajo() {
        return tipoTrabajo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getCostoMateriales() {
        return costoMateriales;
    }

    public double getManoObra() {
        return manoObra;
    }

    public double getOtrosGastos() {
        return otrosGastos;
    }
}
