<#-- @ftlvariable name="message" type="java.lang.String" -->
<#-- @ftlvariable name="statusCode" type="java.lang.String" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Ошибка</#macro>

<#macro content>
    <div class="row justify-content-center">
        <div class="col-lg-6">
            <div class="card border-danger">
                <div class="card-body text-center py-5">
                    <h1 class="display-1 text-danger">${statusCode}</h1>
                    <h2 class="mb-4">Что-то пошло не так...</h2>
                    <#if message?has_content>
                        <p class="lead text-muted">${message}</p>
                    </#if>
                    <a href="${contextPath}/" class="btn btn-primary mt-3">Вернуться на главную</a>
                </div>
            </div>
        </div>
    </div>
</#macro>