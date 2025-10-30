<#-- @ftlvariable name="letters" type="dto.LetterViewDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Модерация</#macro>

<#macro scripts></#macro>

<#macro content>
    <section>
        <h1>Все непроверенные письма</h1>
        <#if letters?hasContent>
            <div>
                <form id="filterForm">
                    <label>
                        <input type="text" name="query" placeholder="Поиск...">
                    </label>
                    <label>
                        <select name="sortOrder">
                            <option value="default">По умолчанию</option>
                            <option value="year_asc">Год по возрастанию</option>
                            <option value="year_desc">Год по убыванию</option>
                        </select>
                    </label>
                    <button type="submit">Применить</button>
                </form>
            </div>
            <div id="lettersContainer">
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
            </div>
        <#else>
            <div>
                <p>Письма отсутствуют</p>
                <p>Скоро добавятся новые письма!</p>
            </div>
        </#if>
    </section>
    <script>const contextPath = '${contextPath}';</script>
    <script src="${contextPath}/js/filter.js"></script>
    <script src="${contextPath}/js/filterUnchecked.js"></script>
</#macro>