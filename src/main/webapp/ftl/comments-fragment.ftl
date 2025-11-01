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
                    <#if currentUserUuid?? && comment.senderUuid() == currentUserUuid || userRole == "moderator">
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
