<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <#if letter?has_content>
        <div>
            <div>
                <span>ID: ${letter.id()?c!""}</span>
            </div>
            <h2>${letter.title()!""}</h2>
            <div>
                <span><a href="${contextPath}/profile/${letter.userUuid()}">Автор: ${letter.user()!""}</a></span>
                <span>Год: ${letter.year()?c!""}</span>
            </div>
            <div>
                <span><a href="${contextPath}/history-figure/${letter.senderId()}">От: ${letter.sender()?c!""}</a></span>
                <span><a href="${contextPath}/history-figure/${letter.respondentId()}">Кому: ${letter.respondent()?c!""}</a></span>
            </div>
            <div>
                ${letter.text()!""}
            </div>
        </div>
    </#if>
    <p>--------------------------------------</p>
    <#if comments?has_content>
        <#list comments as comment>
            <section>
                <div>
                    <span><a href="${contextPath}/profile/${comment.senderUuid()}">${comment.sender()?c!""}</a></span>
                </div>
                <div>
                    <pre>${comment.text()!""}</pre>
                </div>
            </section>
        </#list>
    <#else>
        <div>
            <span>Комментариев нет, напиши свой первый комментарий</span>
        </div>
    </#if>

</#macro>