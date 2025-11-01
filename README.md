Este proyecto implementa un algoritmo de codificación de Huffman para la compresión y descompresión de archivos de texto.

####  Configurar el Artefacto (Solo la primera vez)

1. Ve a `File` > `Project Structure...` (o presiona `⌘;` en Mac / `Ctrl+Alt+Shift+S` en Windows).
2. En el menú de la izquierda, selecciona **`Artifacts`**.
3. Si el artefacto no está creado, haz clic en el botón **`+`** (Agregar), selecciona `JAR`, y luego **`From modules with dependencies...`**.
4. Asegúrate de que la **`Main Class`** esté configurada a `Main` (o la clase que contiene el método `main`).
5. Haz clic en **`OK`** y luego en **`Apply`** para guardar la configuración.

###  Construir el Archivo JAR
1. Una vez configurado el artefacto, ve al menú principal de IntelliJ: **`Build`** > **`Build Artifacts...`**
2. Selecciona **`HuffmanCompressor_jar`** y luego haz clic en **`Build`**.
    
Al completar este paso, el archivo ejecutable `TPHuffman2.jar` se habrá generado en la ruta: `out/artifacts/HuffmanCompressor_jar/TPHuffman2.jar`.
#### Ejecución desde la Línea de Comandos
El programa se ejecuta utilizando la Máquina Virtual de Java (JVM) y requiere la **ruta al archivo de entrada** como único argumento.

##### 1. Posicionamiento en el Directorio

Asegúrate de estar en la carpeta raíz del proyecto, `TPHuffman2`, donde se encuentran la carpeta `out/` y los archivos de entrada (como `datos.txt`).

Bash
```
cd /ruta/completa/a/TPHuffman2
```
##### 2. Comando para Compresión - Descompresión

Utiliza la ruta al archivo JAR ejecutable dentro de la carpeta `out/artifacts/`.

**Sintaxis General:**
Bash

```
java -jar out/artifacts/HuffmanCompressor_jar/TPHuffman2.jar [NOMBRE_DEL_ARCHIVO_DE_ENTRADA]
```

**Ejemplo de Compresión (usando `datos.txt`):**

Bash
```
java -jar out/artifacts/HuffmanCompressor_jar/TPHuffman2.jar datos.txt
```

Al ejecutarse, el programa determinará la operación necesaria:

- Si el archivo de entrada **NO termina** en `.huff`, realiza la **COMPRESIÓN**, en el caso contrario realiza **DESCOMPRESIÓN**. 
- Resultado: Se generará un nuevo archivo con la extensión `.huff` (ej. `datos.txt.huff`).
- Resultado: Se generará un nuevo archivo **descomprimido** (ej. `datos.txt.unhuff`).
