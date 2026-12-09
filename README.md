# Proyecto Equipo 04: Tienda online de pádel (Java)

Programa en Java que simula una tienda online de pádel. Se compra con saldo: se puede crear una cuenta
(con +20 € de bono de registro), iniciar sesión, añadir saldo y elegir productos del catálogo, con descuento
según el precio de la compra. El código se ha refactorizado para que sea más limpio y fácil de entender.

## Integrantes del equipo

* **Gonzalo Jiménez Gavira** - Líder de Git
* **Gonzalo Hidalgo** - Refactorización Java
* **Antonio José Perea** - Desarrollo Web
* **Aimar Montero** - Pruebas y Documentación

## Cómo abrir el proyecto en Eclipse

El código está en la rama `java` (la rama `main` no contiene código).

```bash
git clone -b java git@github.com:gjimenezgavira/proyecto-equipo-04.git
```

En Eclipse: **File → Import → General → Existing Projects into Workspace**, elegir la carpeta
`proyecto-equipo-04/java` y pulsar **Finish**. Para ejecutarlo: clic derecho en `MainCódigoNormal.java`
→ **Run As → Java Application**.

## Mejoras realizadas en el código (Antes y Después)

| Patrón aplicado | ¿Cómo estaba antes? (código original) | ¿Cómo ha quedado? (código refactorizado) |
| :--- | :--- | :--- |
| **Rename** | Atributo `contraseña`, métodos `getContraseña()` / `setContraseña()` y objeto `c1`. | `contrasena`, `getContrasena()` / `setContrasena()` y `cuentaPadel`. |
| **Extract Method** | El `main` tenía 209 líneas con 11 bloques `do/try/catch` copiados una y otra vez. | Cuatro métodos `leerString`, `leerEntero` (2 versiones) y `leerFloat` en `Padel`; el `main` queda en unas 95 líneas. |
| **Eliminar código duplicado** | Mismo bloque de lectura y validación repetido en 11 sitios. | Una sola línea en cada sitio: `Padel.leerFloat("...")`. |
| **Corrección de tipos** | El total era `int` y perdía los decimales. | `private float total;` y `float getTotal()`. |
| **Extract Constant** | Números sueltos: `120`, `6`, `85` (precios), `150` y `0.80f` (descuento) y `+ 20` (bono de registro). | Constantes `static final`: `PRECIO_PALA`, `PRECIO_BOTE_PELOTAS`, `PRECIO_ZAPATILLAS`, `UMBRAL_DESCUENTO`, `FACTOR_DESCUENTO` y `BONO_REGISTRO`. |
| **Javadoc** | Solo comentarios `//` sueltos; clases y métodos sin documentar. | Comentarios `/** ... */` en las dos clases, las constantes y todos los métodos. |

## Evidencia del trabajo en equipo (Git Log)

Main:
d4a230e (HEAD -> main, origin/main, origin/HEAD) Quitar carpeta java de main (el código vive en la rama java)
46e1f87 Merge pull request #6 from gjimenezgavira/java
0229083 Quitar module-info.java
b55045f Estructura de proyecto Eclipse con paquete ENT_Codigo
c31977c Código refactorizado
bd93eb2 Añadir métodos de lectura en Padel y simplificar main
4d73ba4 Revert "Merge pull request #4 from gjimenezgavira/pagina-web"
d50e2a5 Corregir archivo MainCodigoNormal
8b74c6b Merge pull request #4 from gjimenezgavira/pagina-web
0d8521f feat: mover archivos a carpeta web y corregir ruta css
57ced79 refactor(java): actualizar codigo java con marcas 01-12-26
99c0719 Añadir trabajoentorno HTML y CSS
211825a Delete index.html
e831d80 Delete index.html
97246f1 Merge pull request #2 from gjimenezgavira/pagina-web
0382bb0 chore: iniciar rama pagina-web
fb45dce Delete java directory
7c6ca19 Merge pull request #1 from gjimenezgavira/java
dd3836e subida de codigo original en la carpeta java ya creada
304436c chore: eliminar carpeta java de main
76257bd subida de codigo original
73734ad feat: subida inicial del codigo original

Java:
33aed01 (HEAD -> java, origin/java) Codigo final
a64032d Terminar refactorización: constantes, Javadoc y correcciones finales
0229083 Quitar module-info.java
b55045f Estructura de proyecto Eclipse con paquete ENT_Codigo
c31977c Código refactorizado
bd93eb2 Añadir métodos de lectura en Padel y simplificar main
d50e2a5 Corregir archivo MainCodigoNormal
57ced79 refactor(java): actualizar codigo java con marcas 01-12-26
dd3836e subida de codigo original en la carpeta java ya creada
304436c chore: eliminar carpeta java de main
76257bd subida de codigo original
73734ad feat: subida inicial del codigo original

pagina-web:
4e1a670 (HEAD -> pagina-web, origin/pagina-web) eliminar carpeta no deseada
ff04ed8 pagina web terminada
66e8df2 feat: actualizar archivos de la carpeta web
0d8521f feat: mover archivos a carpeta web y corregir ruta css
99c0719 Añadir trabajoentorno HTML y CSS
211825a Delete index.html
0382bb0 chore: iniciar rama pagina-web
304436c chore: eliminar carpeta java de main
76257bd subida de codigo original
73734ad feat: subida inicial del codigo original
