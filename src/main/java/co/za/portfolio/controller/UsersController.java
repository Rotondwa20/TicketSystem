
package co.za.portfolio.controller;

import co.za.portfolio.domain.UsersRoles;
import co.za.portfolio.dto.user.CreateUserRequest;
import co.za.portfolio.dto.user.LoginRequest;
import co.za.portfolio.dto.user.UpdateUserRequest;
import co.za.portfolio.dto.user.UserResponse;
import co.za.portfolio.service.UsersService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    // CREATE USER
    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @RequestBody CreateUserRequest request) {

        UserResponse response = usersService.createUser(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @RequestBody LoginRequest request) {

        UserResponse response = usersService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(response);
    }

    // UPDATE USER
    @PutMapping("/{userID}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable UUID userID,
            @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(
                usersService.updateUser(userID, request)
        );
    }

    // GET USER BY ID
    @GetMapping("/{userID}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable UUID userID) {

        return ResponseEntity.ok(
                usersService.getUserById(userID)
        );
    }

    // GET ALL USERS
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(
                usersService.getAllUsers()
        );
    }

    // GET USERS BY ROLE
    @GetMapping("/role/{userRoles}")
    public ResponseEntity<List<UserResponse>> getUsersByRole(
            @PathVariable UsersRoles userRoles) {

        return ResponseEntity.ok(
                usersService.getUsersByRole(userRoles)
        );
    }

    // GET USER BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                usersService.getUserByEmail(email)
        );
    }
}