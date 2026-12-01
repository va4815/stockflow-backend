package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.module.authentication.dto.request.LoginRequest;
import com.va4815.stockflow.module.authentication.dto.response.AuthTokenResponse;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    public AuthTokenResponse login(LoginRequest request) {
        // TODO: implement user login API
        return new AuthTokenResponse();
    }

}
