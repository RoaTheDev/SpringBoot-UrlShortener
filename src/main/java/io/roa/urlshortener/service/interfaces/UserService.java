package io.roa.urlshortener.service.interfaces;

import io.roa.urlshortener.DTO.request.UserLoginRequest;
import io.roa.urlshortener.DTO.request.UserRegisterRequest;
import io.roa.urlshortener.DTO.response.LoginResponse;

public interface UserService {

    void register(UserRegisterRequest request);

    public LoginResponse login(UserLoginRequest request);
}
