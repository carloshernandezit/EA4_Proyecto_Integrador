package modelo;

public class DescuentoPorMonto implements ReglaDescuento {

    private final CalculadorDescuento calculador =
            total -> total > 10 ? total * 0.85 : total;

    @Override
    public double aplicar(double total) {
        return calculador.calcular(total);
    }
}