package calculadora;

public class CalculadoraLogica {

    private double resultado = 0;
    private String operador = "";
    private boolean inicio = true;
    
    

    public void introducirNumero(double num) {
        if (inicio) {
            resultado = num;
            inicio = false;
        } else {
            calcular(num);
        }
    }

    private void calcular(double num) {
        switch (operador) {
            case "+" -> resultado += num;
            case "-" -> resultado -= num;
            case "*" -> resultado *= num;
            case "/" -> resultado /= num;
        }
    }

    public void setOperador(String op) {
        operador = op;
    }

    public double getResultado() {
        return resultado;
    }

    public void reset() {
        resultado = 0;
        operador = "";
        inicio = true;
    }
    
    
}

