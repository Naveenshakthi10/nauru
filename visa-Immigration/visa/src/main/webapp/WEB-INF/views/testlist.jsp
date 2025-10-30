<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 
<!--main body part starts-->
       <div class="container">  
       
       
      <h1 align="center" style="color: grey">${message}</h1>       
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF VISA APPLICATIONS</h1>  	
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
				            
<%-- 				            <c:out value="${username.name}"></c:out>
 --%>				 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!-- <th class="ndisplay">Gender</th> -->
					
			        	  <tr><th>S.No</th><th>Passport No.</th><th>Name</th><th class="ndisplay">Father Name</th><th>Nationality</th><th class="ndisplay">Submitted On</th><th><select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                 <option value="/visa/visa/listapplications">All</option>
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
            </select></th>
         <th>   <select onchange="location = this.value;" style="border: none;color: #263C75 !important;" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/visa/listapplications_bystatus">All</option>
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	     
                           <option value="/visa/visa/listapplications_bystatus?officer=${username.name}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                            </select>
            
            </th>
            <th class="ndisplay">Edit</th><th class="ndisplay">View</th></tr>
            
          <%--   <c:forEach items="${persons}" var="person" varStatus="itr">
				<tr>
					<td>${offset + itr.index +1 }</td>
					<td>${person.name }</td>
					<td>${person.age }</td>
				</tr>
			</c:forEach>
						 applicantlist --%>  
						   <c:if test="${!empty persons}">
						   
						   
						   
						  <c:forEach items="${persons}" var="applicant" varStatus="itr">
				               
				               <c:if test="${!empty applicant.status }">
				                
				         	  	 	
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
				         	    	
				         	    <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
				         	    	
				         	    	
				               <fmt:formatDate value="${applicant.visainfo.request_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
				                	 <tr class="${rowColor}">  
				            	
				                    <td>${offset + itr.index +1 }</td>
				                	<td><c:out value="${applicant.passport_info.passport_num}"/></td>
				                	<%-- <td>${applicant.email }</td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.passport_info.first_name}"></c:out></td>
				                	<%-- <td class="ndisplay"><c:out value="${applicant.passport_info.gender}"></c:out></td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.passport_info.sur_name}"></c:out></td>
				                	<td><c:out value="${applicant.passport_info.nationality}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td>
				                	
					 
			            
			 	
							
				            
				                	
				                	 <c:choose>
				                		<c:when test="${applicant.status == 'cancelled' || applicant.status == 'Rejected' }">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when>
				                		
				                		<c:when test="${applicant.status == 'issued' }">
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
				                	
				                	
				                    <c:when test="${role.role_name=='clerk' && applicant.status=='pending_approval1'|| role.role_name=='clerk' && applicant.status=='pending_approval2'  }">
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		 
				                <%-- 		 
				                		 
				                      <c:when test="${role.role_name=='director' && applicant.status=='check' ||role.role_name=='director' && applicant.status=='geninvoice' ||role.role_name=='director' && applicant.status=='invoiced'  || role.role_name=='director' && applicant.status=='issue_visa' || role.role_name=='director' && applicant.status=='need_dtl_initial' || role.role_name=='director' && applicant.status=='need_dtl_final'   }">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                	 --%>
				                	
				     
				                		<c:when test="${ applicant.status == 'cancelled'   
				                		|| applicant.status == 'Rejected' ||  applicant.status == 'cancelled' || applicant.status == 'issued'  }">
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		<c:otherwise>
				                		<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${applicant.id }/${applicant.status}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:otherwise>
				                	</c:choose>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/view/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                </tr>
				                
				                </c:if>
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table>  
						
						<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/list" next="&raquo;" previous="&laquo;" /> 
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
    </tiles:putAttribute>
</tiles:insertDefinition>
