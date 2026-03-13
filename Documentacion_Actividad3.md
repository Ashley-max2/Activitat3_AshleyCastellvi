# Documentación - Activitat 3
**Alumna:** Ashley Castellvi
**Módulo:** Programación Multimedia y Dispositivos Móviles

---

## Estructura de la Aplicación
He centralizado la aplicación usando `MainActivity.kt` como un menú principal que enlaza a los demás ejercicios mediante `Intent`. Todo está declarado correctamente en el `AndroidManifest.xml` para evitar crasheos de navegación.  

*(Insertar CAPTURA 1: Del código del menú en `MainActivity.kt`)*
*(Insertar CAPTURA 2: De la app corriendo en el menú principal)*

---

## Ejercicio 11: Scroll horizontal y Toggle
En `activity_ejercicio11.xml` he creado un `HorizontalScrollView` que engloba un `LinearLayout` con los siete botones. En Kotlin, la lógica captura el evento del `ToggleButton` para desactivar o activar la visibilidad del scroll usando `miScroll.isHorizontalScrollBarEnabled`. Todo con nombres muy directos como pediría un desarrollador junior.

*(Insertar CAPTURA 3: Del archivo `activity_ejercicio11.xml` mostrando el ScrollView)*
*(Insertar CAPTURA 4: Kotlin mostrando el if/else de `isHorizontalScrollBarEnabled`)*
*(Insertar CAPTURA 5: App corriendo del toggle funcionando)*

---

## Ejercicio 12: Diseños con diferentes Layouts
El botón lleva a un submenú que divide el ejercicio en tres *Activities* diferentes según el layout empleado: `TableLayout`, `GridLayout` y `LinearLayout`.
He "dibujado" las cajas de color utilizando `TextViews` sin texto a los que les apliqué colores fijos como `android:background="#6200EE"` y diferentes `layout_weight` o `layout_span` según el modelo requerido, sin insertar ninguna imagen externa.

*(Insertar CAPTURA 6: `activity_ej12_grid.xml` mostrando los properties de row/column)*
*(Insertar CAPTURA 7: `activity_ej12_table.xml` mostrando el stretchColumns)*
*(Insertar CAPTURA 8: App corriendo con el resultado de las cajas moradas)*

---

## Ejercicio 13: RelativeLayout
He reproducido la figura pedida únicamente a través de código XML mediante un `<RelativeLayout>`. Cada caja de color se ancló a las contiguas (ej: `layout_toLeftOf` y `layout_below`) para que, al darles una medida fija o un anclaje `alignParentTop/Bottom`, mantengan las proporciones dictadas y se genere también el espacio vacío arriba a la izquierda.

*(Insertar CAPTURA 9: `activity_ejercicio13.xml` donde se vea un `layout_below` o `toLeftOf`)*
*(Insertar CAPTURA 10: App corriendo mostrando las proporciones del dibujo)*

---

## Ejercicio 14: Calculadora Funcional
El diseño `activity_ejercicio14.xml` lo gestiona un `<GridLayout>` de 4 columnas para colocar de forma sencilla todos los números y operadores básicos. La lógica en `Ejercicio14Activity.kt` se resolvió mediante variables globales como `num1` y `num2`, concatenando strings para la pantalla y operando después dentro de un `if/else` largo en el botón igual.

*(Insertar CAPTURA 11: `Ejercicio14Activity.kt` parte de las variables y del botón igual con los `if`)*
*(Insertar CAPTURA 12: App corriendo de una suma o resta que se haya completado)*

---

**Enlace al repositorio de GitHub:** *(Insertar aquí tu enlace a GitHub)*
**Formatos:** Archivo .apk generado localizable bajo la pestaña *Releases* del repositorio.
