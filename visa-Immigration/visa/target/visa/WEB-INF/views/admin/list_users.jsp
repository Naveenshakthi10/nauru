<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF USERS</h1>  
					
					<br/>
					<br/>
					<table class="table table-striped table-hover table-responsive table-condensed "> 
					
					<tr>
						<th>Username/E-mail</th>
						<th>Name</th>
						<th class="ndisplay">Active </th>
						<th> Role Name</th>
						<th class="ndisplay"> Created Date</th>
						<th> Edit </th>
						<th>Delete</th>
					</tr>
					
						<c:if test="${!empty users}">
						  <c:forEach items="${users}" var="user">
						   <fmt:formatDate value="${user.create_date}" var="formattedDate" 
                type="date" pattern="dd-MMM-yyyy" />
						  		<tr>
						  			<td><c:out value="${user.email}"/></td>
						  			<td><c:out value="${user.name}"/></td>
						  			<c:if test="${ user.is_active == 1}">
						  				<td> Yes </td>
						  			</c:if>
						  			<c:if test="${ user.is_active == 0}">
						  				<td> No </td>
						  			</c:if>
						  			
						  			<c:if test="${ user.role_id == 4}">
						  				<td> Officer  </td>
						  			</c:if>
						  			
						  			<c:if test="${ user.role_id == 5}">
						  				<td> Director  </td>
						  			</c:if>
						  			
						  			<c:if test="${ user.role_id == 6}">
						  				<td> Admin  </td>
						  			</c:if>
						  			<c:if test="${ user.role_id == 7}">
						  				<td> Dasboard View  </td>
						  			</c:if>
						  			<c:if test="${ user.role_id == 8}">
						  				<td> Normal View  </td>
						  			</c:if>
						  			<c:if test="${ user.role_id == 9}">
						  				<td> Extended View  </td>
						  			</c:if>
						  			<td><c:out value="${formattedDate }"></c:out></td>
						  			<td class="ndisplay">
						  			<a href="${pageContext.request.contextPath}/admin/users/edit/${user.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
						  			</td>
<%-- 						  			<td><a href="${pageContext.request.contextPath}/admin/users/delete/${user.id }"><img id="logo" src="<c:url value="/resources/images/delete_icon.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a>
 --%>						  			
 								 <td><img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail delete_user" data-id="${user.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 								
 								</td>
						  		</tr>
						  
						  </c:forEach>
						 </c:if>
						 
					
					</table>
					
					
					</div>
				</div>
			</div>
		</div>
	</div>
    
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>
    