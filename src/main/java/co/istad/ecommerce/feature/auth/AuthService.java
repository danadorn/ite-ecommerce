package co.istad.ecommerce.feature.auth;

import co.istad.ecommerce.feature.auth.dto.RegisterRequest;
import co.istad.ecommerce.feature.auth.dto.RegisterResponse;


public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}

