<div class="card mb-4">
    <div class="card-header">
        <h5 class="mb-0">Комментарии</h5>
    </div>
    <div class="card-body">
        <#if currentUserUuid??>
            <form id="commentForm" class="mb-4">
                <input type="hidden" name="letterId" value="${letter.id()}">
                <input type="hidden" name="senderUuid" value="${currentUserUuid}">
                <div class="mb-3">
                    <label for="commentText" class="form-label">Ваш комментарий:</label>
                    <textarea id="commentText" name="text" class="form-control" rows="4" required></textarea>
                </div>
                <button type="submit" class="btn btn-primary">Добавить комментарий</button>
            </form>
            <div id="commentErrorMessage" class="alert alert-danger d-none"></div>
            <script>
                let contextPath = '${contextPath}';
            </script>
            <script src="${contextPath}/js/comments.js"></script>
        <#else>
            <div class="alert alert-info">
                Войдите в аккаунт, чтобы комментировать
            </div>
        </#if>

        <div id="commentsList">
            <#if comments?has_content>
                <#list comments as comment>
                    <div class="card mb-2" id="comment-${comment.id()}">
                        <div class="card-body">
                            <div class="d-flex justify-content-between align-items-center mb-2">
                                <h6 class="mb-0">
                                    <a href="${contextPath}/profile/${comment.senderUuid()}" class="text-decoration-none">
                                        ${comment.sender()?html!""}
                                    </a>
                                </h6>
                                <#if (currentUserUuid?? && comment.senderUuid() == currentUserUuid) || (userRole?? && userRole == "moderator")>
                                    <button class="btn btn-sm btn-outline-danger deleteCommentBtn" data-comment-id="${comment.id()}">
                                        Удалить
                                    </button>
                                </#if>
                            </div>
                            <pre class="mb-0 text-wrap">${comment.text()?html!""}</pre>
                        </div>
                    </div>
                </#list>
            </#if>
        </div>
    </div>
</div>