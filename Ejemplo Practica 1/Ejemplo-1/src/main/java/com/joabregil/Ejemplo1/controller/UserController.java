package com.joabregil.Ejemplo1.controller;


import com.joabregil.Ejemplo1.model.User;
import com.joabregil.Ejemplo1.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getALLUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id){
        return userService.getUserById(id);
    }

    @PostMapping
    public String createUser(@RequestBody User user){
        User result = userService.saveUser(user);
        if ("EXISTE".equals(result.getFirstName())) {
            return "Estos datos ya fueron ingresados : nombre completo ya registrado ";
        }
        if ("EXISTE".equals(result.getEmail())) {
            return "Estos datos ya fueron ingresados: Correo electronico";
        }
        return "Usuario agregado exitosamente";
    }

    @PutMapping("/{id}")
    public String updateUser(@PathVariable Integer id, @RequestBody User user){
        User result = userService.updateUser(id, user);
        if (result == null) {
            return "No se encontro el usuario con esa ID";
        }
        return "Actualización exitosa";
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);

    }
}