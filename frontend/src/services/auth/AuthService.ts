import api from "../../api/axios";

import type { LoginRequest } from "../../types/auth/LoginRequest";
import type { LoginResponse } from "../../types/auth/LoginResponse";

class AuthService {

    login(request: LoginRequest) {

        return api.post<LoginResponse>(
            "/auth/login",
            request
        );

    }

}

export default new AuthService();