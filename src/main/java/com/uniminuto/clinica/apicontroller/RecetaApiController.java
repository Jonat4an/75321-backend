/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.RecetaApi;
import com.uniminuto.clinica.entity.Receta;
import com.uniminuto.clinica.model.RespuestaRs;
import com.uniminuto.clinica.service.RecetaService;
import java.util.List;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Brayan Zabala
 */
@RestController
public class RecetaApiController implements RecetaApi{

    @Autowired
    private RecetaService recetaService;
    
    @Override
    public ResponseEntity<RespuestaRs> guardarReceta(Receta receta) throws BadRequestException {
        RespuestaRs respuesta = new RespuestaRs();
        try {
            
                this.recetaService.save(receta);
            respuesta.setMensaje("Receta Creada Correctamente");
            respuesta.setStatus(200);
        }catch (Exception ex) {
            respuesta.setMensaje("La receta no pudo ser creada");
            respuesta.setStatus(500);
        }
        return ResponseEntity.ok(respuesta);
    }

    @Override
    public ResponseEntity<List<Receta>> listarTodo(){
        return ResponseEntity.ok(this.recetaService.listarTodo());    
    }
    
}
