package gui.base.enums;

public enum GenerosAccesores {

    // Audio
    AUDIO_AURICULARES("Auriculares"),
    AUDIO_ALTAVOCES("Altavoces"),
    AUDIO_BLUETOOTH("Transmisores Bluetooth"),

    // Carga y Energía
    CARGA_POWERBANK("Power banks"),
    CARGA_CARGADORES("Cargadores rápidos"),
    CARGA_CABLES("Cables y adaptadores"),
    CARGA_SOPORTES("Soportes de carga"),

    // Informática y Periféricos
    INFORMATICA_RATONES("Ratones"),
    INFORMATICA_TECLADOS("Teclados"),
    INFORMATICA_ALFOMBRILLAS("Alfombrillas"),
    INFORMATICA_HUBS("Hubs USB"),
    INFORMATICA_DISCOS("Discos duros externos"),
    INFORMATICA_ORGANIZADORES("Organizadores de cables"),

    // Móviles y Tablets
    MOVILES_FUNDAS("Fundas protectoras"),
    MOVILES_SOPORTES("Soportes"),
    MOVILES_PROTECTORES("Protectores de pantalla"),
    MOVILES_ADAPTADORES("Adaptadores"),

    // Gaming
    GAMING_MANDOS("Mandos"),
    GAMING_AURICULARES("Auriculares gaming"),
    GAMING_SOPORTES("Soportes para consolas"),
    GAMING_VR("Accesorios VR"),

    // Fotografía y Video
    FOTO_TRIPODES("Trípodes"),
    FOTO_LUCES("Luces LED"),
    FOTO_DRONES("Drones"),
    FOTO_SOPORTES("Soportes"),

    // Wearables
    WEARABLES_SMARTWATCH("Smartwatches"),
    WEARABLES_PULSERAS("Pulseras de actividad"),
    WEARABLES_LOCALIZADORES("Localizadores"),

    // Hogar y Oficina
    HOGAR_GADGETS("Gadgets de escritorio"),
    HOGAR_LIMPIEZA("Mini aspiradoras"),
    HOGAR_METEO("Estaciones meteorológicas"),

    // Por funcionalidad
    FUNC_PROTECCION("Protección"),
    FUNC_ORGANIZACION("Organización"),
    FUNC_UTILIDAD("Utilidad y comodidad"),
    FUNC_ENTRETENIMIENTO("Entretenimiento");

    private String valor;

    GenerosAccesores(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
