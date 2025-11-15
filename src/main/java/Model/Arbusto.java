package Model;

public class Arbusto extends Planta{

    private double anchoA;
    private boolean esDom;
    private String variedad;
    private String colorH;
    private boolean sePuedeONo;

    public Arbusto() {
    }

    public Arbusto(double anchoA, boolean esDom, String variedad, String colorH, boolean sePuedeONo, String nombre, double altoTallo, boolean tieneHojas, String climaIdeal) {
        super(nombre, altoTallo, tieneHojas, climaIdeal);
        this.anchoA = anchoA;
        this.esDom = esDom;
        this.variedad = variedad;
        this.colorH = colorH;
        this.sePuedeONo = sePuedeONo;
    }

    public double getAnchoA() {
        return anchoA;
    }

    public void setAnchoA(double anchoA) {
        this.anchoA = anchoA;
    }

    public boolean isEsDom() {
        return esDom;
    }

    public void setEsDom(boolean esDom) {
        this.esDom = esDom;
    }

    public String getVariedad() {
        return variedad;
    }

    public void setVariedad(String variedad) {
        this.variedad = variedad;
    }

    public String getColorH() {
        return colorH;
    }

    public void setColorH(String colorH) {
        this.colorH = colorH;
    }

    public boolean isSePuedeONo() {
        return sePuedeONo;
    }

    public void setSePuedeONo(boolean sePuedeONo) {
        this.sePuedeONo = sePuedeONo;
    }
    
    @Override
    public void quesoy() {
        System.out.println("Soy un arbusto");
    }
    
}
