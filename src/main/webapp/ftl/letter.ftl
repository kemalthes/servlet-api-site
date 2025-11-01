<#-- Переменные: comments, contextPath, letter, currentUserUuid -->
<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro content>
    <#if letter?has_content>
        <div class="card mb-4">
            <div class="card-header bg-primary text-white">
                <small>ID: ${letter.id()?c!""}</small>
            </div>
            <div class="card-body">
                <h2 class="card-title">${letter.title()!""}</h2>
                <div class="row mb-3">
                    <div class="col-md-6">
                        <p class="mb-1">
                            <strong>Автор:</strong> 
                            <a href="${contextPath}/profile/${letter.userUuid()}" class="text-decoration-none">
                                ${letter.user()!""?html}
                            </a>
                        </p>
                        <p class="mb-1"><strong>Год:</strong> ${letter.year()!""}</p>
                    </div>
                    <div class="col-md-6">
                        <p class="mb-1">
                            <strong>От:</strong> 
                            <a href="${contextPath}/history-figure/${letter.senderId()}" class="text-decoration-none">
                                ${letter.sender()!""?html}
                            </a>
                        </p>
                        <p class="mb-1">
                            <strong>Кому:</strong> 
                            <a href="${contextPath}/history-figure/${letter.respondentId()}" class="text-decoration-none">
                                ${letter.respondent()!""?html}
                            </a>
                        </p>
                    </div>
                </div>
                <div class="border-top pt-3">
                    <p class="text-break">${letter.text()!""?html}</p>
                </div>
            </div>
        </div>
    </#if>
    <hr class="my-4">
    <#include "comment.ftl">
    <script>var letterId = ${letter.id()}</script>
    <script src="${contextPath}/js/filterComments.js"></script>
</#macro>