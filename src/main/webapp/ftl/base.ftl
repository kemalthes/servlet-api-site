<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="${contextPath}/css/styles.css">
    <link rel="icon" href="https://res.cloudinary.com/dywvwfvku/image/upload/v1761681340/favicon_cmhlfy.png" type="image/png">
    <title><@title></@title></title>
    <@scripts></@scripts>
</head>

<body>
<header>
    <div>
        <a href="${contextPath}">HistLet</a>
        <ul>
            <li><a href="${contextPath}/">Home</a></li>
            <li><a href="#">Moderation</a></li>
            <li><a href="${contextPath}/add">Create</a></li>
            <li><a href="${contextPath}/sign-up" aria-label="Account"><span>Account</span></a></li>
        </ul>
    </div>
</header>

<main>
    <div>
        <@content></@content>
    </div>
</main>

<footer>
    <div>
        <div>
            <a href="${contextPath}">HistLet</a>
            <ul>
                <li><a href="https://t.me/kemalthes">Telegram</a></li>
                <li><a href="https://github.com/Kemalthes">Github</a></li>
                <li><a href="https://gitlab.com/kemalthes">GitLab</a></li>
            </ul>
            <span>© <span id="year"></span> HistLet, Inc.</span>
        </div>
    </div>
</footer>

<script>
    document.addEventListener('DOMContentLoaded', function () {
        const el = document.getElementById('year');
        if (el) el.textContent = new Date().getFullYear().toString();
    });
</script>
</body>
</html>