<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    
    <!--main body part starts-->
    <div class="container">  	 
        <div class="maindiv">  
        
      
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		      
		          <div class="tbll">
					<h1> MANAGE FLIGHTS </h1>  
					
					<br/>
					<br/>
					<table class="table table-striped table-hover table-responsive table-condensed "> 
					
					<tr>
						<th> Flight Number </th>
						<th> Flight Name </th>
						<th> Type</th>
						<th> Edit </th>
						<th> Delete </th>
					</tr>
						<c:if test="${!empty flights}">
						  <c:forEach items="${flights}" var="flight">
						  	<tr>
						  		<td><c:out value="${flight.flight_no }"></c:out></td>
						  		<td><c:out value="${flight.flight_name }"></c:out></td>
						  		<td>
						  			<%-- <c:out value="${flight.type}"></c:out> --%>
						  			<c:if test="${flight.type == 0 }">
						  				Incoming
						  			</c:if>
						  			<c:if test="${flight.type == 1 }">
						  				Outgoing
						  			</c:if>
						  		</td>
						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/flight/edit/${flight.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
<%-- 						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/flight/delete/${flight.id }"><img id="logo" src='<c:url value="/resources/images/delete_icon.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
 --%>							
 							 <td><img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail delete_flight" data-id="${flight.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 								
 
 						  	</tr>
						  
						  		
						  
						  </c:forEach>
						 </c:if>
						
						 
						 
						 
					
					</table>
					
					
					</div>
					</br>
					<hr>
		    
			    <div class="tbll">
					<h1> ADD FLIGHT</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/admin/flights" method="post" commandName="flightsinfo">  
					    <div class="form-class-nw" >
						 
						 
						 
						  <div id="flightnum_error" class="error_cus" style="color: red;" align="center">Enter Flight Number.</div>
						 
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="flight_no"> Flight Number </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="flight_no"  path="flight_no"/></div> 
						    </div> 
                      
						    <div id="flightname_error" class="error_cus" style="color: red;" align="center"> Enter Flight Name</div>
						    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="flight_no"> Flight Name </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="flight_name"  path="flight_name"/></div> 
						    </div>
						    
						    <form:hidden path="" id="visa-type" value="business"/>
						    
						    <div id="flighttype_error" class="error_cus" style="color: red;" align="center"> Select Type</div>
						    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="type"> Type </label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="flight_type" path="type">
							    <form:option value="no" >select</form:option> 
							    <form:option value="0"> InComing </form:option>
							    <form:option value="1"> Outgoing </form:option>
							 </form:select></div>  
						  </div> 
						    
				
						    
						 
						  <br/>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="flight_submit"> Save </button>
							  <a href="${pageContext.request.contextPath}/admin/flights" class="btn btn-primary rectborder" > Cancel </a>
						    </div>
						    </div>
						</form:form>				
			    </div> 
			    </div>
            </div>
        </div>
       
    </div>  
    <!--main body part**ends-->
    

    
	</tiles:putAttribute>
</tiles:insertDefinition>
    