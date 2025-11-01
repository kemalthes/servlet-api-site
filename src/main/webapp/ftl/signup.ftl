<#-- @ftlvariable name="signUpDto" type="dto.SignUpDto" -->
<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Регистрация</#macro>

<#macro content>
    <div class="row justify-content-center">
        <div class="col-lg-5 col-md-7">
            <div class="card shadow">
                <div class="card-body p-5">
                    <h2 class="text-center mb-4">Регистрация</h2>
                    
                    <#if errors?has_content>
                        <div class="alert alert-danger">
                            <#list errors as error>
                                <p class="mb-0">${error.message}</p>
                            </#list>
                        </div>
                    </#if>
                    
                    <form id="signUpForm" action="${contextPath}/sign-up" method="post" autocomplete="off">
                        <div class="mb-3">
                            <label for="email" class="form-label">Email:</label>
                            <input type="text" id="email" name="email" class="form-control" 
                                   value="<#if signUpDto?has_content>${signUpDto.email?html}</#if>"
                                   onblur="checkEmailAvailability()">
                            <div class="text-danger small" id="emailError"></div>
                            <div class="text-success small" id="emailAvailability"></div>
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
                        
                        <div class="mb-3">
                            <label for="name" class="form-label">Никнейм:</label>
                            <input type="text" id="name" name="name" class="form-control" 
                                   value="<#if signUpDto?has_content>${signUpDto.name?html}</#if>">
                            <div class="text-danger small" id="nameError"></div>
                        </div>
                        
                        <button type="submit" class="btn btn-primary w-100 mb-3">Зарегистрироваться</button>
                    </form>
                    
                    <div class="text-center">
                        <p class="mb-0">
                            Уже есть аккаунт? 
                            <a href="${contextPath}/sign-in" class="text-decoration-none">Войти</a>
                        </p>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="${contextPath}/js/validators.js"></script>
    <script src="${contextPath}/js/formValidation.js"></script>
    <script src="${contextPath}/js/sign_up.js"></script>
    <script>const contextPath = '${contextPath}';</script>
    <script src="${contextPath}/js/checkPassword.js"></script>
    <script src="${contextPath}/js/togglePassword.js"></script>
</#macro>