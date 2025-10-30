<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>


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
		  <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/search/list" method="post">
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
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/renewal/reevidencelistapplications_byofficer"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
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
       
         <%--  --%>
      <h1 align="center" style="color: grey">${message}</h1>       
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF REEVIDENCE APPLICATIONS</h1>  	
					<!-- <select name="forma" onchange="location = this.value;" style="float: right; margin-bottom: 40px">
 <option value="#">--Select Status--</option>
 <option value="/visa/visa/listapplications?status=issued">Issued</option>
 <option value="/visa/visa/listapplications?status=check">Check Eligibility</option>
 <option value="/visa/visa/listapplications?status=invoiced">Invoiced</option>
 <option value="/visa/visa/listapplications?status=pending_approval1">Pending Initial Approval</option>
 <option value="/visa/visa/listapplications?status=pending_approval2">Pending Final Approval</option>
 <option value="/visa/visa/listapplications?status=need_dtl_initial">Need Further Details Initial</option>
 <option value="/visa/visa/listapplications?status=need_dtl_final">Need Further Details Final</option>
 <option value="/visa/visa/listapplications?status=geninvoice">Generate invoice</option>
 <option value="/visa/visa/listapplications?status=cancelled">Cancelled</option>
 <option value="/visa/visa/listapplications?status=issue_visa">Issue visa</option>
 <option value="/visa/visa/listapplications?status=Rejected">Rejected</option>
      
