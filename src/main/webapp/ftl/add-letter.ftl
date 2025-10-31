<#-- @ftlvariable name="historyFigures" type="dto.HistoryFigureOptionDto[]" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Добавить письмо</#macro>

<#macro content>
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">Добавить новое письмо</h4>
                </div>
                <div class="card-body">
                    <form action="${contextPath}/add" method="post">
                        <div class="mb-3">
                            <label for="sender" class="form-label">Отправитель:</label>
                            <select id="sender" name="senderId" class="form-select" required>
                                <option value="">-- Выберите отправителя --</option>
                                <#list historyFigures as sender>
                                    <option value="${sender.id}">${sender.name?html}</option>
                                </#list>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="recipient" class="form-label">Получатель:</label>
                            <select id="recipient" name="recipientId" class="form-select" required>
                                <option value="">-- Выберите получателя --</option>
                                <#list historyFigures as recipient>
                                    <option value="${recipient.id}">${recipient.name?html}</option>
                                </#list>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="title" class="form-label">Название:</label>
                            <input type="text" id="title" name="title" class="form-control" required maxlength="255">
                        </div>
                        
                        <div class="mb-3">
                            <label for="year" class="form-label">Год:</label>
                            <input type="number" id="year" name="year" class="form-control" required min="0" max="9999" step="1">
                        </div>
                        
                        <div class="mb-3">
                            <label for="text" class="form-label">Текст письма:</label>
                            <textarea id="text" name="text" class="form-control" rows="6" required></textarea>
                        </div>
                        
                        <button type="submit" class="btn btn-primary w-100">Добавить письмо</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <script src="js/addLetter.js"></script>
</#macro>