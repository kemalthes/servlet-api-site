<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#if letters?hasContent>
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
</#if>