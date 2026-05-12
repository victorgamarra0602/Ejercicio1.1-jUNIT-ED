# Ejercicio 1.1 - JUnit - Entornos de Desarrollo

## Descripción
Proyecto Maven en Java que implementa la clase `Cadena` con varios métodos de manipulación de cadenas, junto con su clase de test `CadenaTest` usando JUnit 5.

## Estructura del proyecto
```
Ejercicio1-1-jUNIT-ED/
└── src/
    ├── main/java/org/cuatrovientos/ed/
    │   └── Cadena.java
    └── test/java/org/cuatrovientos/ed/
        └── CadenaTest.java
```

## Métodos implementados

| Método | Descripción |
|--------|-------------|
| `longitud(String cadena)` | Devuelve la longitud de la cadena |
| `vocales(String cadena)` | Devuelve el número de vocales minúsculas |
| `invertir(String cadena)` | Devuelve la cadena en orden inverso |
| `contarLetra(String cadena, char caracter)` | Cuenta las veces que aparece un carácter |

## Tests
Cada método tiene **2 tests**:
- Un caso normal
- Un caso con cadena vacía

Resultado: ✅ 8/8 tests pasados

## Tecnologías
- Java 17
- Maven
- JUnit 5.11.0
- Eclipse IDE
