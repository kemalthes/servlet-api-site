<#-- @ftlvariable name="historyFigures" type="dto.HistoryFigureOptionDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#-- @ftlvariable name="letter" type="dto.LetterViewDto" -->
<#include "base.ftl">

<#macro title>Модерация</#macro>

<#macro scripts></#macro>

<#macro content>
    <#if letter?has_content>
        <section>
            <h1>Добавить новое письмо</h1>
            <form action="${contextPath}/moderate/${letter.id()?string}" method="post">
                <label for="sender">Отправитель:</label>
                <select id="sender" name="senderId" required>
                    <option value="">-- Выберите отправителя --</option>
                    <#list historyFigures as sender>
                        <option value="${sender.id}" <#if sender.id == letter.senderId()>selected</#if>>
                            ${sender.name?html}
                        </option>
                    </#list>
                </select>
                <br>
                <label for="recipient">Получатель:</label>
                <select id="recipient" name="recipientId" required>
                    <option value="">-- Выберите получателя --</option>
                    <#list historyFigures as recipient>
                        <option value="${recipient.id}" <#if recipient.id == letter.respondentId()>selected</#if>>
                            ${recipient.name?html}
                        </option>
                    </#list>
                </select>
                <br>
                <label for="title">Название:</label>
                <input type="text" id="title" name="title" required maxlength="255" value="${letter.title()}">
                <br>
                <label for="year">Текст:</label>
                <input type="number" id="year" name="year" required min="0" max="9999" step="1" value="${letter.year()}">
                <br>
                <label for="text">Текст:</label>
                <textarea id="text" name="text" rows="6" required>${letter.text()}</textarea>
                <br>
                <button type="submit">Добавить письмо</button>
            </form>
        </section>
    <#else>
        <p>Здесь ничего нет</p>
    </#if>
    <script src="${contextPath}/js/addLetter.js"></script>
</#macro>