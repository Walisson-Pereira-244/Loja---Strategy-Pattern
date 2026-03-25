package strategy3.loja;

public class DescontoMaior implements DescontoStrategy {

    public double calcularDesconto(double valorBruto) {
        double valor = 0;
        if (valorBruto > 300) {
            valor = 20;
        }
        return valor;
    }
}
