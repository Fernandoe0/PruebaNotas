&nbsp;App de Notas (Compose + MVVM)



\## 📌 Descripción

Esta aplicación permite \*\*gestionar notas personales\*\* usando \*\*Jetpack Compose\*\* y la arquitectura \*\*MVVM\*\*.  



\### Funcionalidades:

\- Mostrar lista de notas.

\- Agregar una nueva nota.

\- Eliminar notas existentes.

\- Mantener el estado al rotar la pantalla gracias a `ViewModel`.



---



\## Arquitectura MVVM aplicada



\- \*\*Modelo (`Nota.kt`)\*\*  

&nbsp; Define la entidad `Nota` con un `id` y un `texto`.



\- \*\*ViewModel (`NotaViewModel.kt`)\*\*  

&nbsp; - Mantiene la lista de notas usando `MutableStateFlow`.  

&nbsp; - Expone el estado con `StateFlow` para la UI.  

&nbsp; - Tiene funciones `addNota()` y `removeNota()` para modificar la lista.  



\- \*\*Vista (`MainScreen.kt`)\*\*  

&nbsp; - Usa `collectAsStateWithLifecycle()` para observar las notas.  

&nbsp; - Permite escribir y agregar nuevas notas.  

&nbsp; - Muestra cada nota en una tarjeta con botón \*\*Eliminar\*\*.  



---



\## Capturas de pantalla



\### Pantalla inicial (sin notas)

!\[pantalla vacía](docs/Inicio.jpeg)



\### Agregando notas

!\[pantalla con notas](docs/Agregar.jpeg)



\### Eliminando notas

!\[pantalla eliminar](docs/Eliminar.jpeg)



---

\## 🚀 Cómo ejecutar

1\. Clonar el repositorio:

&nbsp;  ```bash

&nbsp;  git clone https://github.com/Fernandoe0/PruebaNotas.git

