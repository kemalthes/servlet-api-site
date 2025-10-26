function validateEmail(email) {
    if (email === "") {
        return { isValid: false, error: "Почта пустая" };
    }
    if (email.length < 5) {
        return { isValid: false, error: "Почта слишком короткая" };
    }
    if (!email.match(/\S+@\S+\.\S+/)) {
        return { isValid: false, error: "Неверный формат почты" };
    }
    return { isValid: true, error: "" };
}

function validatePassword(password) {
    if (password === "") {
        return { isValid: false, error: "Пароль пуст" };
    }
    if (password.length < 6) {
        return { isValid: false, error: "Пароль короткий" };
    }
    if (!password.match(/(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9]).*/)) {
        return { isValid: false, error: "Неверный формат пароля" };
    }
    return { isValid: true, error: "" };
}

function validateName(name) {
    if (name === "" || name.trim() === "") {
        return { isValid: false, error: "Имя пустое" };
    }
    return { isValid: true, error: "" };
}