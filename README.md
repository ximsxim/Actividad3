# Recursividad, Backtracking y Divide & Vencerás

Este proyecto implementa un sistema en consola en **Java** con tres problemas clásicos de programación, aplicando conceptos de **recursividad directa e indirecta**, **memoización**, **backtracking** y **divide & vencerás**.

---

## ¿Qué funciones se pueden realizar?

1. **Calcular números de Fibonacci**:  
   El usuario puede ingresar un número `n` y elegir entre tres formas de cálculo:  
   - Recursividad directa  
   - Recursividad indirecta  
   - Recursividad con memoización  

2. **Resolver el problema de Subset Sum (suma de subconjuntos)**:  
   El usuario ingresa una lista de números enteros y un valor objetivo.  
   El programa determina si existe un subconjunto cuya suma sea igual al objetivo, aplicando backtracking.  

3. **Resolver un Sudoku**:  
   El usuario selecciona el nivel de dificultad (fácil, medio o difícil).  
   - Se muestra primero el tablero inicial con algunas celdas vacías.  
   - Después, se le pregunta al usuario si desea ver la solución.  
   - En caso afirmativo, el sistema resuelve el Sudoku aplicando backtracking y muestra el tablero completo.  

4. **Salir del sistema**:  
   El usuario tiene la opción de cerrar el programa en cualquier momento.  

---

## ¿Qué técnicas se implementaron en este proyecto?

* **Recursividad directa**:  
  Usada en la función clásica de Fibonacci.  

* **Recursividad indirecta**:  
  Usada también en Fibonacci, donde el cálculo pasa por más de un método recursivo.  

* **Memoización (optimización de recursividad)**:  
  Se aplica en Fibonacci para almacenar resultados previamente calculados y evitar recomputaciones.  

* **Backtracking**:  
  - En **Subset Sum**, para probar diferentes combinaciones de subconjuntos.  
  - En **Sudoku**, para llenar paso a paso las celdas vacías y retroceder cuando una opción no es válida.  

* **Divide & Vencerás**:  
  Concepto aplicado en la descomposición de problemas grandes en subproblemas más pequeños (ejemplo: cálculo recursivo de Fibonacci).  

---

## ¿Cómo compilar el programa?

En la terminal, ubicarse en la carpeta raíz del proyecto y ejecutar:

### Windows
```powershell

javac -d bin -encoding UTF-8 src\*.java


macOS / Linux

javac -d bin -encoding UTF-8 src/*.java

Esto compilará todos los archivos .java y generará los .class en la carpeta bin/.


¿Cómo ejecutar el programa?

Dado que la clase principal Main está en el paquete src, la ejecución es:

java -cp bin src.Main