package com.tareas;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
public class TareaService {

    private static final String ARCH = "tareas.json";
    private final Gson gsn = new GsonBuilder().setPrettyPrinting().create();
    private final List<Tarea> lst = new ArrayList<>();
    private long nId = 1;

    public TareaService() {
        cargar();
    }

    public synchronized List<Tarea> listar() {
        return List.copyOf(lst);
    }

    public synchronized Tarea agregar(String dsc) {
        Tarea nva = new Tarea(nId++, dsc, false);
        lst.add(nva);
        guardar();
        return nva;
    }

    public synchronized void actualizar(Tarea act) {
        lst.removeIf(x -> x.id() == act.id());
        lst.add(act);
        guardar();
    }

    public synchronized void eliminar(long id) {
        lst.removeIf(x -> x.id() == id);
        guardar();
    }

    public synchronized Tarea buscarPorId(long id) {
        return lst.stream()
                .filter(x -> x.id() == id)
                .findFirst()
                .orElse(null);
    }

    private void cargar() {
        Path p = Path.of(ARCH);
        if (!Files.exists(p)) {
            return;
        }
        try (FileReader rdr = new FileReader(ARCH)) {
            Type tp = new TypeToken<List<Tarea>>() {
            }.getType();
            List<Tarea> gds = gsn.fromJson(rdr, tp);
            if (gds != null) {
                lst.addAll(gds);
                nId = lst.stream().mapToLong(Tarea::id).max().orElse(0) + 1;
            }
        } catch (IOException ex) {
            throw new RuntimeException("No se pudo leer " + ARCH, ex);
        }
    }

    private void guardar() {
        try (FileWriter wrt = new FileWriter(ARCH)) {
            gsn.toJson(lst, wrt);
        } catch (IOException ex) {
            throw new RuntimeException("No se pudo escribir " + ARCH, ex);
        }
    }
}
