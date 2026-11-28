package com.tareas.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLink;

public class MainLayout extends AppLayout {

    public MainLayout() {
        DrawerToggle tgl = new DrawerToggle();
        H1 tit = new H1("Gestor de Tareas");
        RouterLink lkLst = new RouterLink("Lista de Tareas", TareasView.class);
        RouterLink lkAcr = new RouterLink("Acerca de", AcercaDeView.class);
        VerticalLayout mnu = new VerticalLayout(lkLst, lkAcr);
        addToNavbar(tgl, tit);
        addToDrawer(mnu);
    }
}
