package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TermometroTest {

    @Test
    void deveRetornarTemperaturaEmCelsius() {
        TermometroCelsius termometro = new TermometroCelsius();
        termometro.setTemperatura(25.0f);
        assertEquals(25.0f, termometro.getTemperaturaEmCelsius());
    }

    @Test
    void deveAdaptarZeroGrausFahrenheit() {
        TermometroFahrenheitAdapter adapter = new TermometroFahrenheitAdapter();
        adapter.setTemperaturaF(32.0f);
        assertEquals(0.0f, adapter.getTemperaturaEmCelsius());
    }

    @Test
    void deveAdaptarCemGrausCelsiusEmFahrenheit() {
        TermometroFahrenheitAdapter adapter = new TermometroFahrenheitAdapter();
        adapter.setTemperaturaF(212.0f);
        assertEquals(100.0f, adapter.getTemperaturaEmCelsius());
    }

    @Test
    void deveTratarDoisTermometrosPelaInterface() {
        TermometroCelsius celsius = new TermometroCelsius();
        celsius.setTemperatura(37.0f);

        TermometroFahrenheitAdapter adapter = new TermometroFahrenheitAdapter();
        adapter.setTemperaturaF(98.6f);

        ITermometro[] termometros = { celsius, adapter };
        for (ITermometro t : termometros) {
            assertEquals(37.0f, t.getTemperaturaEmCelsius(), 0.1f);
        }
    }
}
