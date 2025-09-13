<%@page import="java.util.Random,janken.DoJanken"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
String userParam = request.getParameter("hand");
DoJanken dj = new DoJanken(userParam);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>じゃんけん結果</title>
</head>
<body>
<h1>結果</h1>
<% if(dj.getUser() != null){ %>
<p>あなた:<%= dj.playerHand(dj.getUser()) %><br>CPU:<%= dj.playerHand(dj.getCpu()) %></p>
<p>結果:<%= dj.showResult(dj.getUser(), dj.getCpu())%></p>
<% }else{ %>
<p>選択されてません</p>
<%} %>
<a href="janken.html">もう一度やる</a>
</body>
</html>