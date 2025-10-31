let currentPage = 1;
let isLoading = false;
let noMoreComments = false;
const commentsContainer = document.querySelector('#commentsList');
function loadComments(page, append = false) {
    if (isLoading || noMoreComments) {
        return;
    }
    isLoading = true;
    const formData = new FormData();
    formData.append('page', page);
    formData.append('letterId', letterId);
    const params = new URLSearchParams();
    for (const pair of formData) {
        params.append(pair[0], pair[1]);
    }
    fetch(contextPath + '/ajax-comments', {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: params.toString()
    })
        .then(response => response.text())
        .then(html => {
            if (!html.trim()) {
                noMoreComments = true;
            } else {
                if (append) {
                    commentsContainer.insertAdjacentHTML('beforeend', html);
                } else {
                    commentsContainer.innerHTML = html;
                }
                currentPage = page;
            }
            isLoading = false;
        })
}

document.addEventListener('DOMContentLoaded', () => {
    window.addEventListener('scroll', () => {
        if (noMoreComments || isLoading) return;
        if ((window.innerHeight + window.scrollY) >= (document.body.offsetHeight - 200)) {
            loadComments(currentPage + 1, true);
        }
    });
    loadComments(currentPage, false);
});
loadComments(currentPage, false);