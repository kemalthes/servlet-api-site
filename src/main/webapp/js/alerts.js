document.getElementById('deleteForm').addEventListener('submit', function(event) {
    if (!confirm('Вы уверены, что хотите удалить аккаунт?')) {
        event.preventDefault();
    }
});
document.getElementById('resetForm').addEventListener('submit', function(event) {
    if (!confirm('Вы уверены, что хотите выйти с аккаунта?')) {
        event.preventDefault();
    }
});