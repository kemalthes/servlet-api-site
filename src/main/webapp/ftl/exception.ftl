<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <h1>Что-то пошло не так...</h1>
    <strong>Код ${statusCode}</strong>
    <h2><#if message?has_content>${message}</#if></h2>
</#macro>