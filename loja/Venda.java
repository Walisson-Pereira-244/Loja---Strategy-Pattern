package strategy3.loja;

import java.util.ArrayList;
import java.util.List;

public class Venda {

	private List<ItemVenda> itens = new ArrayList<>();
	
	public void add(ItemVenda item) {
		itens.add(item);
	}
	
	public double getValorTotalBruto() {
		double res = 0;
		for (ItemVenda item:itens)
			res += item.getPrecoUnit()*item.getQtdade();
		return res;
	}
	
	public double getValorTotalAPagar(DescontoStrategy desconto) {

        double valorTotalBruto = getValorTotalBruto();
        double valorDesconto = desconto.calcularDesconto(valorTotalBruto);
        return valorTotalBruto - valorDesconto;
	}

	public double pagar(DescontoStrategy desconto) {
        return getValorTotalAPagar(desconto);

	}
	
}
