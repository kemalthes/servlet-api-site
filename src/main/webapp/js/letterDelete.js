document.addEventListener('click', function(e) {
    if (e.target.matches('.deleteLetterBtn')) {
        const letterId = e.target.getAttribute('data-letter-id');
        if (!confirm('Вы уверены, что хотите удалить это письмо?')) return;
        fetch(contextPath + '/ajax-letter-delete', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ id: letterId }).toString()
        })
            .then(response => {
                if (!response.ok) throw new Error('Ошибка при удалении письма');
                window.location.href = contextPath + '/moderate';
            })
            .catch(error => alert(error.message));
    }
});