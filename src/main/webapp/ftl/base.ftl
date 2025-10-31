<#-- @ftlvariable name="userRole" type="java.lang.String" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<!doctype html>
<html lang="ru">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="icon" href="https://res.cloudinary.com/dywvwfvku/image/upload/v1761681340/favicon_cmhlfy.png" type="image/png">
    <title><@title></@title></title>
</head>
<body class="d-flex flex-column min-vh-100">
<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
    <div class="container">
        <a class="navbar-brand fw-bold" href="${contextPath}">HistLet</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${contextPath}/">Главная</a>
                </li>
                <#if userRole?has_content && userRole == "moderator">
                    <li class="nav-item">
                        <a class="nav-link" href="${contextPath}/moderate">Модерация</a>
                    </li>
                </#if>
                <li class="nav-item">
                    <a class="nav-link" href="${contextPath}/add">Создать</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="${contextPath}/sign-up">Аккаунт</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<main class="flex-grow-1 py-4">
    <div class="container">
        <@content></@content>
    </div>
</main>

<footer class="bg-light py-4 mt-auto">
    <div class="container">
        <div class="row align-items-center">
            <div class="col-md-4">
                <h5 class="fw-bold">HistLet</h5>
            </div>
            <div class="col-md-4 d-flex flex-row justify-content-center align-items-center">
                <ul class="list-unstyled d-flex mb-0">
                    <li class="me-3"><a href="https://t.me/kemalthes" class="text-decoration-none text-muted">Telegram</a></li>
                    <li class="me-3"><a href="https://github.com/Kemalthes" class="text-decoration-none text-muted">Github</a></li>
                    <li><a href="https://gitlab.com/kemalthes" class="text-decoration-none text-muted">GitLab</a></li>
                </ul>
            </div>
            <div class="col-md-4 text-end">
                <p class="text-muted mb-0">© <span id="year"></span> HistLet, Inc.</p>
            </div>
        </div>
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        const el = document.getElementById('year');
        if (el) el.textContent = new Date().getFullYear().toString();
    });
</script>
</body>
</html>