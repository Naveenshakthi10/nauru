
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>

<!--header***Start-->
	<div id="wrapper">
	    <div class="contain">
			<div class="page-header header">
				<div class="container1">       
			    	<div class="row">  
			            <div class="col-xs-12 col-sm-6 head-logo-imgg head_ie_1">
			            <a href="#">
			                <img id="logo" src="<c:url value="/resources/images/Nauru_Logo.png"/>" class="img-thumbnail" alt="abc" width="300" height="250"/>
			                </a>
			            </div>  
			            <div class="col-xs-12 col-sm-4 head-logo-imgg head_ie_2">
			            <a href="#">
			              <img id="right-head" src="<c:url value="/resources/images/head-img-right.png"/>" class="img-thumbnail" alt="abc" width="300" height="250"/>
			              </a>
			            </div> 
			            <c:if test="${not empty sessionScope.LOGGEDIN_USER }">
			            	<div class="col-xs-12 col-sm-2">
				        		<span class="user-logged-in1"><c:out value="${user.name} "></c:out></span> 
				       		</div>		            
			            </c:if>
			            
			        </div>   			      
                </div>    
		    </div>
	    </div>
	</div>
    <!--header***Stop-->
<%-- <div id="wrapper">
	    <div class="contain">
			<div class="page-header header">
				<div class="container">  
      
			    	<div class="row">  
			            <div class="col-xs-12 col-sm-6 head-logo-imgg">
			             <a href="#">
			                <img id="logo" src="<c:url value="/resources/images/Nauru_Logo.png"/>" class="img-thumbnail" alt="abc" width="300" height="250"/>
			             </a>
			            </div>  
			            <div class="col-xs-12 col-sm-6 head-logo-imgg">
			              <a href="#">
			                <img id="right-head" src="<c:url value="/resources/images/head-img-right.png"/>" class="img-thumbnail" alt="abc" width="300" height="250"/>
			               </a> 
			            </div> 
			        </div>   
			        <span class="user-logged-in">Admin</span> 
                </div>    
		    </div>
	    </div>
	</div> --%>