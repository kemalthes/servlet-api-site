<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Модерация</#macro>

<#macro content>
    <section>
        <h1 class="mb-4">Все непроверенные письма</h1>
        <#if letters?hasContent>
            <div class="card mb-4">
                <div class="card-body">
                    <form id="filterForm" class="row g-3">
                        <div class="col-md-6">
                            <input type="text" name="query" class="form-control" placeholder="Поиск...">
                        </div>
                        <div class="col-md-4">
                            <select name="sortOrder" class="form-select">
                                <option value="default">По умолчанию</option>
                                <option value="year_asc">Год по возрастанию</option>
                                <option value="year_desc">Год по убыванию</option>
                            </select>
                        </div>
                        <div class="col-md-2">
                            <button type="submit" class="btn btn-primary w-100">Применить</button>
                        </div>
                    </form>
                </div>
            </div>
            
            <div id="lettersContainer" class="row g-4">
                <#list letters as letter>
                    <div class="col-md-4">
                        <div class="card h-100 border-warning">
                            <div class="card-body d-flex flex-column">
                                <div class="badge bg-warning text-dark mb-2 align-self-start">На модерации</div>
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
                                
                                <a href="${contextPath}/moderate/${letter.id()?c}" class="btn btn-outline-warning mt-auto">Модерировать</a>
                            </div>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <div class="alert alert-success">
                <h4 class="alert-heading">Письма отсутствуют</h4>
                <p class="mb-0">Все письма проверены!</p>
            </div>
        </#if>
    </section>
    <script>const contextPath = '${contextPath}';</script>
    <script src="${contextPath}/js/filter.js"></script>
    <script src="${contextPath}/js/filterUnchecked.js"></script>
</#macro>