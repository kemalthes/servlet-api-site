<#include "base.ftl">

<#macro title>HistLet</#macro>

<#macro scripts></#macro>

<#macro content>
    <h1>Историческая личность</h1>
    <#if historyFigure?has_content>
        <p>${historyFigure.name}</p>
        <br>
        <p>${historyFigure.born} - ${historyFigure.died}</p>
        <br>
        <p>${historyFigure.description}</p>
        <br>
        <img src="${historyFigure.avatarUrl}" alt="" width="300" height="200">
        <br>
    </#if>
</#macro>