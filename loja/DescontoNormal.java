package strategy3.loja;

public class DescontoNormal implements DescontoStrategy {

    @Override
    public double calcularDesconto(double valorBruto) {
        return valorBruto * 0.15;
    }
}
