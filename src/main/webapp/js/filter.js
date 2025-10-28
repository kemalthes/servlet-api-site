
document.getElementById('filterForm').addEventListener('submit', function(e) {
    e.preventDefault()
    const formData = new FormData(this);
    const params = new URLSearchParams();
    for (const pair of formData) {
        params.append(pair[0], pair[1]);
    }
    fetch(`${contextPath}/ajax-filter`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: params.toString()
    })
        .then(response => response.text())
        .then(html => {
            document.getElementById('lettersContainer').innerHTML = html;
        });
});