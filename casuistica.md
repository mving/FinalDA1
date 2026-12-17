# Casuística de Pruebas - Robot Operations Monitor

Se ejecutaron las pruebas exhaustivas de la aplicación sobre los distintos escenarios de conectividad y comportamiento definidos por la organización para la flota de servicio. Todos los casos arrojaron resultados exitosos, confirmando la solidez de la refactorización (MVVM), las reglas de negocio y la persistencia atómica.

A continuación, se detalla el comportamiento verificado en cada caso.

---

### 1. Comportamiento en Escenario de Operación Normal (Flota Inicial)
**Configuración:** `NORMAL`, `ACCEPTED`
* **Acción:** Se lanza la aplicación y se pulsa "Actualizar".
* **Resultado exitoso:**
  * Se renderizan en pantalla los 3 robots (R01, R02 y R03) correctamente, reflejando su estado (`IDLE` o `ERROR`) y batería correspondiente.
  * Al marcar el checkbox *"Mostrar solo estado crítico"*, la lista filtra correctamente a los robots sanos y exhibe exclusivamente a R02 (15% batería, es decir, estrictamente menor a 20%) y R03 (estado ERROR).
  * Al solicitar una operación para el robot R01, este pasa al estado local *"Enviando solicitud..."*, bloquea el botón para prevenir peticiones dobles, y transita al estado verde *"Operación completada"*.
  * Al rotar la pantalla, los resultados de las solicitudes y los filtros se mantuvieron intactos sin reiniciarse.

### 2. Comportamiento en Escenario de Cambio de Condiciones Físicas (Batería Baja)
**Configuración:** `LOW_BATTERY`, `ACCEPTED`
* **Acción:** Estando la app en funcionamiento y con la última foto en `NORMAL`, se presiona "Actualizar". La flota externa presenta un desgaste crítico en el robot R01.
* **Resultado exitoso:**
  * Se detecta correctamente que el robot R01 disminuyó su batería al 10%.
  * Al marcar la casilla de estado crítico, ahora R01 aparece en la lista filtrada de manera reactiva, sumándose a R02 y R03.
  * Si se intenta presionar *"Solicitar operación"* sobre el robot R01, el cliente **bloquea la orden instantáneamente** informando el rechazo *"Batería insuficiente (<20%)"*, demostrando que se cumplen las pre-validaciones del negocio.

### 3. Comportamiento del Negocio y Reglas de Rechazo (Flota Ocupada y Datos Atrasados)
**Configuración A:** `WORKING`, `ACCEPTED`
* **Acción:** Se actualiza y la flota muestra a R01 como ocupado (`WORKING`).
* **Resultado exitoso:** Al intentar enviarle un comando a R01, la app lo rechaza en el acto argumentando *"Robot no está IDLE"*.

**Configuración B:** `STALE`, `ACCEPTED`
* **Acción:** La flota responde correctamente, pero con una telemetría vieja (antigüedad de 60 segundos por parte de la central).
* **Resultado exitoso:** A pesar de que los robots tienen buena batería y están `IDLE`, la app prohíbe operar, bloqueando cualquier solicitud e informando *"Telemetría antigua (>30s)"* en el 100% de la flota.

### 4. Resiliencia ante Fallos de Conexión (Offline-first)
**Configuración:** `HTTP_ERROR` o `TIMEOUT`
* **Acción:** Tras haber obtenido con éxito una flota válida, se simula una caída en la infraestructura de red o una falla 503 en el servidor central al pulsar "Actualizar".
* **Resultado exitoso:** 
  * La aplicación captura limpiamente la excepción de red.
  * **Los datos en pantalla no se pierden**. La app recupera la lista desde la base de datos (Room) local, permitiendo seguir filtrando e interactuando sobre la última foto válida de la flota de manera estable.
  * La interfaz avisa del problema mostrando un banner explícito: *"Error de conexión (mostrando datos cacheados)"*, sin reemplazar los datos por una lista vacía erróneamente.

### 5. Confirmación de Flota Vacía Auténtica
**Configuración:** `EMPTY`
* **Acción:** El servidor se restablece y envía un JSON correcto con un arreglo de robots vacío (`[]`).
* **Resultado exitoso:** A diferencia del error de red, la aplicación comprende de manera inteligente que se trata de un borrado legítimo. La base de datos es purgada atómicamente y la pantalla principal pasa a mostrar *"Flota vacía"*.

### 6. Rechazos Externos (Reglas de Servidor)
**Configuración:** `NORMAL`, `REJECTED` o `TIMEOUT` de Operación.
* **Acción:** Se solicita una operación válida para R01 (suficiente batería e IDLE), por lo que las reglas del cliente la permiten.
* **Resultado exitoso:** El comando inicia el viaje. Al toparse con una negativa explícita de servidor o un fallo en el medio del envío de la acción, el sistema local abandona el progreso y notifica explícitamente mediante texto en rojo el desenlace final (*"Solicitud rechazada explícitamente"* o *"Error de comunicación"*), protegiendo la coherencia de la operación solicitada.