package com.tareas.views;

import com.tareas.Tarea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import java.util.ArrayList;
import java.util.List;

@Route(value = "", layout = MainLayout.class)
public class TareasView extends VerticalLayout {

    private static final List<Tarea> TAREAS = new ArrayList<>();
    private static long nId = 1;
    private final Grid<Tarea> grd = new Grid<>(Tarea.class, false);
    private final TextField txtD = new TextField("Descripcion");

    public TareasView() {
        grd.addColumn(Tarea::id).setHeader("ID");
        grd.addColumn(Tarea::dsc).setHeader("Descripcion");
        grd.addColumn(t -> t.comp() ? "Si" : "No").setHeader("Completada");
        grd.addColumn(new ComponentRenderer<>(t ->
                new RouterLink("Ver detalle", TareaDetalleView.class, t.id())))
                .setHeader("Detalle");

        Button bAgr = new Button("Agregar", ev -> agregar());
        add(new HorizontalLayout(txtD, bAgr), grd);
        refrescar();
    }

    private void agregar() {
        String val = txtD.getValue().trim();
        if (val.isEmpty()) {
            Notification.show("La descipcion es obligatoria");
            return;
        }
        TAREAS.add(new Tarea(nId++, val, false));
        txtD.clear();
        refrescar();
    }

    private void refrescar() {
        grd.setItems(TAREAS);
    }

    public static Tarea buscarPorId(long id) {
        return TAREAS.stream()
                .filter(t -> t.id() == id)
                .findFirst()
                .orElse(null);
    }
}
