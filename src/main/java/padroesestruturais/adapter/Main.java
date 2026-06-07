package padroesestruturais.adapter;

public class Main {
    public static void main(String[] args) {
        TermometroCelsius celsius = new TermometroCelsius();
        celsius.setTemperatura(25.0f);
        System.out.println("Celsius direto: " + celsius.getTemperaturaEmCelsius() + " C");

        TermometroFahrenheitAdapter adapter = new TermometroFahrenheitAdapter();
        adapter.setTemperaturaF(77.0f);
        System.out.println("Fahrenheit adaptado: " + adapter.getTemperaturaEmCelsius() + " C");

        ITermometro[] termometros = { celsius, adapter };
        System.out.println("--- Leituras via interface ---");
        for (ITermometro t : termometros) {
            System.out.println(t.getTemperaturaEmCelsius() + " C");
        }
    }
}
