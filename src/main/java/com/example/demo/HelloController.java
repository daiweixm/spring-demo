package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;

@RestController 
@RequestMapping("/api")
public class HelloController {

  @GetMapping("/hello")
  public String hello() {
    return "Hello World!";
  }

  @GetMapping
  public String index(){
    return "Hello Index!";
  }

  @GetMapping("/{id}")
  public String index(@PathVariable String id){
    return "Hello Index! " + id;
  }

  @GetMapping("/index2")
  public String index2(@RequestParam String name,@RequestParam Long id){
    return "Hello Index! " + name + " " + id;
  }

  @PostMapping("/save")
  public String save(@RequestBody Map<String,String> map){
    return "Hello Save! " + map;
  }
}
