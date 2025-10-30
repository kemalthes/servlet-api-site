<#-- @ftlvariable name="signUpDto" type="dto.SignUpDto" -->
<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Регистрация</#macro>

<#macro scripts>
</#macro>

<#macro content>
    <h1>Sign Up page</h1>

    <#if errors?has_content>
        <#list errors as error>
            <h2>${error.message}</h2>
        </#list>
    </#if>
    <form id="signUpForm" action="${contextPath}/sign-up" method="post" autocomplete="off">
        Email:
        <label for="email"></label><input type="text" id="email" name="email" value="<#if signUpDto?has_content>${signUpDto.email}</#if>" onblur="checkEmailAvailability()">
        <div class="error" id="emailError" style="color: red;"></div>
        <div id="emailAvailability" style="color: green;"></div>
        <br>

        Password:
        <label for="password"></label><input type="password" id="password" name="password">
        <div class="error" id="passwordError" style="color: red;"></div>
        <button type="button" onclick="togglePassword()" >Показать</button>
        <br>

        Nickname:
        <label for="name"></label><input type="text" id="name" name="name" value="<#if signUpDto?has_content>${signUpDto.name}</#if>">
        <div class="error" id="nameError" style="color: red;"></div>
        <br>

        <input type="submit" value="Sign up!">
    </form>
    <p>
        Already have an account?
        <a href="${contextPath}/sign-in">Sign in</a>
    </p>
    <script src="${contextPath}/js/validators.js"></script>
    <script src="${contextPath}/js/formValidation.js"></script>
    <script src="${contextPath}/js/sign_up.js"></script>
    <script>const contextPath = '${contextPath}';</script>
    <script src="${contextPath}/js/checkPassword.js"></script>
    <script src="${contextPath}/js/togglePassword.js"></script>
</#macro>



