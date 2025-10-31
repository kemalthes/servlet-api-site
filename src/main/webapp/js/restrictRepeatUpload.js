document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('avatarUploadForm');
    const uploadBtn = document.getElementById('uploadBtn');
    const fileInput = document.getElementById('file');
    let isSubmitting = false;
    form.addEventListener('submit', function(event) {
        if (isSubmitting) {
            event.preventDefault();
            return;
        }
        if (fileInput.files.length === 0) {
            event.preventDefault();
            alert('Пожалуйста, выберите файл для загрузки.');
            return;
        }
        isSubmitting = true;
        uploadBtn.disabled = true;
    });
});