package Model;

public class Flor extends Planta{

    private String colorP;
    private int cant;
    private String colorPis;
    private String variedad;
    private String estacion;

    public Flor() {
    }

    public Flor(String colorP, int cant, String colorPis, String variedad, String estacion, String nombre, double altoTallo, boolean tieneHojas, String climaIdeal) {
        super(nombre, altoTallo, tieneHojas, climaIdeal);
        this.colorP = colorP;
        this.cant = cant;
        this.colorPis = colorPis;
        this.variedad = variedad;
        this.estacion = estacion;
    }

    public String getColorP() {
        return colorP;
    }

    public void setColorP(String colorP) {
        this.colorP = colorP;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }

    public String getColorPis() {
        return colorPis;
    }

    public void setColorPis(String colorPis) {
        this.colorPis = colorPis;
    }

    public String getVariedad() {
        return variedad;
    }

    public void setVariedad(String variedad) {
        this.variedad = variedad;
    }

    public String getEstacion() {
        return estacion;
    }

    public void setEstacion(String estacion) {
        this.estacion = estacion;
    }
    
    @Override
    public void quesoy() {
        System.out.println("Soy una flor");
    }
    
}
