function bindValidator(inputElement, errorElement, validatorFunction) {
    const checkFunction = function() {
        const result = validatorFunction(inputElement.value);
        errorElement.textContent = result.error;
        return result.isValid;
    };

    inputElement.addEventListener("input", checkFunction);

    return checkFunction;
}

function setupFormValidation(formElement, validators) {
    formElement.addEventListener("submit", function(event) {
        let isValid = true;

        validators.forEach(validator => {
            if (!validator()) {
                isValid = false;
            }
        });
        if (!isValid) {
            event.preventDefault();
        }
    });
}