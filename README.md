# Discount Tickets - Sistema de Venta de Entradas en Java

Aplicación desarrollada en Java orientada a la gestión de venta de entradas, validación de tarifas y aplicación de descuentos y reglas de negocio según el perfil del comprador o tipo de evento.

---

## Capturas de la Aplicación

| Interfaz / Ejecución | Resumen de Compra y Descuento |
| :---: | :---: |
| ![Captura 1](img/1.jpg) | ![Captura 2](img/2.jpg) |

---

## Objetivo y Funcionalidades

El proyecto fue desarrollado para poner en práctica los fundamentos de la Programación en Java:
- **Gestión de tickets:** Modelado de tipos de entrada, categorías de público (estudiante, jubilado, general) y eventos.
- **Lógica de descuentos:** Aplicación dinámica de porcentajes de rebaja y promociones sobre el precio base según los criterios seleccionados.
- **Validación de entradas:** Control de flujo de datos introducidos por el usuario y comprobación de límites de cantidad.
- **Cálculo y desglose:** Generación del total a pagar, importe descontado y resumen de la transacción.

---

## 🛠️ Tecnologías y Conceptos Aplicados

- **Lenguaje:** Java (JDK 8 o superior).
- Métodos de cálculo de lógica de negocio.
- Gestión de flujos de entrada/salida de datos.
- Biblioteca Swing para la intefaz gráfica. 
---

## Estructura del Repositorio

```text
├── src/              # Código fuente de las clases Java (.java)
├── img/              # Capturas y recursos gráficos del proyecto
│   ├── 1.jpg
│   └── 2.jpg
└── README.md
```

---

## Cómo compilar y ejecutar

1. Clona el repositorio:
   ```bash
   git clone https://github.com/TamezeDev/discount-tickets.git
   ```
2. Accede al directorio del proyecto:
   ```bash
   cd discount-tickets
   ```
3. Compila y ejecuta el proyecto:
   ```bash
   # Desde el directorio con el código fuente
   javac src/*.java -d bin/
   java -cp bin Main
   ```
   *o ábrelo directamente en tu IDE IntelliJ IDEA*.
