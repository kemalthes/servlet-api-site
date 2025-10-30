<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#if letters?hasContent>
    <#list letters as letter>
        <article>
            <h2>
                <p>${letter.title()?html}</p>
                <span>(${(letter.year()!'—')?html})</span>
            </h2>
            <p>Отправитель:<a href="${contextPath}/history-figure/${letter.senderId()}"> ${(letter.sender()!'—')?html}</a></p>
            <p>Адресат: <a href="${contextPath}/history-figure/${letter.respondentId()}"> ${(letter.respondent()!'—')?html}</a></p>
            <p>Добавил: <a href="${contextPath}/profile/${letter.userUuid()}">${(letter.user()!'—')?html}</a></p>
            <#assign text = (letter.text()!'')?string />
            <#if text?length gt 120>
                <#assign shortText = text?substring(0, 120) + '…' />
            <#else>
                <#assign shortText = text />
            </#if>
            <p>${shortText?html}</p>
            <a href="${contextPath}/moderate/${letter.id()?c}">Открыть</a>
        </article>
    </#list>
</#if>