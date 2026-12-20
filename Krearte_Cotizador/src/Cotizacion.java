
public class Cotizacion {

    private ProductoPersonalizado producto;
    private double porcentajeGanancia;

    public Cotizacion(ProductoPersonalizado producto,
            double porcentajeGanancia) {

        setProducto(producto);
        setPorcentajeGanancia(porcentajeGanancia);
    }

    public void setProducto(ProductoPersonalizado producto) {
        if (producto == null) {
            throw new IllegalArgumentException(
                "Debe ingresar un producto válido.");
        }
        this.producto = producto;
    }

    public void setPorcentajeGanancia(double porcentajeGanancia) {
        if (porcentajeGanancia < 0) {
            throw new IllegalArgumentException(
                "La ganancia no puede ser negativa.");
        }
        this.porcentajeGanancia = porcentajeGanancia;
    }

    public ProductoPersonalizado getProducto() {
        return producto;
    }

    public double getPorcentajeGanancia() {
        return porcentajeGanancia;
    }

    public double calcularCostoTotal() {
        return producto.getCostoMateriales()
                + producto.getManoObra()
                + producto.getOtrosGastos();
    }

    public double calcularCostoUnitario() {
        return calcularCostoTotal() / producto.getCantidad();
    }

    public double calcularGanancia() {
        return calcularCostoTotal()
                * (porcentajeGanancia / 100);
    }

    public double calcularPrecioVenta() {
        return calcularCostoTotal() + calcularGanancia();
    }

    public double calcularPrecioUnitario() {
        return calcularPrecioVenta() / producto.getCantidad();
    }

    public double calcularPorcentajeRentabilidad() {
        if (calcularPrecioVenta() == 0) {
            return 0;
        }

        return (calcularGanancia() / calcularPrecioVenta()) * 100;
    }
}
