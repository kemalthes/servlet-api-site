const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");
const nameInput = document.getElementById("name");
const emailError = document.getElementById("emailError");
const passwordError = document.getElementById("passwordError");
const nameError = document.getElementById("nameError");

const checkEmail = bindValidator(emailInput, emailError, validateEmail);
const checkPassword = bindValidator(passwordInput, passwordError, validatePassword);
const checkName = bindValidator(nameInput, nameError, validateName);

const signUpForm = document.getElementById("signUpForm");
setupFormValidation(signUpForm, [checkEmail, checkPassword, checkName]);