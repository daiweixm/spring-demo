package com.example.demo.controller;

import com.example.demo.dto.UserCreateRequest;
import com.example.demo.dto.UserResponse;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/uers")
public class UserController {

     private final Map<Long, UserResponse> dbUser = new ConcurrentHashMap<>();
     private final AtomicLong idGen = new AtomicLong(0);

     @GetMapping
     public List<UserResponse> list(){
         return new ArrayList<>(dbUser.values());
     }

     @GetMapping("/{id}")
     public UserResponse get(@PathVariable Long id){
          UserResponse u = dbUser.get(id);
          if(u==null){
               throw new NoSuchElementException("User not exist:"+id);
          }
          return u;
     }

     @PostMapping
     public ResponseEntity<UserResponse> create(@RequestBody UserCreateRequest req){
          long id = idGen.incrementAndGet();
          UserResponse saved = new UserResponse();
          saved.setId(id);
          saved.setName(req.getName());
          saved.setAge(req.getAge());

          dbUser.put(id, saved);

          URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                  .path("/{id}").buildAndExpand(id).toUri();
          return ResponseEntity.created(location).body(saved);
     }

     @PutMapping("/{id}")
     public UserResponse update(@PathVariable Long id, @RequestBody UserCreateRequest req){
          UserResponse u = dbUser.get(id);
          if(u==null) throw new NoSuchElementException("User not exist:"+id);
          u.setName(req.getName());
          u.setAge(req.getAge());

          return u;
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@PathVariable Long id){
          dbUser.remove(id);
          return ResponseEntity.noContent().build();
     }
}
