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
                <span>Автор: ${letter.user()!""}</span>
                <span>Год: ${letter.year()?c!""}</span>
            </div>
            <div>
                <span>От: ${letter.sender()?c!""}</span>
                <span>Кому: ${letter.respondent()?c!""}</span>
            </div>
            <div>
                <pre>${letter.text()!""}</pre>
            </div>
        </div>
    </#if>
    <p>--------------------------------------</p>
    <#if comments?has_content>
        <#list comments as comment>
            <section>
                <div>
                    <span>${comment.sender()?c!""}</span>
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