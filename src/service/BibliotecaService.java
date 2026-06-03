package service;

import java.util.ArrayList;
import model.MaterialBibliografico;

public class BibliotecaService {

    private ArrayList<MaterialBibliografico> materiales;

    public BibliotecaService() {
        materiales = new ArrayList<>();
    }

    public void agregarMaterial(MaterialBibliografico material) {
        materiales.add(material);
        System.out.println("Material agregado.");
    }

    public void mostrarMateriales() {

        if(materiales.isEmpty()) {
            System.out.println("No hay materiales registrados.");
            return;
        }

        for(MaterialBibliografico material : materiales) {
            material.mostrarInformacion();
            System.out.println("----------------");
        }
    }
}