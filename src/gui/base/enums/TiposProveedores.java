package gui.base.enums;

public enum TiposProveedores {

    FABRICANTE("Fabricante"),
    PROVEEDOR("Proveedor"),
    MAYORISTA("Mayorista"),
    MINORISTA("Minorista"),
    IMPORTADOR("Importador"),
    TIENDAONLINE("Tienda online"),
    SERVICIOTECNICO("Servicio técnico"),
    PROVEEDORLOGISTICO("Proveedor logístico");

    private String valor;

    TiposProveedores(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}