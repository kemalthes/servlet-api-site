let emailIsTaken = false;
function checkEmailAvailability() {
    const email = document.getElementById('email').value;
    if (email.trim() === '') return;
    fetch('${contextPath}/check-email?email=' + encodeURIComponent(email))
        .then(response => response.text())
        .then(text => {
            if (text === 'true') {
                const el = document.getElementById('emailAvailability');
                el.textContent = 'Этот email уже занят';
                el.style.color = 'red';
                emailIsTaken = true;
            } else if (text === 'false') {
                const el = document.getElementById('emailAvailability');
                el.textContent = 'Email свободен';
                el.style.color = 'green';
                emailIsTaken = false;
            }})
}
document.getElementById('signUpForm').addEventListener('submit', function(e) {
    if (emailIsTaken) {
        e.preventDefault();
    }
});