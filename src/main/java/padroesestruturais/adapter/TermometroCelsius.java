package padroesestruturais.adapter;

public class TermometroCelsius implements ITermometro {

    private float temperatura;

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
    }

    public float getTemperaturaEmCelsius() {
        return temperatura;
    }
}
