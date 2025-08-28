package com.example.demo.service;

import com.example.demo.entity.MyTestEntity;
import com.example.demo.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DataService {
    @Autowired
    DataRepository dataRepository;

    public ResponseEntity<MyTestEntity> getDataById(int id) {
        return dataRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<String> deleteDataById(int id) {
        return dataRepository.findById(id)
                .map(entity -> {
                    dataRepository.delete(entity);
                    return ResponseEntity.ok("Data deleted successfully");
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public MyTestEntity saveData(MyTestEntity myTestEntity) {
        return dataRepository.save(myTestEntity);
    }

    public MyTestEntity updateData(MyTestEntity myTestEntity) {
        if(dataRepository.findById(myTestEntity.getWorker_id()).isPresent())
            return dataRepository.save(myTestEntity);
        else
            return new MyTestEntity();
    }
}
