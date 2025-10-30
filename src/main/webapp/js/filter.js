function setupLetterList(options) {
    let currentPage = 1;
    let isLoading = false;
    let noMoreLetters = false;
    const lettersContainer = document.querySelector(options.containerSelector);
    const filterForm = document.querySelector(options.formSelector);
    function loadLetters(page, append = false) {
        if (isLoading || noMoreLetters) {
            console.log('Loading cancelled: isLoading =', isLoading, ', noMoreLetters =', noMoreLetters);
            return;
        }
        isLoading = true;
        const formData = new FormData(filterForm);
        formData.append('page', page);
        const params = new URLSearchParams();
        for (const pair of formData) {
            params.append(pair[0], pair[1]);
        }
        fetch(options.fetchUrl, {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: params.toString()
        })
            .then(response => response.text())
            .then(html => {
                if (!html.trim()) {
                    noMoreLetters = true;
                    if (!append && page === 1) {
                        lettersContainer.innerHTML = `<div><p>Письма отсутствуют</p><p>Скоро добавятся новые письма!</p></div>`;
                    }
                } else {
                    if (append) {
                        lettersContainer.insertAdjacentHTML('beforeend', html);
                    } else {
                        lettersContainer.innerHTML = html;
                    }
                    currentPage = page;
                }
                isLoading = false;
            })
            .catch(() => {
                isLoading = false;
            });
    }
    filterForm.addEventListener('submit', function(e) {
        e.preventDefault();
        noMoreLetters = false;
        currentPage = 1;
        loadLetters(currentPage, false);
    });
    document.addEventListener('DOMContentLoaded', () => {
        window.addEventListener('scroll', () => {
            if (noMoreLetters || isLoading) return;
            if ((window.innerHeight + window.scrollY) >= (document.body.offsetHeight - 200)) {
                loadLetters(currentPage + 1, true);
            }
        });
    });
    loadLetters(currentPage, false);
}
