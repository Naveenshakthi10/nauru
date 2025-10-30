<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF COUNTRIES</h1>  
					
					<br/>
					<br/>
					
					
			<div class="container">
	<div class="row">
<!-- 		<label style="padding-left:10px;  color: #263c75" >Search Country</label>
 -->	
 	    <div class="new"><label style="padding-left:10px;  color: #263c75" >Search Country</label></div>
  <div id="search_error" class="error_cus"  style=" margin-left:12px; color: red;" align="left"  >Enter Country</div>
		
        <div class="search_con">
<input type="text" class="form-control input-sm" maxlength="64" placeholder="Enter Country" />
 <button type="submit" class="btn btn-primary btn-sm" id="search_button_con" style="margin-right: 10px">Search</button>
  
</div>
  <div class="span3">
            <div class="btn-group" data-toggle="buttons-radio">
                <button class="btn active btn-sm" id="all">All</button>
            </div>
        </div>
	</div>
</div>
<br>
<br>
					
					<table class="table table-striped table-hover table-responsive table-condensed " > 
					
					<tr>
						<th> Country </th>
						<th> Country Code </th>
						<th class="ndisplay"> Visa Required </th>
						<th>  On Arrival </th>
						<th> Edit </th>
					</tr>
					
					
					<tbody>
					
					
						<c:if test="${!empty countries}"   >
						
						
							<c:forEach items="${countries}" var="country"  >
								<tr>	
									<td>${country.country }</td>
									<td>${country.country_code }</td>
									<td>
									<c:if test="${country.is_visarequired == 1 }">
										Yes
									</c:if>
									<c:if test="${country.is_visarequired == 0 }">
										No
									</c:if>
									</td>
									<td>
									<c:if test="${country.is_arrival == 1 }">
										Yes
									</c:if>
									<c:if test="${country.is_arrival == 0 }">
										No
									</c:if>
									</td>
									<td class="ndisplay">
										<a href="${pageContext.request.contextPath}/admin/countries/edit/country/${country.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
									</td>
								</tr>
							</c:forEach>
						</c:if>
					</tbody>
					
					</table>
																
					
					
					</div>
				</div>
			</div>
		</div>
	</div>
    
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>
    