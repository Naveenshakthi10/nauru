 <%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
        <!--main body part starts-->
     <div class="container search_container"> 
    <div style="width:108%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" >
		  <form:form action="${pageContext.request.contextPath}/cancel/search/list" method="post">
		     <div class="col-sm-12" >
		      <div class="input-group search_filter_inputgroup" >
		       <input id="table_filter" type="text" value="${searchValue }" class="form-control search_filter_inputfield" name="searchValue" aria-label="Text input with segmented button dropdown" placeholder="Passport Number / First Name / Surname / Visa Number">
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
		        <button id="searchBtn" type="submit" class="btn btn-secondary btn-search search_filter_searchbtn" ></span> <span class="label-icon" >Search</span></button><!-- <span class="glyphicon glyphicon-search" >&nbsp; -->
		        <c:if test="${!empty searchValue }">
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/visa/cancel/listapplications"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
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
        <div class="maindiv" style="width:108%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF VISA CANCELLATION</h1>  
					<br/>
					<br/>
					
					
					    <table  class="table table-striped table-hover table-responsive table-condensed ">  
						    <tr>
						    
						      <th>S.No</th><th>Visa No.</th> <th>Passport No.</th><th>First Name</th><th>Surname</th><th class="ndisplay">Nationality</th>
							  <th class="ndisplay">Submitted On</th>							 
							  <!-- <th class="ndisplay">Expiry Date</th> -->
							  <th class="ndisplay">Visa Cancellation Date</th>
							 <th><select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                 <option value="/visa/visa/cancel/listapplications?visaid=${visaid}&passid=${passid}">All</option>
              	 <option value="/visa/visa/cancel/listapplications?cstatus=pending_approval&visaid=${visaid}&passid=${passid}&officer=${off}">Pending Approval</option>
             	 <option value="/visa/visa/cancel/listapplications?cstatus=cancelled&visaid=${visaid}&passid=${passid}&officer=${off}">Visa Cancelled</option>
 				 <option value="/visa/visa/cancel/listapplications?cstatus=Rejected&visaid=${visaid}&passid=${passid}&officer=${off}">Rejected</option>
		 

            </select></th><th>   <select onchange="location = this.value;" style="border: none;color: #263C75 !important;" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/visa/cancel/listapplications_byofficer">All</option>
						   
						   
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	     
                           <option value="/visa/visa/cancel/listapplications_byofficer?officer=${username.name}&visaid=${visaid}&passid=${passid}&status=${stat}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                           
            </select>   </th>
							  <th class="ndisplay">Edit</th>
							  <th class="ndisplay">View</th>
							   <%-- <c:if test="${role.id == 6 || role.id == 5 || role.id == 4}"><th>Deactivate</th></c:if> --%>
							</tr>  
							<c:set var="offset" value="0"></c:set>
							<c:if  test="${!empty cancellist}" >
							
							<c:set value="${visaid}" var="pvisaid"></c:set>
							<c:set value="${passid}" var="ppassid"></c:set>
							
							<c:forEach items="${cancellist}" var="applicant" varStatus="itr">
						
							
							<c:if test="${empty pvisaid }">
							<c:set value="${applicant.visa_id }" var="visaid"></c:set>
							</c:if>
							<c:if test="${empty ppassid }">
							<c:set value="${applicant.passport_id }" var="passid"></c:set> 
							</c:if>
							<c:if test="${! empty applicant.status }">
							
							<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
							<c:set target="${yourNewMap}" property="pending_approval" value="Pending Approval"/>
							<c:set target="${yourNewMap}" property="Rejected" value="Rejected"/>
							<c:set target="${yourNewMap}" property="cancelled" value="Visa Cancelled"/>
							<c:set target="${yourNewMap}" property="need_dtl" value="Need Further Details"/>
									
              						<fmt:formatDate value="${applicant.create_date}" var="formattedDate" 
                type="date" pattern="dd-MMM-yyyy" />
                 <fmt:formatDate value="${applicant.expiry_date}" var="formattedDate1" 
                type="date" pattern="dd-MMM-yyyy" />
                 <fmt:formatDate value="${applicant.cancelled_date}" var="formattedDate2" 
                type="date" pattern="dd-MMM-yyyy" />
              						 <tr class="${rowColor}"> 
              						  
              						<td>${offset + itr.index +1 }</td>
              						<td><c:out value="${applicant.visa_number}"/></td>
                					<td><c:out value="${applicant.passport_num}"/></td>
				                	<td><c:out value="${applicant.first_name}"/></td>
				                	<td><c:out value="${applicant.sur_name}"/></td>
				                	<td><c:out value="${applicant.nationality}"/></td>
				                	
				                	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td>
