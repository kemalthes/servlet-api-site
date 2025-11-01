<#-- @ftlvariable name="errors" type="dto.ErrorDto[]" -->
<#-- @ftlvariable name="isOwnProfile" type="java.lang.String" -->
<#-- @ftlvariable name="user" type="dto.UserViewDto" -->
<#-- @ftlvariable name="contextPath" type="java.lang.String" -->
<#include "base.ftl">

<#macro title>Профиль</#macro>

<#macro content>
    <#if user?has_content>
        <div class="row">
            <div class="col-lg-4 mb-4">
                <div class="card">
                    <img src="${user.avatarUrl}" class="card-img-top" alt="Аватар" style="height: 300px; object-fit: cover;">
                    <div class="card-body text-center">
                        <h4 class="card-title">${user.name?html}</h4>
                        <p class="card-text text-muted">${user.email?html}</p>
                    </div>
                </div>
            </div>
            
            <div class="col-lg-8">
                <#if isOwnProfile==true>
                    <div class="card mb-3">
                        <div class="card-header">
                            <h5 class="mb-0">Изменить никнейм</h5>
                        </div>
                        <div class="card-body">
                            <form id="profileForm" action="${contextPath}/profile/edit/${user.uuid}" method="post" autocomplete="off">
                                <div class="mb-3">
                                    <label for="name" class="form-label">Новый никнейм:</label>
                                    <input type="text" id="name" name="name" class="form-control">
                                    <div class="text-danger small" id="nameError"></div>
                                </div>
                                <button type="submit" class="btn btn-primary">Обновить профиль</button>
                            </form>
                        </div>
                    </div>
                    
                    <#if errors?has_content>
                        <div class="alert alert-danger">
                            <#list errors as error>
                                <p class="mb-0">${error.message}</p>
                            </#list>
                        </div>
                    </#if>
                    
                    <div class="card mb-3">
                        <div class="card-header">
                            <h5 class="mb-0">Изменить пароль</h5>
                        </div>
                        <div class="card-body">
                            <form id="profileForm2" action="${contextPath}/profile/edit/${user.uuid}" method="post" autocomplete="off">
                                <div class="mb-3">
                                    <label for="oldPassword" class="form-label">Старый пароль:</label>
                                    <input type="password" id="oldPassword" name="oldPassword" class="form-control">
                                    <div class="text-danger small" id="oldPasswordError"></div>
                                </div>
                                <div class="mb-3">
                                    <label for="newPassword" class="form-label">Новый пароль:</label>
                                    <div class="input-group">
                                        <input type="password" id="newPassword" name="newPassword" class="form-control">
                                        <button class="btn btn-outline-secondary" type="button" onclick="togglePassword()">
                                            Показать
                                        </button>
                                    </div>
                                    <div class="text-danger small" id="newPasswordError"></div>
                                </div>
                                <button type="submit" class="btn btn-primary">Изменить пароль</button>
                            </form>
                        </div>
                    </div>
                    
                    <div class="card mb-3">
                        <div class="card-header">
                            <h5 class="mb-0">Управление фото профиля</h5>
                        </div>
                        <div class="card-body">
                            <form id="avatarUploadForm" method="post" action="${contextPath}/profile/upload/${user.uuid}" enctype="multipart/form-data">
                                <div class="mb-3">
                                    <label for="file" class="form-label">Загрузить новое фото:</label>
                                    <input type="file" name="file" id="file" class="form-control" required>
                                </div>
                                <button id="uploadBtn" type="submit" class="btn btn-success">Загрузить</button>
                            </form>
                            <script src="${contextPath}/js/restrictRepeatUpload.js"></script>
                            <hr>
                            <form method="post" action="${contextPath}/profile/upload-delete/${user.uuid}">
                                <button type="submit" class="btn btn-outline-danger">Удалить фото</button>
                            </form>
                        </div>
                    </div>
                    
                    <div class="card">
                        <div class="card-header bg-warning">
                            <h5 class="mb-0">Действия с аккаунтом</h5>
                        </div>
                        <div class="card-body">
                            <form id="resetForm" method="post" action="${contextPath}/profile/reset/${user.uuid}" class="d-inline">
                                <button type="submit" class="btn btn-warning me-2">Выйти из аккаунта</button>
                            </form>
                            
                            <form id="deleteForm" method="post" action="${contextPath}/profile/delete/${user.uuid}" class="d-inline">
                                <button type="submit" class="btn btn-danger">Удалить аккаунт</button>
                            </form>
                        </div>
                    </div>
                </#if>
            </div>
        </div>
        
        <script src="${contextPath}/js/validators.js"></script>
        <script src="${contextPath}/js/formValidation.js"></script>
        <script src="${contextPath}/js/profile.js"></script>
        <script src="${contextPath}/js/alerts.js"></script>
        <script src="${contextPath}/js/togglePassword.js"></script>
    </#if>
</#macro>