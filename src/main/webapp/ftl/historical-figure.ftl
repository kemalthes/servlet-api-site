<#macro content>
    <#if user?has_content>
        <p>${user.name}</p>
        <br>
        <p>${user.email}</p>
        <br>
        <img src="${user.avatarUrl}" alt="" width="300" height="200">
        <br>
</#macro>