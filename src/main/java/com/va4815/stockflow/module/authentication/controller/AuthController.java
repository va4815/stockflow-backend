package com.va4815.stockflow.module.authentication.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/auth")
public class AuthController {

    @PostMapping("/register")
    public void register() {

    }

    @PostMapping("/login")
    public void login() {

    }


}
