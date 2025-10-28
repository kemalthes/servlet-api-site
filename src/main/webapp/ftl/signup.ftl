<#include "base.ftl">

<#macro title>HistLet</#macro>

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
        <input type="text" id="email" name="email">
        <div class="error" id="emailError" style="color: red;"></div>
        <br>

        Password:
        <input type="password" id="password" name="password">
        <div class="error" id="passwordError" style="color: red;"></div>
        <br>

        Nickname:
        <input type="text" id="name" name="name">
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
</#macro>



