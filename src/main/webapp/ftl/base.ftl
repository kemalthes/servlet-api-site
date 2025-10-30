<#-- @ftlvariable name="userRole" type="java.lang.String" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style><#include "/css-static/st1yles.css"></style>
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
            <#if userRole?has_content && userRole = "moderator">
                <li><a href="${contextPath}/moderate">Moderation</a></li>
            </#if>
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
            <a href="${contextPath}/">HistLet</a>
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