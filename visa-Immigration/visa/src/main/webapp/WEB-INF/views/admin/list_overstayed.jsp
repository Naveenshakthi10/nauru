<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
     <div class="container search_container"> 
    <div style="width:100%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" >
		  <form:form action="${pageContext.request.contextPath}/admin/overstayed/search/list" method="post">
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
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/admin/list/overstayed"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
		       	 </c:if>
		      </div>
		     </div>
		     
		     </form:form>	
		  </div>
		  </div>
  	</div>
  	</div>
	</div> 
    
    
    <!--main body part starts-->
    <div class="container">  	 
        <div class="maindiv">  
        
      
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		      
		          <div class="tbll">
					<h1>OVERSTAYED VISITORS</h1>   <a href="/visa/admin/check/cronjob"> Refresh </a> 
					
					<br/>
					<br/>
					<table class="table table-striped table-hover table-responsive table-condensed "> 
					
					<tr>
						<th>Passport Number</th>
						<th>First Name</th>
						<th>Surname</th>
						<th>Nationality</th>
						<th>Visa Number</th>
						<th>Expired Date</th>
						<th> Status</th>
						<th>Edit </th>
						<th>View </th>
					</tr>
					
					    <c:if test="${empty listOverstay1 }">
						<c:if test="${!empty listOverstay}">
							<c:forEach items="${listOverstay }" var="list">
							
								<fmt:formatDate value="${list.visa.expiry_date}" var="formattedDate"
                                type="date" pattern="dd-MMM-yyyy" />
								<tr>
								
									<td>${list.passport.passport_num }</td>
									<td>${list.passport.first_name }</td>
									<td>${list.passport.sur_name }</td>
									<td>${list.passport.nationality }</td>
									<td>${list.visa.visa_number }</td>
									<td>${formattedDate }</td>
									<c:if test="${list.overstay.status == 0 }">
										<td> Overstayed</td>
									</c:if>
									
									<c:if test="${list.overstay.status == 1 }">
										<td> Active </td>
									</c:if>
									
									<c:choose>
										<c:when test="${list.overstay.status == 1 }">
											<td class="ndisplay"><a href=""><img id="logo" src='<c:url value="/resources/images/disabled.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
										</c:when>
										
										<c:otherwise>
											<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/overstayed/edit/${list.overstay.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
										</c:otherwise>
									</c:choose>
									
									<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/overstayed/view/${list.overstay.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
									
								</tr>
							
							</c:forEach>
						
						
						</c:if>
						</c:if>
						
						
						<c:if test="${!empty listOverstay1}">
							<c:forEach items="${listOverstay1}" var="list">
							
								<fmt:formatDate value="${list.expiry_date}" var="formattedDate"
                                type="date" pattern="dd-MMM-yyyy" />
								<tr>
								
									<td>${list.passport_num }</td>
									<td>${list.first_name }</td>
									<td>${list.sur_name }</td>
									<td>${list.nationality }</td>
									<td>${list.visa_number }</td>
									<td>${formattedDate }</td>
									<c:if test="${list.status == 0 }">
										<td> Overstayed</td>
									</c:if>
									
									<c:if test="${list.status == 1 }">
										<td> Active </td>
									</c:if>
									
									<c:choose>
										<c:when test="${list.status == 1 }">
											<td class="ndisplay"><a href=""><img id="logo" src='<c:url value="/resources/images/disabled.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
										</c:when>
										
										<c:otherwise>
											<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/overstayed/edit/${list.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
										</c:otherwise>
									</c:choose>
									
									<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/overstayed/view/${list.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
									
								</tr>
							
							</c:forEach>
						
						
						</c:if>
					
		<%-- 				<c:if test="${!empty listall}">
						  <c:forEach items="${listall}" var="blacklist">
						  
						  
						    <fmt:formatDate value="${blacklist.deportletter_issueddate}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
                                
                                 <fmt:formatDate value="${blacklist.deportation_date}" var="formattedDate1" 
                                type="date" pattern="dd-MMM-yyyy" />
                                
                                
						  	<tr>
						  		<td><c:out value="${blacklist.passport_num}"></c:out></td>
						  		<td><c:out value="${blacklist.surname }"></c:out></td>
						  		<td><c:out value="${blacklist.firstName }"></c:out></td>
						  		<td><c:out value="${blacklist.nationality}"></c:out></td>
						  		<td><c:out value="${formattedDate}"></c:out></td>
						  		<td><c:out value="${formattedDate1}"></c:out></td>
						  		<td><c:out value="${blacklist.deported_reason }"></c:out></td>
						  		<c:if test="${blacklist.status==0}">
						  		<td><c:out value="Deported"></c:out></td>
						  		</c:if>
						  		<c:if test="${blacklist.status==1}">
						  		<td><c:out value="Active"></c:out></td>
						  		</c:if>
						  		<c:if test="${blacklist.status==0}">
						 		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin//deported/edit/${blacklist.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
						  		</c:if>
						  		<c:if test="${blacklist.status==1}">
								<td class="ndisplay"><a href=""><img id="logo" src='<c:url value="/resources/images/disabled.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>						  		
								</c:if>
						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/deported/view/${blacklist.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
						  		<c:if test="${!empty blacklist.file_name  }">
						  			<td><a href="#"  data-toggle="modal" data-target="#myModal_${blacklist.id }"> <!-- View Image --> <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a></td>
						  		</c:if>
						  		
						  	</tr>
						  
						  <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						  
						  		<div class="modal fade" id="myModal_${blacklist.id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="${pageContext.request.contextPath}/resources/images/${blacklist.file_name }" id="imagepreview_${blacklist.id}" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  
						  </c:forEach>
						 </c:if> --%>
						 
					
					</table>
					
					
					</div>
					</br>
					<hr>
					<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/admin/list/overstayed" next="&raquo;" previous="&laquo;" />  
			    </div>
            </div>
        </div>
       
    </div>  
    <!--main body part**ends-->
    

    
	</tiles:putAttribute>
</tiles:insertDefinition>
    