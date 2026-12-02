
package co.za.portfolio.service;

import co.za.portfolio.domain.Users;
import co.za.portfolio.domain.UsersRoles;
import co.za.portfolio.dto.user.CreateUserRequest;
import co.za.portfolio.dto.user.UpdateUserRequest;
import co.za.portfolio.dto.user.UserResponse;
import co.za.portfolio.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    // CREATE USER
    public UserResponse createUser(CreateUserRequest request) {

        if (usersRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "User with email " + request.getEmail() + " already exists"
            );
        }

        Users user = new Users();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setUserRoles(request.getUserRoles());

        Users savedUser = usersRepository.save(user);

        return mapToResponse(savedUser);
    }

    // LOGIN USER
    public UserResponse login(String email, String password) {

        Users user = usersRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid email or password"
                        ));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException(
                    "Invalid email or password"
            );
        }

        return mapToResponse(user);
    }

    // UPDATE USER
    public UserResponse updateUser(UUID userID, UpdateUserRequest request) {

        Users user = usersRepository.findById(userID)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User with ID " + userID + " not found"
                        ));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        if (request.getPassword() != null &&
                !request.getPassword().isBlank()) {

            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        user.setUserRoles(request.getUserRoles());

        Users updatedUser = usersRepository.save(user);

        return mapToResponse(updatedUser);
    }

    // GET USER BY ID
    public UserResponse getUserById(UUID userID) {

        Users user = usersRepository.findById(userID)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User with ID " + userID + " not found"
                        ));

        return mapToResponse(user);
    }

    // GET ALL USERS
    public List<UserResponse> getAllUsers() {

        return usersRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET USERS BY ROLE
    public List<UserResponse> getUsersByRole(UsersRoles userRoles) {

        return usersRepository.findByUserRoles(userRoles)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET USER BY EMAIL
    public UserResponse getUserByEmail(String email) {

        Users user = usersRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User with email " + email + " not found"
                        ));

        return mapToResponse(user);
    }

    // MAP USERS ENTITY TO RESPONSE DTO
    private UserResponse mapToResponse(Users user) {

        return new UserResponse(
                user.getUserID(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getUserRoles()
        );
    }
}