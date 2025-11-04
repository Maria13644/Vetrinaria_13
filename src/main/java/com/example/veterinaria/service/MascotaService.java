package com.example.veterinaria.service;

import com.example.veterinaria.model.Mascota;
import com.example.veterinaria.repository.MascotaRepositoy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {
    private final MascotaRepositoy mascotaRepositoy;

    public MascotaService(MascotaRepositoy mascotaRepositoy){
        this.mascotaRepositoy = mascotaRepositoy;
    }

    // Listar todas las mascotas
    public List<Mascota> listarTodas(){
        return mascotaRepositoy.findAll();
    }

    //Obtener mascota(s) por ID
    public Optional<Mascota> buscarPorID(Integer id){
        return mascotaRepositoy.findById(id);
    }

    // 3. Crear Mascota
    public Mascota crearMascota(Mascota mascota){
        return mascotaRepositoy.save(mascota);
    }

    // 4. Actualizar Mascota
    public Mascota actualizarMascota(Integer id, Mascota mascota){
        mascota.setId(id);
        return mascotaRepositoy.save(mascota);
    }

    // 5. Eliminar Mascota
    public void eliminarMascota(Integer id){
        mascotaRepositoy.deleteById(id);
    }


}
