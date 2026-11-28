# Gestor de Tareas Navegacion Multi-Vista

## Descripcion
Aplicacion web en Vaadin con navegacion entre listado Grid y vista de detalle, usando MainLayout con menu lateral.

## Como ejecutar
mvn spring-boot:run
# Abrir http://localhost:8080

## Rutas
/ -> Lista de tareas (TareasView)
/tareas/{id} -> Detalle de una tarea (TareaDetalleView)
/acerca -> Informacion (AcercaDeView)

## Estructura
com.tareas.Tarea -> record inmutable
com.tareas.views.MainLayout -> AppLayout con menu lateral
com.tareas.views.TareasView -> listado Grid, alta y enlace al detalle
com.tareas.views.TareaDetalleView -> detalle por id con HasUrlParameter
com.tareas.views.AcercaDeView -> vista informativa
