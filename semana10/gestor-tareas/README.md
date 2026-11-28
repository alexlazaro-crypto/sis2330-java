# Gestor de Tareas Spring Boot + Vaadin + Persistencia

## Descripcion
Aplicacion web con Vaadin y Spring Boot que usa TareaService inyectado y guarda las tareas en tareas.json con Gson.

## Como ejecutar
mvn spring-boot:run
# Abrir http://localhost:8080

## Empaquetar
mvn clean package
java -jar target/gestor-tareas-0.0.1-SNAPSHOT.jar

## Persistencia
Las tareas se guardan en tareas.json y se mantienen al reiniciar la app.

## Estructura
Tarea -> record inmutable
TareaService -> servicio con logica y persistencia json
TareaEditable -> clase mutable para el Binder
MainLayout -> layout con menu lateral
TareasView -> tabla Grid y formulario crud
TareaDetalleView -> vista detalle por id
