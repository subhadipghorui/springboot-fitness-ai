package com.fitness.gateway;

import com.fitness.gateway.user.RegisterRequest;
import com.fitness.gateway.user.UserService;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class KeycloakUserSyncFilter implements WebFilter {
    private final UserService userService;

    /**
     * Java Reactive programming
     *
     * Mono<Boolean> This simply means a Mono that emits a Boolean value.
     *
     * Mono<String> monoJust = Mono.just(getValue());
     * // getValue() is called immediately
     *
     * Mono.defer(() -> Mono.just(getValue()));
     * // getValue() is called only when someone subscribes
     * // kind of .then() in JS
     *
     * @param exchange - Represents the current HTTP request/response interaction. (exchange.getRequest(), exchange.getResponse())
     * @param chain - Used to continue the filter chain. You call chain.filter(exchange) to pass the request to the next filter in the chain (or to the controller/handler if no more filters exist) like next() in express.js
     * @return
     */


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String token = exchange.getRequest().getHeaders().getFirst("Authorization");
        String userId = exchange.getRequest().getHeaders().getFirst("X-User-ID");
        RegisterRequest registerRequest = getUserDetails(token);

        // If userId pass through header otherwise check body
        if (userId == null) {
            userId = registerRequest.getKeycloakId();
        }

        // userId and token exists
        if (userId != null && token != null) {
            String finalUserId = userId;
            return userService.validateUser(userId).flatMap(exist -> {
                // if user not exist in DB, create user
               if(!exist){
                   if (registerRequest != null) {
                       return userService.registerUser(registerRequest)
                               .then(Mono.empty());
                   } else {
                       return Mono.empty(); // empty aync signal
                   }
               } else{
                   log.info("User already exist, Skipping sync");
                   return Mono.empty();
               }
            }).then(Mono.defer(() -> {
                // Add userId to header by mutating pr modifying http request
                ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                        .header("X-User-ID", finalUserId)
                        .build();

                //  gateway (exchange) will forward req to chain
                return chain.filter(exchange.mutate().request(mutatedRequest).build());
            }));
        }
        return chain.filter(exchange);
    }

    private RegisterRequest getUserDetails(String token) {
        try {
            String tokenWithoutBearer = token.replace("Bearer ", "").trim();
            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);

            /**
             * JWT data
             * {
             *   "exp": 1759343344,
             *   "iat": 1759343044,
             *   "auth_time": 1759341821,
             *   "jti": "onrtrt:ad4288cd-3224-b63b-2d47-e40b438db8ce",
             *   "iss": "http://localhost:8181/realms/fitness-app",
             *   "aud": "account",
             *   "sub": "28c018d6-fe0e-4314-a9e7-8938922079de",
             *   "typ": "Bearer",
             *   "azp": "oauth2-pkce-client",
             *   "sid": "cc07f360-f7fe-2038-28f2-f6cb67b409a9",
             *   "acr": "1",
             *   "allowed-origins": [
             *     "http://localhost:5173"
             *   ],
             *   "realm_access": {
             *     "roles": [
             *       "offline_access",
             *       "uma_authorization",
             *       "default-roles-fitness-app"
             *     ]
             *   },
             *   "resource_access": {
             *     "account": {
             *       "roles": [
             *         "manage-account",
             *         "manage-account-links",
             *         "view-profile"
             *       ]
             *     }
             *   },
             *   "scope": "openid email profile",
             *   "email_verified": false,
             *   "name": "Subhadip Ghorui",
             *   "preferred_username": "user1",
             *   "given_name": "Subhadip",
             *   "family_name": "Ghorui",
             *   "email": "user1@gmail.com"
             * }
             */
            // Convert the data to object
            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

            RegisterRequest registerRequest = new RegisterRequest();
            registerRequest.setEmail(claims.getStringClaim("email"));
            registerRequest.setKeycloakId(claims.getStringClaim("sub"));
            registerRequest.setPassword("dummy@123123"); // password will rand pass on first time
            registerRequest.setFirstName(claims.getStringClaim("given_name"));
            registerRequest.setLastName(claims.getStringClaim("family_name"));
            return registerRequest;


        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
