<#-- Переменные: comments, contextPath, letter, currentUserUuid -->
<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <#if letter?has_content>
        <div>
            <div><span>ID: ${letter.id()?c!""}</span></div>
            <h2>${letter.title()!""}</h2>
            <div>
                <span><a href="${contextPath}/profile/${letter.userUuid()}">Автор: ${letter.user()!""}</a></span>
                <span>Год: ${letter.year()!""}</span>
            </div>
            <div>
                <span><a href="${contextPath}/history-figure/${letter.senderId()}">От: ${letter.sender()!""}</a></span>
                <span><a href="${contextPath}/history-figure/${letter.respondentId()}">Кому: ${letter.respondent()!""}</a></span>
            </div>
            <div>${letter.text()!""}</div>
        </div>
    </#if>

    <p>--------------------------------------</p>
    <div id="commentsList">
        <#if comments?has_content>
            <#list comments as comment>
                <section id="comment-${comment.id()}">
                    <div>
                        <span><a href="${contextPath}/profile/${comment.senderUuid()}">${comment.sender()!""}</a></span>
                        <#if currentUserUuid?? && comment.senderUuid() == currentUserUuid || userRole = "moderator">
                            <button class="deleteCommentBtn" data-comment-id="${comment.id()}">Удалить</button>
                        </#if>
                    </div>
                    <div><pre>${comment.text()!""}</pre></div>
                </section>
            </#list>
        <#else>
            <div><span>Комментариев нет, напиши свой первый комментарий</span></div>
        </#if>
    </div>

    <#if currentUserUuid??>
        <form id="commentForm">
            <input type="hidden" name="letterId" value="${letter.id()}">
            <input type="hidden" name="senderUuid" value="${currentUserUuid}">
            <label for="commentText">Комментарий:</label>
            <textarea id="commentText" name="text" rows="4" required></textarea>
            <br>
            <button type="submit">Добавить комментарий</button>
        </form>
        <div id="commentErrorMessage" style="color:red; display:none;"></div>
        <script>
            let contextPath = '${contextPath}';
        </script>
        <script src="${contextPath}/js/comments.js"></script>
    <#else>
        <p>Войди в аккаунт, чтобы комментировать</p>
    </#if>
</#macro>
