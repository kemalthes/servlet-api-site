const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");
const nameInput = document.getElementById("name");
const emailError = document.getElementById("emailError");
const passwordError = document.getElementById("passwordError");
const nameError = document.getElementById("nameError");
function checkEmail() {
    const email = emailInput.value;
    emailError.textContent = "";
    if (email === "") {
        emailError.textContent = "Почта пустая";
        return false;
    }
    if (email.length < 5) {
        emailError.textContent = "Почта слишком короткая";
        return false;
    }
    if (!email.match(/\S+@\S+\.\S+/)) {
        emailError.textContent = "Неверный формат почты";
        return false;
    }
    return true;
}
function checkPassword() {
    const password = passwordInput.value;
    passwordError.textContent = "";
    if (password === "") {
        passwordError.textContent = "Пароль пуст";
        return false;
    }
    if (password.length < 6) {
        passwordError.textContent = "Пароль короткий";
        return false;
    }
    if (!password.match(/(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9]).*/)) {
        passwordError.textContent = "Неверный формат пароля";
        return false;
    }
    return true;
}
function checkName() {
    const name = nameInput.value;
    nameError.textContent = "";
    if (name === "" || name.trim() === "") {
        nameError.textContent = "Имя пустое";
        return false;
    }
    return true;
}
emailInput.addEventListener("input", checkEmail);
passwordInput.addEventListener("input", checkPassword);
nameInput.addEventListener("input", checkName);
document.getElementById("signUpForm")
    .addEventListener("submit", function(event) {
    if (!checkEmail() || !checkPassword() || !checkName()) {
        event.preventDefault();
    }
});