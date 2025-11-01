<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="historyFigure" type="entity.HistoryFigure" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro content>
    <#if historyFigure?has_content>
        <div class="row mb-4">
            <div class="col-lg-4 mb-3">
                <div class="card">
                    <img src="${historyFigure.avatarUrl}" class="card-img-top" alt="${historyFigure.name}" style="height: 300px; object-fit: cover;">
                    <div class="card-body">
                        <h3 class="card-title">${historyFigure.name?html}</h3>
                        <p class="card-text text-muted">${historyFigure.born} - ${historyFigure.died}</p>
                    </div>
                </div>
            </div>
            <div class="col-lg-8">
                <div class="card h-100">
                    <div class="card-header">
                        <h4 class="mb-0">О личности</h4>
                    </div>
                    <div class="card-body">
                        <p class="card-text">${historyFigure.description?html}</p>
                    </div>
                </div>
            </div>
        </div>
        
        <h2 class="mb-4">Письма</h2>
        <div class="row g-4">
            <#list letters as letter>
                <div class="col-md-4">
                    <div class="card h-100">
                        <div class="card-body d-flex flex-column">
                            <h5 class="card-title">
                                ${letter.title()?html}
                                <span class="text-muted">(${(letter.year()!'—')?html})</span>
                            </h5>
                            <p class="card-text small mb-1">
                                <strong>От:</strong> 
                                <a href="${contextPath}/history-figure/${letter.senderId()}" class="text-decoration-none">
                                    ${(letter.sender()!'—')?html}
                                </a>
                            </p>
                            <p class="card-text small mb-1">
                                <strong>Кому:</strong> 
                                <a href="${contextPath}/history-figure/${letter.respondentId()}" class="text-decoration-none">
                                    ${(letter.respondent()!'—')?html}
                                </a>
                            </p>
                            <p class="card-text small mb-2">
                                <strong>Добавил:</strong> 
                                <a href="${contextPath}/profile/${letter.userUuid()}" class="text-decoration-none">
                                    ${(letter.user()!'—')?html}
                                </a>
                            </p>
                            
                            <#assign text = (letter.text()!'')?string />
                            <#if text?length gt 120>
                                <#assign shortText = text?substring(0, 120) + '…' />
                            <#else>
                                <#assign shortText = text />
                            </#if>
                            <p class="card-text flex-grow-1">${shortText?html}</p>
                            
                            <a href="${contextPath}/letters/${letter.id()?c}" class="btn btn-outline-primary mt-auto">Открыть</a>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
    </#if>
</#macro>