import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraFinanceira {

    public BigDecimal calcularJurosCompostos(double principal, double taxa, int meses) {
        double resultado = principal * Math.pow((1 + taxa), meses);

        // BigDecimal
        return new BigDecimal(resultado).setScale(2, RoundingMode.HALF_UP);
    }
}