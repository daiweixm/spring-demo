package com.example.demo.controller;

import com.example.demo.service.UserService;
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

  private final UserService userService;

  public HelloController(UserService userService){
    this.userService = userService;
  }

  @GetMapping("/hello2")
  public String hello2(@RequestParam(defaultValue = "Spring boot") String name){
    return userService.greet(name);
  }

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

/*
sudo docker run -d \
  --name mysql8 \
  --restart=always \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=P@ssword123! \
  -e TZ=Asia/Shanghai \
  -v /data/mysql/data:/var/lib/mysql \
  -v /data/mysql/conf:/etc/mysql/conf.d \
  -v /data/mysql/logs:/var/log/mysql \
  mysql:8.0
*/