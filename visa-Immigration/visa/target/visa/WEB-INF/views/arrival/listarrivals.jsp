<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 <!--main body part starts-->
      <div class="container search_container"> 
    <div style="width:100%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" >
		  <form:form action="${pageContext.request.contextPath}/arrival/search/list" method="post">
		     <div class="col-sm-12" >
		      <div class="input-group search_filter_inputgroup" >
		       <input id="table_filter" type="text" value="${searchValue }" class="form-control search_filter_inputfield" name="searchValue" aria-label="Text input with segmented button dropdown" placeholder="Passport Number / First Name / Surname" >
		       <div class="input-group-btn search_filter_inputgroupbtn" >
		        <div class="form-group">
		      <select class="selectpicker form-control" id="filterBy" name="filterBy">
		      		<c:forEach var="search" items="${searchList}">
		      				<c:choose>
		      					<c:when test="${filterBy == search.key }">
		      						<option value="${search.key }" selected="selected"> ${search.value }</option>
		      					</c:when>
		      					<c:otherwise>
		      						<option value="${search.key }"> ${search.value }</option>
		      					</c:otherwise>
		      				</c:choose>
					</c:forEach>
		      </select>
		    </div>
		    </div>
		        <button id="searchBtn" type="submit" class="btn btn-secondary btn-search search_filter_searchbtn" ><span class="label-icon" >Search</span></button><!-- <span class="glyphicon glyphicon-search" >&nbsp;</span>  -->
		        <c:if test="${!empty searchValue }">
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/arrival/list"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
		       	 </c:if>
		      </div>
		     </div>
		     
		     </form:form>	
		  </div>
		  </div>
  	</div>
  	</div>
	</div> 
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>PASSENGER LIST</h1>  
					<br/>
					<br/>
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
						  <tr>
						      <!-- <th>Visa No.</th> -->
							  <th>Passport No.</th>
							  <th>Name</th>
							  <!-- <th class="ndisplay">Gender</th> -->
							<!--   <th class="ndisplay">Father Name</th> -->
							  <th>Nationality</th>
							  <th class="ndisplay">Submitted On</th>
							 <th><select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                   <option value="/visa/arrival/list">All</option>
                <option value="/visa/arrival/list?Status=approved">Immigration Cleared</option>
                <!-- <option value="/visa/arrival/list?Status=inprogress">In Progress</option> -->
                <option value="/visa/arrival/list?Status=onhold">On hold</option>
                <option value="/visa/arrival/list?Status=rejected">Rejected</option>
               <option value="/visa/arrival/list?Status=override">Override</option> </select></th> 

							  <!-- <th class="ndisplay">Edit</th>
							  <th class="ndisplay">View</th> -->
							  <th> Flight Code</th>
							  <th> Travel type </th>
							  <th> View </th>
							  <!-- <th> Issue Visa </th> -->
							  <th> Edit </th>
							  <c:if test="${role.id==5 || role.id==6}">
							  <th>Delete</th></c:if>
							</tr> 
							<c:forEach items="${arrivals}" var="arrival">
							
							<c:if test="${arrival.delete_id !=1}">
							
							
							 <fmt:formatDate value="${arrival.created_date }" var="formattedDate" 
                type="date" pattern="dd-MMM-yyyy" />
							
									<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<c:set target="${yourNewMap}" property="inprogress" value="InProgress"/>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="overstayed" value="Over Stayed"/>
									<c:set target="${yourNewMap}" property="override" value="Override"/>
									
									
								<tr>
								<%-- <td>${arrival.id}</td> --%>
								<td>${arrival.passport_num }</td>
							   <td>${arrival.name }</td>
							  <!--  <td class="ndisplay">Male</td> -->
							   <!-- <td class="ndisplay">Jack</td> -->
							   <td>${arrival.nationality }</td>
							   <td class="ndisplay">${formattedDate }</td>
							   <td><c:out value="${yourNewMap[arrival.status]}"></c:out></td>
							  <%--  <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
							   <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
							   <td> ${arrival.flight_num } </td>
							   <c:choose>
							   	<c:when test="${arrival.type == 0 }">
							   		<td> InComing </td>
							   	</c:when>
							   	<c:when test="${arrival.type == 1 }">
							   		<td> OutGoing </td>
							   	</c:when>
							   </c:choose>
							   <td class="ndisplay"><a href="${pageContext.request.contextPath}/arrival/passengerlist/view/${arrival.id }"><img id="logo" src="/visa/resources/images/view.png" class="img-thumbnail" alt="abc" width="30" height="30"></a></td>
							   <%-- 	<td class="ndisplay">
							   <c:if test="${arrival.status == 'inprogress' }">
							   <a href="passengerlist/issuevisa/${arrival.id }"><img id="logo" src="/visa/resources/images/icon_onarrival.png" class="img-thumbnail" alt="abc" width="30" height="30"></a>
							   </c:if>
							   </td> --%>
							    <td class="ndisplay">
						  
							   	<%-- <a href="passengerlist/edit/onhold/${arrival.id }"><img id="logo" src="/visa/resources/images/edit.png" class="img-thumbnail" alt="abc" width="30" height="30"></a> --%>
							   	<c:choose>
							  
							   	<%-- 	 	<c:when test="${role.id == 8 || role.id == 9 || role.id == 7 || role.id == 4}" >
							   			<a href="#"><img id="logo" src="/visa/resources/images/disabled.png" class="img-thumbnail" alt="abc" width="30" height="30"></a>
							   		 	</c:when>
							   	 --%>
							   	<c:when test="${(arrival.status == 'onhold' || arrival.status == 'override') && ( empty arrival.documentupload)}">
							   			<a href="${pageContext.request.contextPath}/arrival/passengerlist/edit/onhold/${arrival.id}"><img id="logo" src="/visa/resources/images/edit.png" class="img-thumbnail" alt="abc" width="30" height="30"></a>
							   		</c:when>
							   		<c:otherwise>
							   			<a href="#"><img id="logo" src="/visa/resources/images/disabled.png" class="img-thumbnail" alt="abc" width="30" height="30"></a>
							   		</c:otherwise>
							   	</c:choose>
							   
							   </td>
							 <!--   delete -->
							 <c:if test="${role.id==5 || role.id==6 }">
							   <td class="ndisplay"><img id="logo" src="/visa/resources/images/delete_icon.png" class="img-thumbnail delete_passenger" data-id="${arrival.id}" alt="abc" width="30" height="30"></a></td>
							   </c:if>
							   
							   
								</tr>
							
							</c:if>
							</c:forEach> 
							
							
							
		

						</table>   
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 </tiles:putAttribute>.
</tiles:insertDefinition>