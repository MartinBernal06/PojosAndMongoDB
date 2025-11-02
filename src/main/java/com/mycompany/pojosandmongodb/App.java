/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.pojosandmongodb;

import com.mycompany.pojosandmongodb.config.MongoClientProvider;
import com.mycompany.pojosandmongodb.exception.DaoException;
import com.mycompany.pojosandmongodb.exception.EntityNotFoundException;
import com.mycompany.pojosandmongodb.model.Direccion;
import com.mycompany.pojosandmongodb.model.Usuario;
import com.mycompany.pojosandmongodb.repository.IUsuarioDAO;
import com.mycompany.pojosandmongodb.repository.UsuarioDAO;
import java.time.Instant;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author martinbl
 */
public class App {

    public static void main(String[] args) {
        // Inicializa Solo Una Vez
        MongoClientProvider.INSTANCE.init();

        // Usa el DAO
        IUsuarioDAO dao = new UsuarioDAO();

        try {
            // CREATE
            Usuario nuevo = new Usuario(
                    new ObjectId(), 
                    "Martin", 
                    25,
                    new Direccion("Prueba", "Obregón", "MEX"),
                    List.of("beta", "premium"),
                    null
            );
            
            ObjectId id = dao.create(nuevo);
            System.out.println("Creado con ID: " + id);

            // READ
            dao.findById(id).ifPresent(u
                    -> System.out.println("Encontrado: " + u.getNombre() + " (" + u.getEdad() + ")"));

            // UPDATE
            nuevo.setEdad(26);
            dao.update(nuevo);
            System.out.println("Actualizado a edad 26.");

            // LIST
            var all = dao.findAll();
            System.out.println("Total usuarios: " + all.size());

            // DELETE
//            dao.deleteById(id);
//            System.out.println("Eliminado con ID: " + id);

        } catch (EntityNotFoundException e) {
            System.err.println("No encontrado: " + e.getMessage());
        } catch (DaoException e) {
            System.err.println("Error DAO: " + e.getMessage());
        }
    }
}
