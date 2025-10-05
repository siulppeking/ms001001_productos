/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package pe.mil.fap.controllers;

import pe.mil.fap.entities.Producto;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import pe.mil.fap.repositories.ProductoRepository;

/**
 *
 * @author dukz
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoRestController {

    @Autowired
    ProductoRepository productRepository;

    @GetMapping()
    public List<Producto> findAll(@RequestHeader("X-User-Id") String userId) {
        System.out.println("userId: " + userId);
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable("id") Long id) {
        Optional<Producto> product = productRepository.findById(id);
        System.out.println(product);
        if (product.isPresent()) {
            return new ResponseEntity<>(product.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable Long id, @RequestBody Producto input) {
        input.setId(id);
        Producto product = productRepository.save(input);
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody Producto input, @RequestHeader("X-User-Id") String userId) {
        input.setUserIdCreated(userId);
        Producto product = productRepository.save(input);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
