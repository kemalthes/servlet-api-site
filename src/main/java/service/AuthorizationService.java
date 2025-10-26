package service;

import dto.ErrorDto;
import dto.SignInDto;
import dto.SignUpDto;
import entity.User;
import enums.Role;
import repository.UserRepository;
import util.PasswordUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorizationService {

    private final ValidationService validationService;
    private final UserRepository userRepository;

    public AuthorizationService(ValidationService validationService, UserRepository userRepository) {
        this.validationService = validationService;
        this.userRepository = userRepository;
    }

    public List<ErrorDto> signUp(SignUpDto request) {
        List<ErrorDto> errors = new ArrayList<>();
        errors.addAll(validationService.validateEmail(request.getEmail()));
        errors.addAll(validationService.validateNickName(request.getName()));
        errors.addAll(validationService.validatePassword(request.getPassword()));
        if (!errors.isEmpty()) {
            return errors;
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            errors.add(new ErrorDto("email", "Такой email уже есть"));
            return errors;
        }
        userRepository.save(new User(
                request.getName(),
                request.getEmail(),
                PasswordUtil.encrypt(request.getPassword()),
                Role.USER));
        return errors;
    }

    public List<ErrorDto> signIn(SignInDto request) {
        List<ErrorDto> errors = new ArrayList<>();
        errors.addAll(validationService.validateEmail(request.getEmail()));
        errors.addAll(validationService.validatePassword(request.getPassword()));
        if (!errors.isEmpty()) {
            return errors;
        }
        Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
        if (optionalUser.isEmpty()) {
            errors.add(new ErrorDto("email", "Пользователь не найден"));
            return errors;
        }
        if (!PasswordUtil.encrypt(request.getPassword())
                .equals(optionalUser.get().getPassword())) {
            errors.add(new ErrorDto("password", "Неверный пароль"));
            return errors;
        }
        return errors;
    }
}
