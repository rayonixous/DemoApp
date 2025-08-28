package com.example.demo.controller;

import com.example.demo.entity.MyTestEntity;
import com.example.demo.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/crud")
public class CrudController {
    @Autowired
    DataService dataService;

    /*@GetMapping("/hello")
    public String getData(){
        return "Hello, world!";
    }*/

    @GetMapping("/get/{id}")
    public ResponseEntity<MyTestEntity> getDataById(@PathVariable("id") int id) {
        return dataService.getDataById(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDataById(@PathVariable("id") int id) {
        return dataService.deleteDataById(id);
    }

    @PostMapping("/create")
    public ResponseEntity<MyTestEntity> createData(@RequestBody MyTestEntity myTestEntity) {
        return ResponseEntity.ok(dataService.saveData(myTestEntity));
    }

    @PutMapping("/update")
    public ResponseEntity<MyTestEntity> updateData(@RequestBody MyTestEntity myTestEntity) {
            MyTestEntity updatedEntity = dataService.updateData(myTestEntity);
            if (updatedEntity.getWorker_id() != 0) {
                return ResponseEntity.ok(updatedEntity);
            } else {
                return ResponseEntity.notFound().build();
            }
    }
}
