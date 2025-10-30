
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>


<%-- <c:out value="${ sessionScope.ROLEID }"></c:out>
<c:out value="${ sessionScope.LOGGEDIN_USER.name }"></c:out> --%>
<!--menubar***Start-->
   <nav class="navbar navbar-default">
    <div class="navbar-header">
      <button type="button" class="navbar-toggle collapsed cust-ui-bt" 
      data-toggle="collapse" data-target="#bs-example-navbar-collapse-1">
       <span class="sr-only">Toggle navigation</span> 
       <span class="icon-bar"></span> 
       <span class="icon-bar"></span> 
       <span class="icon-bar"></span> 
      </button>
     </div>
     <div class="collapse navbar-collapse" id="bs-example-navbar-collapse-1">  
     <ul class="nav navbar-nav">  
         <li class="dropdown"><a class="dropdown-toggle" data-toggle="dropdown" href="#">Dashboard
          <span class="caret"></span>
         </a>
         	<ul class="dropdown-menu">
         		<li><a href="${pageContext.request.contextPath}/dashboard/index"> Dashboard </a></li> 
         	</ul>
         
         </li>  
         
        <%--   <li class="dropdown">
    <a  href="${pageContext.request.contextPath}/visa/search"">Search
     <span class="caret"></span>
    </a>
    </li> --%>
           <c:if test="${ sessionScope.ROLEID != 7}">
         <li class="dropdown">
    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Visa Management
     <span class="caret"></span>
    </a>
    <ul class="dropdown-menu">
  
     <li><a href="${pageContext.request.contextPath}/visa/search">Search</a></li> 
     
      <c:if test="${ sessionScope.ROLEID != 8 && sessionScope.ROLEID != 9}">
     <li><a href="${pageContext.request.contextPath}/visa/applynew">Add New Visa Application</a></li>
    </c:if>
     <li><a href="${pageContext.request.contextPath}/visa/listapplications">List of Visa Applications</a></li>
     <li><a href="${pageContext.request.contextPath}/visa/renewal/listapplications">List of Renewal Applications</a></li>
     <li><a href="${pageContext.request.contextPath}/visa/cancel/listapplications">List of Cancelled Applications</a></li>
     <li><a href="${pageContext.request.contextPath}/renewal/reevidencelistapplications_byofficer">List of Re-evidence Applications</a></li>
     <c:if test="${ sessionScope.ROLEID == 6 || sessionScope.ROLEID == 5 }">
     <li><a href="${pageContext.request.contextPath}/visa/visaentry">Direct Visa Entry</a></li> </c:if>       
     <c:if test="${sessionScope.ROLEID == 5}">
     <li><a href="${pageContext.request.contextPath}/admin/blacklisted"> Manage BlackListing </a></li>
     <li><a href="${pageContext.request.contextPath}/admin/deported"> Manage Deportation</a></li>
     <li><a href="${pageContext.request.contextPath}/admin/travelbaned"> Manage Travel-Ban</a></li>
     <li><a href="${pageContext.request.contextPath}/admin/list/blacklisted"> List of Blacklisted</a></li>
     <li><a href="${pageContext.request.contextPath}/admin/list/deported"> List of Deported</a></li>
     <li><a href="${pageContext.request.contextPath}/admin/list/travelbanned"> List of Travel-Banned</a></li>
   	 <%-- <li><a href="${pageContext.request.contextPath}/admin/visatypes"> Manage VisaTypes </a></li> --%>
     </c:if>
    </ul>
   </li>
        </c:if>
   
   
   <%--  <li class="dropdown">
    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Arrivals
     <span class="caret"></span>
    </a>
    <ul class="dropdown-menu">
     <li><a href="${pageContext.request.contextPath}/arrival/list">List of Arrivals</a></li>
     <li><a href="${pageContext.request.contextPath}/arrival/arrivalform">Add New Arrival</a></li>
      
    </ul>
   </li>
   
    <li class="dropdown">
    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Outgoing
     <span class="caret"></span>
    </a>
    <ul class="dropdown-menu">
   <li><a href="${pageContext.request.contextPath}/departure/scan">Add New Outgoing</a></li>
   </ul>
   </li>
    --%>
      <c:if test="${ sessionScope.ROLEID != 7}">
       <li class="dropdown">
      	<a class="dropdown-toggle" data-toggle="dropdown" href="#">Immigration Management
      	<span class="caret"></span>
      	</a>
      	<ul class="dropdown-menu">
      	   
      		 <li><a href="${pageContext.request.contextPath}/arrival/list">Passenger's List</a></li>
     		<%--  <c:if test="${sessionScope.ROLEID != 8 && sessionScope.ROLEID !=9}"> --%>
     		 <c:if test="${sessionScope.ROLEID == 6 || sessionScope.ROLEID == 5}">
     		 <li><a href="${pageContext.request.contextPath}/arrival/directimmigration">Direct Entry</a></li>
     		 <li><a href="${pageContext.request.contextPath}/upload/arrival/direct_excel">Bulk Upload</a></li>
     		</c:if>
     		<%-- <li><a href="${pageContext.request.contextPath}/arrival/arrivalform">Register Arrival</a></li>
     		<li><a href="${pageContext.request.contextPath}/departure/scan">Register Outgoing</a></li> --%>
      	</ul>
      	
      	</li> 
       </c:if>
      	  
     <%--  	<c:out value="${sessionScope.ROLEID}" /> --%>
      	<c:if test="${ sessionScope.ROLEID == 6 || sessionScope.ROLEID == 8 }">
       <li class="dropdown">
      	<a class="dropdown-toggle" data-toggle="dropdown" href="#">Administration
      	<span class="caret"></span>
      	</a>
      	<ul class="dropdown-menu">
     	<c:if test="${ sessionScope.ROLEID == 6 }">
     		<li><a href="${pageContext.request.contextPath}/admin/adduser">Add New User</a></li> 
     		<li><a href="${pageContext.request.contextPath}/admin/listusers"> Manage Users</a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/blacklisted"> Manage BlackListing </a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/deported"> Manage Deportation</a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/travelbaned"> Manage Travel-Ban</a></li> </c:if>
     		<li><a href="${pageContext.request.contextPath}/admin/list/blacklisted"> List of Blacklisted</a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/list/deported"> List of Deported</a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/list/travelbanned"> List of Travel-Banned</a></li>
     			<c:if test="${ sessionScope.ROLEID == 6 }">
     		<li><a href="${pageContext.request.contextPath}/admin/visatypes"> Manage VisaTypes </a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/templates"> Templates </a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/allcountries"> Countries </a></li>
     		<li><a href="${pageContext.request.contextPath}/admin/countries/add/country"> Add Country </a></li>
      	    <li><a href="${pageContext.request.contextPath}/admin/flights"> Flight Lists </a></li>
            <li><a href="${pageContext.request.contextPath}/admin/addsponsor"> Add Sponsor </a></li>
            <li><a href="${pageContext.request.contextPath}/admin/list/overstayed">Manage Overstayed</a></li> </c:if>
      	   <%--  <li><a href="${pageContext.request.contextPath}/admin/deactivate/visa">Deactivate Visa</a></li> --%>
      	    <li><a href="${pageContext.request.contextPath}/admin/list/deactivated">List of Deactivated Visa</a></li>
      	    
      	
      	</ul>
      	</li>  
      	</c:if>
      	
      <c:if test="${ sessionScope.ROLEID != 7 && sessionScope.ROLEID != 8}">
      	
      <li><a  class="dropdown-toggle" data-toggle="dropdown" href="#">Reports
      	<span class="caret"></span>
      </a>
      <ul class="dropdown-menu">
    
     	   <li><a href="${pageContext.request.contextPath}/visa/visa_processed">Visas Processed</a></li>
      		<li><a href="${pageContext.request.contextPath}/visa/payment_report">Visa Revenue</a></li>
     		<li><a href="${pageContext.request.contextPath}/visa/report_bydate">Report by Date - Visa</a></li> 
     		<li><a href="${pageContext.request.contextPath}/visa/report_bydate_overall">Report by Date - Visa Overall</a></li> 
   		    <li><a href="${pageContext.request.contextPath}/visa/report_bydate_immigration">Report by Date - Immigration</a></li> 
      	<%--	<li><a href="${pageContext.request.contextPath}/visa/report_bydate_onhold_black">Report by Date - Onhold/Blacklisted</a></li>--%>
   
   		
     		
     		
      	</ul>
      
      </li> 
       </c:if>    
      
      
      <li class="dropdown"><a class="dropdown-toggle" data-toggle="dropdown" href="#">My Account
      <span class="caret"></span>
      </a>
      		<ul class="dropdown-menu">
      			<c:if test="${ sessionScope.ROLEID == 6}">
<%--       				<link rel="shortcut icon" type="image/png" href='<c:url value="/resources/images/favicon.png"></c:url>'/>
 --%>      			<li><a target="_blank"  href="/visa/resources/pdf/Technical Document_VISA.pdf"> Technical Document </a></li>
      				<li><a target="_blank"  href="/visa/resources/pdf/Visa_Administrator.pdf"> Help </a></li>
      			</c:if>
      			<c:if test="${ sessionScope.ROLEID == 5}">
      				<li><a target="_blank" href="/visa/resources/pdf/Visa_Director.pdf"> Help </a></li>
      			</c:if>
      			<c:if test="${ sessionScope.ROLEID == 4}">
      				<li><a  target="_blank" href="/visa/resources/pdf/Visa_Clerk.pdf"> Help </a></li>
      			</c:if>
			     
			     <li><a href="${pageContext.request.contextPath}/admin/changepassword"> Change Password</a></li>      
			     <li><a href="${pageContext.request.contextPath}/logout"> Logout </a></li>   
			     
		    </ul>
      
      </li> 
     </ul>  
   
   </div>  
 </nav> 
    <!--menubar***Stop-->