</select>		 -->
					<br/>
					<br/>
							
							
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
				           <%--  <c:out value="${username.name}"></c:out> --%>
				 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!-- <th class="ndisplay">Gender</th> -->
					
		      <tr><th>S.No</th><th>Visa No.</th><th>New Passport No.</th><th>First Name</th><th>Surname</th><th>Nationality</th><th class="ndisplay">Submitted On</th><th><select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                 <option value="/visa/renewal/reevidencelistapplications_byofficer">All</option>
 <option value="/visa/renewal/reevidencelistapplications_byofficer?status=invoiced&officer=${off}">Invoiced</option>
 <option value="/visa/renewal/reevidencelistapplications_byofficer?status=pending_approval1&officer=${off}">Pending Approval</option>
 <option value="/visa/renewal/reevidencelistapplications_byofficer?status=geninvoice&officer=${off}">Generate invoice</option>
 <option value="/visa/renewal/reevidencelistapplications_byofficer?status=reevidence&officer=${off}">Issue Re-evidence</option>
  <option value="/visa/renewal/reevidencelistapplications_byofficer?status=reevidenced&officer=${off}">Reevidenced</option>
 <option value="/visa/renewal/reevidencelistapplications_byofficer?status=Rejected&officer=${off}">Rejected</option>
            </select></th>
         <th>     <select onchange="location = this.value;" style="border: none;color: #263C75 !important;" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/renewal/reevidencelistapplications_byofficer">All</option>
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	     
                           <option value="/visa/renewal/reevidencelistapplications_byofficer1?officer=${username.name}&status=${stat}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                            </select>
            
            </th>
            <th class="ndisplay">Edit</th><th class="ndisplay">View</th>
            <c:if test="${role.id == 6 || role.id == 5 || role.id == 4}"><th>Deactivate</th></c:if>
            </tr> <!-- <th>Extend</th> -->
						  
						<c:set var="offset" value="0"></c:set>
						   <c:if test="${!empty reevidence}">
						   
						  <!--  varStatus="itr" -->
						   
						  <c:forEach items="${reevidence}" var="applicant"  varStatus="itr">
				               				                	
				               <c:if test="${!empty applicant.status }">
				               
				         	  	 	
				         	    	<jsp:useBean id="yourNewMap"  class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="check" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="pending_approval1" value="Pending Approval"/>
									<c:set target="${yourNewMap}" property="geninvoice" value="Generate invoice"/>
									<c:set target="${yourNewMap}" property="invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
								    <c:set target="${yourNewMap}" property="issue_visa" value="Issue visa"/> 
									<c:set target="${yourNewMap}" property="issued" value="Issued"/> 
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Black Listed"/>
									<c:set target="${yourNewMap}" property="not_eligible" value="Not Eligible"/>
									<c:set target="${yourNewMap}" property="renewal" value="Renewal Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="rejected" value=" Rejected"/>
				         	   		<c:set target="${yourNewMap}" property="reevidence"  value="Issue Re-evidence"/>	
				         	   		<c:set target="${yourNewMap}" property="reevidenced" value=" Re-evidenced"/>
				         	  		<c:set target="${yourNewMap}" property="reevidence_check_eligibility" value="Check Eligibility"/>
				         	   		<c:set target="${yourNewMap}" property="rev_need_dtl" value="Need Further Details"/>
				         	   		
				         	    	
				         	    <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
				         	    	
				         	    	
				               <fmt:formatDate value="${applicant.create_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
				                	 <tr class="${rowColor}">  
				              
				              
	                                  
				                    <td>${offset+ itr.index +1 }</td>
				                    <td><c:out value="${applicant.visa_number}"></c:out> 
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<%-- <td>${applicant.email }</td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
<%-- 				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
 --%>				                	<td><c:out value="${applicant.nationality}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td>
				                	
				                	
				                	 <c:choose>
				                		<c:when test="${applicant.status == 'cancelled' || applicant.status == 'rejected' }">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when>
				                		
				                		<c:when test="${applicant.status == 'reevidenced' }">
				                			<td><span class="label label-success"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span></td>
				                		</c:when>
				                		
				                		<c:otherwise>
				                			<td> <span class="label label-default"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:otherwise>
				                	</c:choose>
				                	 
				                		 <!--  OFFICER_NAME --> <td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out>
			                                 
			                                 
			                                 
			                                 </td>
				                	
				                	
				                	<%-- <td class="ndisplay"><a href="/visa/edit/${applicant.id }"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                	<c:choose>
				                	
				                	
				                    <c:when test="${role.role_name=='clerk' && applicant.status=='pending_approval1'|| role.role_name=='clerk' && applicant.status=='pending_approval2' || role.role_name=='admin' && applicant.status=='pending_approval1' || role.role_name=='clerk' && applicant.status=='pending_approval2'}">
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		
				                		
				                		
				                	  <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                		 
				              
				     
				                		<c:when test="${applicant.status == 'rejected' ||  applicant.status == 'cancelled' || applicant.status == 'reevidenced'  }">
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		<c:otherwise>
				                		<%-- <td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/reevidence/checkavailability/directorapproval/${applicant.id }/${applicant.status}/${applicant.applicant_id}?visaid=${applicant.visaid }&passid=${applicant.passid}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                		<td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/reevidence/checkavailability/get/requests/${applicant.id }/${applicant.status}/${applicant.applicant_id}?visaid=${applicant.visaid }&passid=${applicant.passid}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:otherwise>
				                	</c:choose>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/reevidence/checkavailability/view/${applicant.id }/${applicant.applicant_id}?visaid=${applicant.visaid}&passid=${applicant.passid}"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<%--  <td>
				                <c:if test="${applicant.visainfo.apply_type == 2 }">
				                	<a href="${pageContext.request.contextPath}/arrival/onarrival/extend/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/extend.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
				                	</c:if></td> --%>
				            <!--   </td> -->
				            
				             <c:if test="${role.id == 4 || role.id == 5}"> 
				                 <c:if test="${applicant.renewal == false}">
				                <td>	 </td></c:if> 
				                <c:if test="${applicant.renewal == true}">
				                	<td><img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>
				            
				               <c:if test="${role.id == 6 }"> 
				                <c:if test="${applicant.renewal == false}">
				                <td>	<img id="logo" data-id="${applicant.visaid}" src='<c:url value="/resources/images/deactivate.png"></c:url>' class="img-thumbnail logo_deactivate" alt="abc" width="30" height="30"/>
				               </td></c:if>
				                <c:if test="${applicant.renewal == true}">
				                	<td><img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>
				           
				            
				            
				                </tr>
				                </c:if> 
				                
				                
				                
				             				                
				               
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table> 
						<%-- 
							<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/listapplications" next="&raquo;" previous="&laquo;" />    --%>
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
    </tiles:putAttribute>
</tiles:insertDefinition>
