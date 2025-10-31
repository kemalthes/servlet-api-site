package service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import dto.ErrorDto;
import dto.UserViewDto;
import entity.User;
import repository.UserRepository;
import util.PasswordUtil;

import javax.servlet.http.Part;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class UserService {

    private UserRepository userRepository;
    private ValidationService validationService;
    private Cloudinary cloudinary;

    public UserService(UserRepository userRepository, ValidationService validationService, Cloudinary cloudinary) {
        this.userRepository = userRepository;
        this.validationService = validationService;
        this.cloudinary = cloudinary;
    }

    public void saveImage(String uuid, Part part) throws IOException {
        int available = part.getInputStream().available();
        byte[] bytes = new byte[available];
        part.getInputStream().read(bytes);
        cloudinary.uploader().upload(bytes, new HashMap<>());
        Map uploadResult = cloudinary.uploader().upload(bytes, ObjectUtils.asMap(
                "public_id", uuid,
                "overwrite", true
        ));
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setAvatarUrl((String) uploadResult.get("secure_url"));
            userRepository.update(user);
        }
    }

    public boolean deletePhoto(String uuid) {
        String DEFAULT = "https://res.cloudinary.com/dywvwfvku/image/upload/v1761394886/speaker-placeholder_h3nh2t.png";
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setAvatarUrl(DEFAULT);
            return userRepository.update(user);
        }
        return false;
    }

    public Optional<UserViewDto> findUserByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            return Optional.of(new UserViewDto(
                    user.getUuid(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole(),
                    user.getAvatarUrl()
            ));
        }
        return Optional.empty();
    }

    public boolean deleteUser(String uuid) {
        return userRepository.deleteById(uuid);
    }

        public Optional<UserViewDto> findUserById(String uuid) {
            Optional<User> optionalUser = userRepository.findByUuid(uuid);
            if (optionalUser.isPresent()) {
                User user = optionalUser.get();
                return Optional.of(new UserViewDto(
                        user.getUuid(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole(),
                        user.getAvatarUrl()
                ));
            }
            return Optional.empty();
    }

    public List<ErrorDto> updateName(String uuid, String name) {
        List<ErrorDto> errors = new ArrayList<>(validationService.validateNickName(name));
        if (!errors.isEmpty()) {
            return errors;
        }
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setName(name);
            userRepository.update(user);
            return errors;
        }
        return errors;
    }

    public List<ErrorDto> changePassword(String uuid, String oldPassword, String newPassword) {
        List<ErrorDto> errors = new ArrayList<>();
        errors.addAll(validationService.validatePassword(oldPassword));
        errors.addAll(validationService.validatePassword(newPassword));
        Optional<User> optionalUser = userRepository.findByUuid(uuid);
        if (optionalUser.isEmpty()) {
            errors.add(new ErrorDto("email", "Пользователь не найден"));
            return errors;
        }
        if (!PasswordUtil.encrypt(oldPassword).equals(optionalUser.get().getPassword())) {
            errors.add(new ErrorDto("password", "Неверный пароль"));
            return errors;
        }
        User user = optionalUser.get();
        user.setPassword(PasswordUtil.encrypt(newPassword));
        userRepository.update(user);
        return errors;
    }
}
