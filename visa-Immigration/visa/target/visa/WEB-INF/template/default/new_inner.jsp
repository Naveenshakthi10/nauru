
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
	<!-- <script type="text/javascript" src="http://cdnjs.cloudflare.com/ajax/libs/jquery/2.1.3/jquery.min.js"></script> -->
	<script type="text/javascript" src='<c:url value="/resources/js/jquery.min.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/moment.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/moment-with-locales.min.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/bootstrap-datetimepicker.min.js"/>'></script>
	<script type='text/javascript' src="<c:url value="/resources/js/bootstrap.min.js"/>"></script>
	<script type="text/javascript"  src="<c:url value="/resources/js/templates_js.js"/>"></script>
	<script type="text/javascript"  src="<c:url value="/resources/js/custom_01.js"/>"></script>
	<script type="text/javascript"  src="<c:url value="/resources/js/custom.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/jquery.form.js"/>"></script>
<!-- 	<link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
	<script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script> -->
	<script src="<c:url value="/resources/js/jquery-ui.js"/>"></script>
	<link rel="stylesheet" href="<c:url value="/resources/css/jquery-ui.css"/>">
	<!-- sweetalert -->
	<script type="text/javascript" src="<c:url value="/resources/js/sweetalert-dev.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/sweetalert.min.js"/>"></script>
    <link rel="stylesheet"  href="<c:url value="/resources/css/sweetalert.css"/>">

<%-- 	<script src="<c:url value="/resources/js/highcharts.js"/>"></script> --%>
	<script src="<c:url value="/resources/js/exporting.js"/>"></script>
<%-- 	<script type="text/javascript" src="<c:url value="/resources/js/highchart_custom.js"/>"></script> --%>
	
<!-- include summernote css/js-->
	<link href="http://cdnjs.cloudflare.com/ajax/libs/summernote/0.8.4/summernote.css" rel="stylesheet">
	<script src="http://cdnjs.cloudflare.com/ajax/libs/summernote/0.8.4/summernote.js"></script>

<!-- include summernote css/js-->

	<link href="<c:url value="/resources/css/summernote.css"/>" rel="stylesheet">
	<script src="<c:url value="/resources/js/summernote.js"/>"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/1.3.4/jspdf.debug.js"></script>
	

  <%-- <meta http-equiv="content-type" content="text/html; charset=UTF-8"/>
    <meta charset="utf-8"/>
	<title>Nauru - Visa Immigration System</title>
	<meta name="viewport" content="width=device-width, initial-scale=1"/> 
	<link rel="shortcut icon" type="image/png" href='<c:url value="/resources/images/favicon.png"></c:url>'/>
	<link rel="shortcut icon" type="image/png" href='<c:url value="/resources/images/favicon.png"></c:url>'/>
	
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap.min.css"/>" />
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap.css"/>"/>
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/style.css"/>"/>
	<link rel="stylesheet" type="text/css" href="<c:url value="/resources/css/bootstrap-datetimepicker.min.css"/>"/>
	<script type="text/javascript" src="http://cdnjs.cloudflare.com/ajax/libs/jquery/2.1.3/jquery.min.js"></script>
	<link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
<!-- 	<link rel="stylesheet" type="text/css" href="http://maxcdn.bootstrapcdn.com/bootstrap/3.3.2/css/bootstrap.min.css"/> -->
	<link rel="stylesheet" type="text/css" href='<c:url value="/resources/css/font-awesome.min.css"/>'/>
	<script type="text/javascript" src='<c:url value="/resources/js/jquery.min.js"/>'></script>
<!-- 	<script type="text/javascript" src="http://maxcdn.bootstrapcdn.com/bootstrap/3.3.2/js/bootstrap.min.js"></script> -->
	<script type="text/javascript" src='<c:url value="/resources/js/moment.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/moment-with-locales.min.js"/>'></script>
	<script type="text/javascript" src='<c:url value="/resources/js/bootstrap-datetimepicker.min.js"/>'></script>
	<script type='text/javascript' src="<c:url value="/resources/js/bootstrap.min.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/highchart_custom.js"/>"></script> 
	<script type="text/javascript"  src="<c:url value="/resources/js/custom.js"/>"></script>
	
	<script type="text/javascript" src="<c:url value="/resources/js/jquery.form.js"/>"></script>
<!-- 	<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js" integrity="sha384-Tc5IQib027qvyjSMfHjOMaLkfuWVxZxUPnCJA7l2mCWNIpG9mGCD8wGNIcPD7Txa" crossorigin="anonymous"></script> -->

	<script src="<c:url value="/resources/js/jquery-ui.js"/>"></script>
	<link rel="stylesheet" href=""<c:url value="/resources/css/jquery-ui.css"/>">
	<script src="<c:url value="/resources/js/highcharts.js"/>"></script>
	<script src="<c:url value="/resources/js/exporting.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/highchart_custom.js"/>"></script>
	  --%>
</head>
<body class="inner-bgclr">
        <tiles:insertAttribute name="header" />
        <tiles:insertAttribute name="menu"></tiles:insertAttribute>
         <tiles:insertAttribute name="body" />
        <tiles:insertAttribute name="footer" />
</body>
</html>