<#-- @ftlvariable name="signInDto" type="dto.SignInDto" -->
<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Вход</#macro>

<#macro scripts></#macro>

<#macro content>
    <h1>Sign In page</h1>
    <#if errors?has_content>
        <#list errors as error>
            <h2>${error.message}</h2>
        </#list>
    </#if>
    <form id="signInForm" action="${contextPath}/sign-in" method="post" autocomplete="off">
        Email:
        <label for="email"></label><input type="text" id="email" name="email" value="<#if signInDto?has_content>${signInDto.email}</#if>">
        <div class="error" id="emailError" style="color: red;"></div>
        <br>
        Password:
        <label for="password"></label><input type="password" id="password" name="password">
        <button type="button" onclick="togglePassword()">Показать</button>
        <div class="error" id="passwordError" style="color: red;"></div>
        <br>
        <input type="submit" value="Sign in!">
    </form>
    <p>
        Нету аккаунта?
        <a href="${contextPath}/sign-up">Sign up</a>
    </p>
    <script src="${contextPath}/js/validators.js"></script>
    <script src="${contextPath}/js/formValidation.js"></script>
    <script src="${contextPath}/js/sign_in.js"></script>
    <script src="${contextPath}/js/togglePassword.js"></script>
</#macro>


