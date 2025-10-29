document.querySelector('form').addEventListener('submit', function(e) {
    const yearInput = document.getElementById('year').value.trim();
    if (!/^\d{1,4}$/.test(yearInput)) {
        alert('Пожалуйста, введите корректный год');
        e.preventDefault();
    }
    localStorage.removeItem('savedText');
});
const textArea = document.getElementById('text');
const title = document.getElementById('title');
textArea.addEventListener('input', function() {
    localStorage.setItem('savedText', textArea.value);
});
title.addEventListener('input', function () {
    localStorage.setItem('savedTitle', title.value)
});
window.addEventListener('DOMContentLoaded', function() {
    const saved = localStorage.getItem('savedText');
    const savedTitle = localStorage.getItem('savedTitle');
    if (saved !== null) {
        textArea.value = saved;
    }
    if (savedTitle !== null) {
        title.value = savedTitle;
    }
});