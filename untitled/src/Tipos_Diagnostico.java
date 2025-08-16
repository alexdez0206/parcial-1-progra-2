public class TipoDiagnostico {
    private String codigo;
    private String nombreDiagnostico;
    private String tipoDiagnostico;
    private int fechaDiagnostico;

    // Constructor
    public TipoDiagnostico(String codigo, String nombreDiagnostico, String tipoDiagnostico,
                           int fechaDiagnostico) {
        this.codigo = codigo;
        this.nombreDiagnostico = nombreDiagnostico;
        this.tipoDiagnostico = tipoDiagnostico;
        this.fechaDiagnostico = fechaDiagnostico;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombreDiagnostico() {
        return nombreDiagnostico;
    }

    public String getTipoDiagnostico() {
        return tipoDiagnostico;
    }

    public int  getFechaDiagnostico() {
        return fechaDiagnostico;
    }

    // Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombreDiagnostico(String nombreDiagnostico) {
        this.nombreDiagnostico = nombreDiagnostico;
    }

    public void setTipoDiagnostico(String tipoDiagnostico) {
        this.tipoDiagnostico = tipoDiagnostico;
    }

    public void setFechaDiagnostico(int fechaDiagnostico) {
        this.fechaDiagnostico = fechaDiagnostico;
    }

    // Método toString
    @Override
    public String toString() {
        return "TipoDiagnostico{" +
                "codigo='" + codigo + '\'' +
                ", nombreDiagnostico='" + nombreDiagnostico + '\'' +
                ", tipoDiagnostico='" + tipoDiagnostico + '\'' +
                ", fechaDiagnostico=" + fechaDiagnostico +
                '}';
    }
}