/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.mil.fap.repositories;

import pe.mil.fap.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author dukz
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
