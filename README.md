Sistema de Tarifa Inteligente — TAXIYOPAL


Información del Estudiante y del Curso

1 Nombre Completo: Cristofer Leonardo Arciniegas Valderrama.
2 Programa: Ingeniería de Sistemas
3 Semestre: 1
4 Curso: Algoritmos I — Uniremington Yopal



 Tecnologías y Entorno de Desarrollo

Lenguaje: Java
Versión Utilizada:* Java SE 17 (o superior)
Herramienta de Desarrollo: Text Editor / IDE (VS Code, NetBeans, IntelliJ)
Paradigma: Programación Estructurada / Lógica Condicional


 Instrucciones de Compilación y Ejecución

Para ejecutar este programa desde la terminal o línea de comandos, asegúrate de tener instalado el Kit de Desarrollo de Java (JDK) y sigue estos pasos:

### 1. Compilación
Abre la terminal en la carpeta donde se encuentra el archivo `TARIFAINTELIGENTE.java` y ejecuta el siguiente comando para generar el bytecode:

TABLA de los casos de prueba y resultado

=======================================================
              RECIBO DE VIAJE - TAXIYOPAL
Vehículo: 1          Kilómetros: 22.0 km
Subtotal base:         $22.000
Recargos aplicados:    60%
Valor con recargos:    $35.200
Descuento (Pasajero Frecuente): 10.0%
TOTAL A PAGAR:         $31.680
=======================================================

REFLEXIÓN 

Al resolver este caso práctico, consolidé la importancia de las estructuras condicionales anidadas y secuenciales para modelar reglas de negocio complejas dentro de un flujo lógico algorítmico. Aprendí que el orden de evaluación de las variables (como calcular primero los subtotales, luego los recargos acumulativos y finalmente los descuentos) es crítico para evitar errores de cálculo en cascada. La mayor dificultad técnica enfrentada radicó en la gestión del búfer del objeto Scanner al alternar entre la lectura de datos numéricos (nextInt, nextFloat) y cadenas de texto (nextLine), lo cual requería un vaciado estratégico del flujo para evitar que el programa saltara entradas del usuario. Asimismo, estructurar correctamente la prioridad entre la tarifa mínima base y la tarifa solidaria final exigió un análisis riguroso de la lógica proposicional para garantizar la equidad del cobro según la zona del viaje.