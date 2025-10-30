<section id="comment-${comment.id()}">
    <div>
        <span>
            <a href="${contextPath}/profile/${comment.senderUuid()!""}">${comment.sender()?html!""}</a>
            <#if currentUserUuid?? && comment.senderUuid() == currentUserUuid || userRole = "moderator">
                <button class="deleteCommentBtn" data-comment-id="${comment.id()}">Удалить</button>
            </#if>
        </span>
    </div>
    <div>
        <pre>${comment.text()?html!""}</pre>
    </div>
</section>
