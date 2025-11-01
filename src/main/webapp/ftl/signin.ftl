<#-- @ftlvariable name="signInDto" type="dto.SignInDto" -->
<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Вход</#macro>

<#macro content>
    <div class="row justify-content-center">
        <div class="col-lg-5 col-md-7">
            <div class="card shadow">
                <div class="card-body p-5">
                    <h2 class="text-center mb-4">Вход в систему</h2>
                    
                    <#if errors?has_content>
                        <div class="alert alert-danger">
                            <#list errors as error>
                                <p class="mb-0">${error.message}</p>
                            </#list>
                        </div>
                    </#if>
                    
                    <form id="signInForm" action="${contextPath}/sign-in" method="post" autocomplete="off">
                        <div class="mb-3">
                            <label for="email" class="form-label">Email:</label>
                            <input type="text" id="email" name="email" class="form-control" 
                                   value="<#if signInDto?has_content>${signInDto.email?html}</#if>">
                            <div class="text-danger small" id="emailError"></div>
                        </div>
                        
                        <div class="mb-3">
                            <label for="password" class="form-label">Пароль:</label>
                            <div class="input-group">
                                <input type="password" id="password" name="password" class="form-control">
                                <button class="btn btn-outline-secondary" type="button" onclick="togglePassword()">
                                    Показать
                                </button>
                            </div>
                            <div class="text-danger small" id="passwordError"></div>
                        </div>
                        
                        <button type="submit" class="btn btn-primary w-100 mb-3">Войти</button>
                    </form>
                    
                    <div class="text-center">
                        <p class="mb-0">
                            Нет аккаунта? 
                            <a href="${contextPath}/sign-up" class="text-decoration-none">Зарегистрироваться</a>
                        </p>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="${contextPath}/js/validators.js"></script>
    <script src="${contextPath}/js/formValidation.js"></script>
    <script src="${contextPath}/js/sign_in.js"></script>
    <script src="${contextPath}/js/togglePassword.js"></script>
</#macro>