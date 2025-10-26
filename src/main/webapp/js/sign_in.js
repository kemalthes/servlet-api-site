const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");
const emailError = document.getElementById("emailError");
const passwordError = document.getElementById("passwordError");
const checkEmail = bindValidator(emailInput, emailError, validateEmail);
const checkPassword = bindValidator(passwordInput, passwordError, validatePassword);
const signUpForm = document.getElementById("signUpForm");
setupFormValidation(signUpForm, [checkEmail, checkPassword]);