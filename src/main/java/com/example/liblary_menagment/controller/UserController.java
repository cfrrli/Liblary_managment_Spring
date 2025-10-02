package com.example.liblary_menagment.controller;

import com.example.liblary_menagment.dto.UserDto;
import com.example.liblary_menagment.dto.UserDtoIU;
import com.example.liblary_menagment.validation.OnCreate;
import com.example.liblary_menagment.validation.OnUptade;
import com.example.liblary_menagment.service.UserService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
@Validated
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<UserDto> getAll()  {
       return userService.getAll();

    }

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Long id) {
      return userService.getById(id);

    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public void addUser(@RequestBody @Validated(OnCreate.class) UserDtoIU dtoIU)  {
        userService.addUser(dtoIU);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void uptadeUser(@RequestBody @Validated(OnUptade.class) UserDtoIU dtoIU, @PathVariable Long id)  {
      userService.uptadeUser(dtoIU,id);

    }

    @PostMapping("/register")
    @PermitAll
    public UserDto register(@RequestBody @Validated(OnCreate.class) UserDtoIU dtoIU)  {
        return userService.register(dtoIU);
    }

    @PutMapping("/admin/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDto makeAdmin(@PathVariable Long id) {
        return userService.makeAdmin(id);
    }






}
