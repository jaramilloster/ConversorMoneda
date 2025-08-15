# Conversor de Moneda (Java 17 + Maven)

Aplicación de consola para convertir entre monedas usando [ExchangeRate-API](https://www.exchangerate-api.com/).

## Requisitos
- Java 17+
- Maven 3.8+
- Conexión a internet
- API Key de ExchangeRate-API (plan gratuito sirve)

## Configuración
1. Consigue tu API Key gratuita en https://www.exchangerate-api.com/.
2. Opción A (recomendada): exporta la variable de entorno antes de ejecutar:
   - Linux / macOS:
     ```bash
     export EXCHANGERATE_API_KEY=TU_API_KEY
     ```
   - Windows (PowerShell):
     ```powershell
     setx EXCHANGERATE_API_KEY "TU_API_KEY"
     ```
3. Opción B: edita `ApiClient.java` y reemplaza `YOUR_API_KEY` por tu clave.

## Ejecutar
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.conversor.ConversorMoneda"
```

## Menú incluido
```
1) USD -> ARS
2) ARS -> USD
3) USD -> BRL
4) BRL -> USD
5) USD -> COP
6) COP -> USD
7) Salir
```

## Notas
- La API devuelve tasas con base en la moneda `desde` que selecciones.
- Si la API no responde o tu clave es inválida verás un mensaje con el código HTTP.

---
Hecho con ❤️ y Java.
