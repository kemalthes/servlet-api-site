function togglePassword() {
    const toggleButton = document.getElementById('password');
    const toggleProfileOld = document.getElementById('oldPassword');
    const toggleProfileNew = document.getElementById('newPassword');
    if (toggleButton) {
        toggleButton.type = (toggleButton.type === 'password') ? 'text' : 'password';
    }
    if (toggleProfileOld && toggleProfileNew) {
        const show = toggleProfileOld.type === 'password';
        toggleProfileOld.type = show ? 'text' : 'password';
        toggleProfileNew.type = show ? 'text' : 'password';
    }
}