<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="historyFigure" type="entity.HistoryFigure" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <h1>Историческая личность</h1>
    <#if historyFigure?has_content>
        <p>${historyFigure.name}</p>
        <br>
        <p>${historyFigure.born} - ${historyFigure.died}</p>
        <br>
        <p>${historyFigure.description}</p>
        <br>
        <img src="${historyFigure.avatarUrl}" alt="" width="300" height="200">
        <br>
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
                <a href="${contextPath}/letters/${letter.id()?c}">Открыть</a>
            </article>
        </#list>
    </#if>
</#macro>