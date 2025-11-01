<#-- @ftlvariable name="historyFigures" type="dto.HistoryFigureOptionDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#-- @ftlvariable name="letter" type="dto.LetterViewDto" -->
<#include "base.ftl">

<#macro title>Модерация</#macro>

<#macro content>
    <#if letter?has_content>
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div class="card border-warning">
                    <div class="card-header bg-warning">
                        <h4 class="mb-0">Модерация письма</h4>
                    </div>
                    <div class="card-body">
                        <form action="${contextPath}/moderate/${letter.id()?string}" method="post">
                            <div class="mb-3">
                                <label for="sender" class="form-label">Отправитель:</label>
                                <select id="sender" name="senderId" class="form-select" required>
                                    <option value="">-- Выберите отправителя --</option>
                                    <#list historyFigures as sender>
                                        <option value="${sender.id}" <#if sender.id == letter.senderId()>selected</#if>>
                                            ${sender.name?html}
                                        </option>
                                    </#list>
                                </select>
                            </div>
                            
                            <div class="mb-3">
                                <label for="recipient" class="form-label">Получатель:</label>
                                <select id="recipient" name="recipientId" class="form-select" required>
                                    <option value="">-- Выберите получателя --</option>
                                    <#list historyFigures as recipient>
                                        <option value="${recipient.id}" <#if recipient.id == letter.respondentId()>selected</#if>>
                                            ${recipient.name?html}
                                        </option>
                                    </#list>
                                </select>
                            </div>
                            
                            <div class="mb-3">
                                <label for="title" class="form-label">Название:</label>
                                <input type="text" id="title" name="title" class="form-control" required maxlength="255" value="${letter.title()?html}">
                            </div>
                            
                            <div class="mb-3">
                                <label for="year" class="form-label">Год:</label>
                                <input type="number" id="year" name="year" class="form-control" required min="0" max="9999" step="1" value="${letter.year()}">
                            </div>
                            
                            <div class="mb-3">
                                <label for="text" class="form-label">Текст письма:</label>
                                <textarea id="text" name="text" class="form-control" rows="6" required>${letter.text()?html}</textarea>
                            </div>
                            <button type="submit" class="btn btn-warning w-100 mb-2">Сохранить изменения</button>
                            <button type="button" class="btn btn-sm btn-outline-danger w-100 deleteLetterBtn mb-2" data-letter-id="${letter.id()}">
                                Удалить письмо
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    <#else>
        <div class="alert alert-info">
            <h4 class="alert-heading">Письмо не найдено</h4>
            <p class="mb-0">Здесь ничего нет</p>
        </div>
    </#if>
    <script src="${contextPath}/js/addLetter.js"></script>
    <script>let contextPath = '${contextPath}'</script>
    <script src="${contextPath}/js/letterDelete.js"></script>
</#macro>