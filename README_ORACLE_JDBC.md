# Instrucciones para agregar el driver JDBC de Oracle

1. Descarga el archivo `ojdbc8.jar` desde la página oficial de Oracle: https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html
2. Coloca el archivo `ojdbc8.jar` en la carpeta de tu proyecto o en una carpeta llamada `lib`.
3. Para compilar y ejecutar tu programa, usa los siguientes comandos en PowerShell (ajusta la ruta si usas una carpeta `lib`):

```
javac -cp .;ojdbc8.jar hola.java
java -cp .;ojdbc8.jar hola
```

Si usas una carpeta `lib`, reemplaza `ojdbc8.jar` por `lib\ojdbc8.jar` en los comandos.

Continúa con la implementación del código de conexión en `hola.java`.