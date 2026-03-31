public class Nota {
    private String detalle;
    private float valor;

    public Nota(String det, float val) {
        this.detalle = det;
        this.valor = val;
    }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }

    public float getValor() { return valor; }
    public void setValor(float valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "Nota{detalle='" + detalle + "', valor=" + valor + "}";
    }
}