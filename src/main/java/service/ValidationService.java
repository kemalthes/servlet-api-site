package service;

import dto.ErrorDto;

import java.util.ArrayList;
import java.util.List;

public class ValidationService {

    public List<ErrorDto> validateNickName(String nickname) {
        List<ErrorDto> res = new ArrayList<>();
        if (nickname == null || nickname.isBlank()) {
            res.add(new ErrorDto("nickname","Имя пустое"));
        }
        return res;
    }

    public List<ErrorDto> validatePassword(String password) {
        List<ErrorDto> res = new ArrayList<>();
        if (password == null || password.isBlank()) {
            res.add(new ErrorDto("password", "Пароль пуст"));
        } else {
            if (password.length() < 6) {
                res.add(new ErrorDto("password", "Пароль короткий"));
            }
            if (!password.matches("^(?=.*?[A-ZА-ЯЁ])(?=.*?[a-zа-яё])(?=.*?[0-9]).*$")) {
                res.add(new ErrorDto("password", "Неверный формат пароля"));
            }
        }
        return res;
    }

    public List<ErrorDto> validateEmail(String email) {
        List<ErrorDto> errors = new ArrayList<>();
        if(email == null || email.isBlank()) {
            errors.add(new ErrorDto("email", "Почта пустая"));
        } else {
            if(email.length() < 5) {
                errors.add(new ErrorDto("email", "Почта слишком короткая"));
            }
            if(!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                errors.add(new ErrorDto("email", "Неверный формат почты"));
            }
        }
        return errors;
    }
}
