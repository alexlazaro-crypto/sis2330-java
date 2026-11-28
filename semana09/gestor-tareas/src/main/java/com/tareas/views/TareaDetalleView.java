package com.tareas.views;

import com.tareas.Tarea;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEvent;
import com.vaadin.flow.router.HasUrlParameter;
import com.vaadin.flow.router.Route;

@Route(value = "tareas", layout = MainLayout.class)
public class TareaDetalleView extends VerticalLayout implements HasUrlParameter<Long> {

    private final Paragraph txt = new Paragraph();

    public TareaDetalleView() {
        add(txt);
    }

    @Override
    public void setParameter(BeforeEvent ev, Long id) {
        Tarea t = TareasView.buscarPorId(id);
        if (t == null) {
            txt.setText("No existe una tarea con id " + id);
            return;
        }
        String est = t.comp() ? "completada" : "pendiente";
        txt.setText("Tarea " + t.id() + " - " + t.dsc() + " (" + est + ")");
    }
}
