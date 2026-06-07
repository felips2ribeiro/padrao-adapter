package padroesestruturais.adapter;

public class TermometroFahrenheitAdapter extends TermometroFahrenheit implements ITermometro {

    public float getTemperaturaEmCelsius() {
        return (getTemperaturaF() - 32) * 5 / 9;
    }
}
