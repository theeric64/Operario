package datos;

import logica.Operario;
import java.util.HashMap;

public class ModeloDatos {
    private HashMap<String, Operario> mapaOperarios = new HashMap<>();

    public String registrar(Operario op) {
        if (mapaOperarios.containsKey(op.getDocumento())) {
            return "No";
        }
        mapaOperarios.put(op.getDocumento(), op);
        return "Si";
    }

    public Operario consultar(String documento) {
        return mapaOperarios.getOrDefault(documento, null);
    }

    public void listarTodos() {
        System.out.println("=== Lista de Operarios ===");
        for (Operario op : mapaOperarios.values()) {
            System.out.println(op.toString());
        }
    }
}