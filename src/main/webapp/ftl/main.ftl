<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <section>
        <h1>Все письма</h1>
        <#if letters?hasContent>
            <div>
                <#list letters as letter>
                    <article>
                        <h2>
                            <a href="/letters/${letter.id()?c}">
                                ${letter.title()?html}
                            </a>
                            <span>(${(letter.year()!'—')?html})</span>
                        </h2>
                        <p>Отправитель: ${(letter.sender()!'—')?html}</p>
                        <p>Адресат: ${(letter.respondent()!'—')?html}</p>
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
            </div>
        <#else>
            <div>
                <p>Письма отсутствуют</p>
                <p>Скоро добавятся новые письма!</p>
            </div>
        </#if>
    </section>
</#macro>