<%-- 				                	<td class="ndisplay"><c:out value="${formattedDate1}"></c:out></td>
 --%>				                	
				                	<td class="ndisplay"><c:out value="${formattedDate2}"></c:out></td>
				                
				                	<%-- <c:out value="${applicant.officer_name}"></c:out> --%>
				                	<c:choose>
				                		<c:when test="${applicant.status == 'Rejected'  }">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when>
				                		
				                		<c:when test="${applicant.status == 'cancelled' }">
				                			<td><span class="label label-success"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span></td>
				                		</c:when> 
				                		
				                		<c:otherwise>
				                			<td> <span class="label label-default"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:otherwise>
				                	</c:choose>

				 <!--  OFFICER_NAME --> <td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out></td>
				                	
				                	<c:choose>
				                	
				                	
				                    <c:when test="${role.role_name=='clerk' && applicant.status=='pending_approval'|| role.role_name=='admin' && applicant.status=='pending_approval'}">
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                	
				                	
				                	  <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                		 
				                		
				             
				          
				                		<c:when test="${ applicant.status == 'cancelled' || applicant.status=='Rejected'}">
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		<c:otherwise><%-- <c:out value="${applicant.cid }"></c:out> --%>
				                		<%-- <td class="ndisplay"><a href="${pageContext.request.contextPath}/cancel/application/${applicant.cid }/${applicant.status}/${applicant.id}?visaid=${visaid}&passid=${passid}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                		<td class="ndisplay"><a href="${pageContext.request.contextPath}/cancel/get/requests/${applicant.cid }/${applicant.status}/${applicant.aid}?visaid=${visaid}&passid=${passid}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:otherwise>
				                	</c:choose>
<%-- 				                	<c:out value="${applicant.id }"></c:out>
 <c:out value="${applicant.cid }"></c:out>
--%>
<%-- <c:out value="${applicant.cid}"></c:out>			                			
<c:out value="${applicant.aid}"></c:out> --%>		                	
				                <td class="ndisplay"><a href="${pageContext.request.contextPath}/cancel/view/${applicant.cid}/${applicant.aid}?visaid=${visaid}&passid=${passid}"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
								 <%--  <c:if test="${role.id == 4 || role.id == 5}"> 
				                <c:if test="${applicant.renewal == false}">
				                <td>	
				               </td></c:if> 
				                <c:if test="${applicant.renewal == true}">
				                	<td><img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>	
							
				                <c:if test="${role.id == 6 }"> 
				                <c:if test="${applicant.renewal == false && applicant.status != 'cancelled'}">
				                <td>	<img id="logo" data-id="${applicant.visa_id}" src='<c:url value="/resources/images/deactivate.png"></c:url>' class="img-thumbnail logo_deactivate" alt="abc" width="30" height="30"/>
				               </td></c:if>
				                <c:if test="${applicant.renewal == true || applicant.status == 'cancelled'}">
				                	<td><img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>
				            --%>
						
						</tr>
						
						</c:if>
						
							</c:forEach>
							</c:if>
							
					

						</table>   
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
     </tiles:putAttribute>
</tiles:insertDefinition>
 