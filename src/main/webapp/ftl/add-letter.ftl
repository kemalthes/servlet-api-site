<#-- @ftlvariable name="historyFigures" type="dto.HistoryFigureOptionDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Добавить письмо</#macro>

<#macro scripts></#macro>

<#macro content>
    <section>
        <h1>Добавить новое письмо</h1>
        <form action="${contextPath}/add" method="post">
            <label for="sender">Отправитель:</label>
            <select id="sender" name="senderId" required>
                <option value="">-- Выберите отправителя --</option>
                <#list historyFigures as sender>
                    <option value="${sender.id}">${sender.name?html}</option>
                </#list>
            </select>
            <br>
            <label for="recipient">Получатель:</label>
            <select id="recipient" name="recipientId" required>
                <option value="">-- Выберите получателя --</option>
                <#list historyFigures as recipient>
                    <option value="${recipient.id}">${recipient.name?html}</option>
                </#list>
            </select>
            <br>
            <label for="title">Название:</label>
            <input type="text" id="title" name="title" required maxlength="255">
            <br>
            <label for="year">Текст:</label>
            <input type="number" id="year" name="year" required min="0" max="9999" step="1">
            <br>
            <label for="text">Текст:</label>
            <textarea id="text" name="text" rows="6" required></textarea>
            <br>
            <button type="submit">Добавить письмо</button>
        </form>
    </section>
    <script src="js/addLetter.js"></script>
</#macro>