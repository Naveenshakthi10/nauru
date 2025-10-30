<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    <!--main body part starts-->
   <!--  advanced serach -->
   <div class="container search_container"> 
    <div style="width:100%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" >
		  <form:form action="${pageContext.request.contextPath}/admin/search/list" method="post">
		     <div class="col-sm-12" >
		      <div class="input-group search_filter_inputgroup" >
		       <input id="table_filter" type="text" value="${searchValue }" class="form-control search_filter_inputfield" name="searchValue" aria-label="Text input with segmented button dropdown" placeholder="Passport Number / First Name / Surname / Visa Number" >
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
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/admin/list/deactivated"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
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
       
       
      <h1 align="center" style="color: grey">${message}</h1>       
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		      
		    
		    
			    <div class="tbll">
					<h1>LIST OF DEACTIVATED VISA</h1>  	
					
					<br/>
					<br/>
							
						
							
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
<%-- 				            <c:out value="${username.name}"></c:out>
 --%>				 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!-- <th class="ndisplay">Gender</th>  -->
					
		    <tr><th>Visa No.</th><th>Passport No.</th><th>First Name</th><th class="ndisplay">Surname</th><th>Nationality</th><!-- <th class="ndisplay">Submitted On</th> --> <th><%--<select onchange="location = this.value;"  style="border: none;color: #263C75 !important;" id="list_status" > 
                 <option value="#">Status</option>
                 <option value="/visa/visa/listapplications">All</option>
                <option value="/visa/visa/listapplications?status=issued&officer=${off}">Issued</option>
              <option value="/visa/visa/listapplications?status=check&officer=${off}">Check Eligibility</option>
 <option value="/visa/visa/listapplications?status=invoiced&officer=${off}">Invoiced</option>
 <option value="/visa/visa/listapplications?status=pending_approval1&officer=${off}">Pending Initial Approval</option>
 <option value="/visa/visa/listapplications?status=pending_approval2&officer=${off}">Pending Final Approval</option>
 <option value="/visa/visa/listapplications?status=need_dtl_initial&officer=${off}">Need Further Details Initial</option>
 <option value="/visa/visa/listapplications?status=need_dtl_final&officer=${off}">Need Further Details Final</option>
 <option value="/visa/visa/listapplications?status=geninvoice&officer=${off}">Generate invoice</option>
 <option value="/visa/visa/listapplications?status=cancelled&officer=${off}">Cancelled</option>
 <option value="/visa/visa/listapplications?status=issue_visa&officer=${off}">Issue visa</option>
 <option value="/visa/visa/listapplications?status=Rejected&officer=${off}">Rejected</option>
            </select> --%>
            
         Status</th>
      <%--    <th>   <select onchange="location = this.value;"  style="border: none;color: #263C75 !important;" id="list_officer" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/visa/listapplications_bystatus">All</option>
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
                           <option value="/visa/visa/listapplications_bystatus?officer=${username.name}&status=${stat}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                            </select>
            
            </th> --%>
         <c:if test="${ sessionScope.ROLEID != 8 }">   <th class="ndisplay">Edit</th>  </c:if> <!-- <th class="ndisplay">View</th> --><!-- <th>Extend</th> --></tr>
						  
						   <c:if test="${!empty applicantlist}">
						   
						   
						   
						  <c:forEach items="${applicantlist}" var="applicant" varStatus="itr">
				              
				              <%--  <c:if test="${!empty applicant.status }">
				                
				         	  	 	
				         	    	<jsp:useBean id="yourNewMap"  class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="check" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="pending_approval1" value="Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="need_dtl_initial" value="Need Further Details"/>
									<c:set target="${yourNewMap}" property="need_dtl_final" value="Need Further Details"/>
									<c:set target="${yourNewMap}" property="geninvoice" value="Generate invoice"/>
									<c:set target="${yourNewMap}" property="invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
								    <c:set target="${yourNewMap}" property="pending_approval2" value="Pending Final Approval"/>
								    <c:set target="${yourNewMap}" property="issue_visa" value="Issue visa"/> 
									<c:set target="${yourNewMap}" property="issued" value="Issued"/> 
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Black Listed"/>
									<c:set target="${yourNewMap}" property="not_eligible" value="Not Eligible"/>
									<c:set target="${yourNewMap}" property="renewal" value="Renewal Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="Rejected" value=" Rejected"/>
				         	     --%>	
				         	   <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
				         	    	
				         	    	
				               <fmt:formatDate value="${applicant.create_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
				                	 <tr class="${rowColor}">  
				              
				              <c:choose>
				              <c:when test="${empty applicant.visa_number}" >
				              <c:set var="visano" value="None"></c:set>
				              </c:when>
				              <c:otherwise>
				              <c:set var="visano" value="${applicant.visa_number}"></c:set>
				              </c:otherwise>
	                             </c:choose> 
				                    <%-- <td>${offset + itr.index +1 }</td> --%>
				                    <td>${visano}</td>
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                	<%-- <td class="ndisplay"><c:out value="${applicant.passport_info.gender}"></c:out></td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
				                	<td><c:out value="${applicant.nationality}"></c:out></td>
				                <%-- 	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td> --%>
				                	
					 
			            
			 	
							
				            
				                	
				                	 <c:choose>
				                		<c:when test="${applicant.renewal ==1}">
				                			<td> <span class="label label-danger"> <c:out value="Deactivated"></c:out> </span> </td>
				                		</c:when>
				                		
				                		
				                	</c:choose>
				                	 
				                		 <!--  OFFICER_NAME --> <%-- <td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out>
			                                 </td> --%>
				                     <c:if test="${ sessionScope.ROLEID != 8 }"> 
				                	<c:choose>
				                	
				              		 
				                      <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				     
				                		<c:when test="${ applicant.renewal == 1 }">
				                		<td class="ndisplay"><a class="dis_right"><img id="logo" data-id="${applicant.visa_id}" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail logo_click" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                	
				                	</c:choose>
				                	</c:if>
				                	<%-- <td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/view/${applicant.visa_id}"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	 <td> --%>
				               <%--  <c:if test="${applicant.visainfo.apply_type == 2 && role.id != 8 && role.id != 9 && role.id != 7 }">
				                	<a href="${pageContext.request.contextPath}/arrival/onarrival/extend/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/extend.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
				                </c:if>  --%>
				                </td>
				                </tr>
				                
				               <%--  </c:if> --%>
				                
				               
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table> 
						
							<%-- <tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/listapplications" next="&raquo;" previous="&laquo;" />    --%>
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
    </tiles:putAttribute>
</tiles:insertDefinition>