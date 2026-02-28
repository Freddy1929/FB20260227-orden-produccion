package com.example.FB20260227_orden_produccion;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/ordenes")
public class OrdenController {

    // Simulamos una base de datos en memoria usando una Lista
    private static List<Map<String, String>> listaOrdenes = new ArrayList<>();

    // 1. OBTENER TODAS LAS ÓRDENES (READ)
    @GetMapping
    public List<Map<String, String>> listarTodas() {
        return listaOrdenes;
    }

    // 2. CREAR UNA NUEVA ÓRDEN (CREATE)
    @PostMapping
    public String crearOrden(@RequestBody Map<String, String> nuevaOrden) {
        listaOrdenes.add(nuevaOrden);
        return "Orden de producción guardada con éxito por Freddy Baque.";
    }

    // 3. OBTENER UNA ÓRDEN POR ID (READ SINGLE)
    @GetMapping("/{id}")
    public Map<String, String> obtenerPorId(@PathVariable int id) {
        try {
            return listaOrdenes.get(id);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "La orden no existe");
            return error;
        }
    }

    // 4. ACTUALIZAR UNA ÓRDEN (UPDATE)
    @PutMapping("/{id}")
    public String actualizarOrden(@PathVariable int id, @RequestBody Map<String, String> ordenActualizada) {
        if (id >= 0 && id < listaOrdenes.size()) {
            listaOrdenes.set(id, ordenActualizada);
            return "Orden " + id + " actualizada correctamente.";
        }
        return "Error: ID no encontrado.";
    }

    // 5. ELIMINAR UNA ÓRDEN (DELETE)
    @DeleteMapping("/{id}")
    public String eliminarOrden(@PathVariable int id) {
        if (id >= 0 && id < listaOrdenes.size()) {
            listaOrdenes.remove(id);
            return "Orden " + id + " eliminada.";
        }
        return "Error: No se pudo eliminar la orden.";
    }
}
