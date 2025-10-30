document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('commentForm');

    if (form) {
        form.addEventListener('submit', function(e) {
            e.preventDefault();

            const formData = new FormData(this);
            fetch(contextPath + '/comments/add', {
                method: 'POST',
                body: new URLSearchParams(formData)
            })
                .then(response => {
                    if (!response.ok) throw new Error('Ошибка при добавлении комментария');
                    return response.text();
                })
                .then(html => {
                    document.getElementById('commentsList').insertAdjacentHTML('beforeend', html);
                    this.reset();
                })
                .catch(err => alert(err.message));
        });
    }

    document.addEventListener('click', function(event) {
        if (event.target.classList.contains('deleteCommentBtn')) {
            const commentId = event.target.getAttribute('data-comment-id');
            if (!commentId) return;

            fetch(contextPath + '/comments/delete', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: new URLSearchParams({ id: commentId })
            })
                .then(response => {
                    if (!response.ok) throw new Error('Ошибка при удалении комментария');
                    document.getElementById('comment-' + commentId).remove();
                })
                .catch(err => alert(err.message));
        }
    });
});
