
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="content-type" content="text/html; charset=UTF-8"/>
    <meta charset="utf-8"/>
	<title>Nauru - Visa Immigration System</title>
	<meta name="viewport" content="width=device-width, initial-scale=1"/> 
	<link rel="shortcut icon" type="image/png" href='<c:url value="/resources/images/favicon.png"></c:url>'/>
	<link rel="shortcut icon" type="image/png" href='<c:url value="/resources/images/favicon.png"></c:url>'/>
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap.min.css"/>" />
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap.css"/>"/>
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/style.css"/>"/>
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap-datetimepicker.min.css"/>"/>
	<link rel="stylesheet" type="text/css" href='<c:url value="/resources/css/font-awesome.min.css"/>'/>
	<script type="text/javascript" src='<c:url value="/resources/js/jquery.min.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/moment.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/moment-with-locales.min.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/bootstrap-datetimepicker.min.js"/>'></script>
	<script type='text/javascript' src="<c:url value="/resources/js/bootstrap.min.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/jquery.form.js"/>"></script>
	<script src="<c:url value="/resources/js/jquery-ui.js"/>"></script>
	<link rel="stylesheet" href="<c:url value="/resources/css/jquery-ui.css"/>">
	<script src="<c:url value="/resources/js/highcharts.js"/>"></script>
	<script src="<c:url value="/resources/js/exporting.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/highchart_custom.js"/>"></script>
	
</head>
<body class="inner-bgclr">
        <tiles:insertAttribute name="header" />
        <tiles:insertAttribute name="menu"></tiles:insertAttribute>
         <tiles:insertAttribute name="body" />
        <tiles:insertAttribute name="footer" />
</body>
</html>