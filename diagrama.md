```mermaid
classDiagram
    class ITermometro {
        <<interface>>
        +getTemperaturaEmCelsius() float
    }

    class TermometroCelsius {
        -float temperatura
        +setTemperatura(float) void
        +getTemperaturaEmCelsius() float
    }

    class TermometroFahrenheit {
        -float temperaturaF
        +setTemperaturaF(float) void
        +getTemperaturaF() float
    }

    class TermometroFahrenheitAdapter {
        +getTemperaturaEmCelsius() float
    }

    TermometroCelsius ..|> ITermometro
    TermometroFahrenheitAdapter ..|> ITermometro
    TermometroFahrenheitAdapter --|> TermometroFahrenheit
```
