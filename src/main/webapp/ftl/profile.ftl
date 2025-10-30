<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="isOwnProfile" type="java.lang.String" -->
<#-- @ftlvariable name="user" type="dto.UserViewDto" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Профиль</#macro>

<#macro scripts></#macro>

<#macro content>
    <#if user?has_content>
        <p>${user.name}</p>
        <br>
        <p>${user.email}</p>
        <br>
        <img src="${user.avatarUrl}" alt="" width="300" height="200">
        <br>
        <#if isOwnProfile=true>
            <form id="profileForm" action="${contextPath}/profile/edit/${user.uuid}" method="post" autocomplete="off">
                Nickname:
                <label for="name"></label><input type="text" id="name" name="name">
                <div class="error" id="nameError" style="color: red;"></div>
                <br>
                <input type="submit" value="Update Profile!">
            </form>

            <#if errors?has_content>
                <#list errors as error>
                    <h2>${error.message}</h2>
                </#list>
            </#if>
            <form id="profileForm2" action="${contextPath}/profile/edit/${user.uuid}" method="post" autocomplete="off">
                OldPassword:
                <label for="oldPassword"></label><input type="password" id="oldPassword" name="oldPassword">
                <div class="error" id="oldPasswordError" style="color: red;"></div>
                <br>
                NewPassword:
                <label for="newPassword"></label>
                <input type="password" id="newPassword" name="newPassword">
                <div class="error" id="newPasswordError" style="color: red;"></div>
                <br>
                <button type="button" onclick="togglePassword()">Показать</button>
                <input type="submit" value="Поменять!">
            </form>
            <form method="post" action="${contextPath}/profile/upload/${user.uuid}" enctype="multipart/form-data">
                <h1>ЗАГРУЗИ ФАЙЛ</h1><br>
                <label>
                    <input type="file" name="file"/>
                </label>
                <input type="submit" value="Загрузить">
            </form>
            <form method="post" action="${contextPath}/profile/upload-delete/${user.uuid}">
                <input type="submit" value="Удалить фото">
            </form>
            <form id="resetForm" method="post" action="${contextPath}/profile/reset/${user.uuid}">
                <input type="submit" value="Выйти с аккаунта">
            </form>
            <form id="deleteForm" method="post" action="${contextPath}/profile/delete/${user.uuid}">
                <input type="submit" value="Удалить аккаунт">
            </form>
        </#if>
        <script src="${contextPath}/js/validators.js"></script>
        <script src="${contextPath}/js/formValidation.js"></script>
        <script src="${contextPath}/js/profile.js"></script>
        <script src="${contextPath}/js/alerts.js"></script>
        <script src="${contextPath}/js/togglePassword.js"></script>
    </#if>
</#macro>