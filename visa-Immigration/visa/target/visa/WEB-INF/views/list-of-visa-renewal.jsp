<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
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
		  <form:form action="${pageContext.request.contextPath}/renewal/search/list" method="post">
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
		        <button id="searchBtn" type="submit" class="btn btn-secondary btn-search search_filter_searchbtn" ></span> <span class="label-icon" >Search</span></button><!-- <span class="glyphicon glyphicon-search" >&nbsp; -->
		        <c:if test="${!empty searchValue }">
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/visa/renewal/listapplications"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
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
        <div class="maindiv" style="width:108%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>LIST OF VISA RENEWAL APPLICATIONS</h1>  
					<br/>
					<br/>
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!--   <tr><th>Passport No.</th><th>Name</th><th class="ndisplay">Gender</th><th class="ndisplay">Father Name</th><th>Nationality</th><th class="ndisplay">Submitted On</th><th>Status</th><th class="ndisplay">Edit</th><th class="ndisplay">View</th></tr>
						   -->
						    <tr>
						      <th>S.No</th>
						      <th>Visa No.</th>
							  <th>Passport No.</th>
							  <th>First Name</th>
							  <th>Surname</th>
							  <th>Nationality</th>
							  <th class="ndisplay">Submitted On</th>
							 <!--  <th>Extension Duration</th> -->
							  <th class="ndisplay">Visa Renewed Date</th>
							 <!--  <th class="ndisplay">Visa Expiry Date</th> -->
							  <th><select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                 <option value="/visa/visa/renewal/listapplications">All</option>
               <option value="/visa/visa/renewal/listapplications?status=renewed&officer=${off}">Renewed</option>
              <option value="/visa/visa/renewal/listapplications?status=check_eligibility&officer=${off}">Check Eligibility</option>
 <option value="/visa/visa/renewal/listapplications?status=re_invoiced&officer=${off}">Invoiced</option>
 <option value="/visa/visa/renewal/listapplications?status=re_dirapproval1&officer=${off}">Pending Initial Approval</option>
 <option value="/visa/visa/renewal/listapplications?status=re_dirapproval2&officer=${off}">Pending Final Approval</option>
 <option value="/visa/visa/renewal/listapplications?status=need_dtl_initial&officer=${off}">Need Further Details Initial</option>
 <option value="/visa/visa/renewal/listapplications?status=need_dtl_final&officer=${off}">Need Further Details Final</option>
 <option value="/visa/visa/renewal/listapplications?status=re_geninvoice&officer=${off}">Generate invoice</option>
 <option value="/visa/visa/renewal/listapplications?status=cancelled&officer=${off}">Cancelled</option>
 <option value="/visa/visa/renewal/listapplications?status=re_renew_visa&officer=${off}">Renew Visa</option>
 <option value="/visa/visa/renewal/listapplications?status=Rejected&officer=${off}">Rejected</option>
 
            </select></th>
            
              <th>   <select onchange="location = this.value;" style="border: none;color: #263C75 !important;" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/renewal/listapplications_byofficer">All</option>
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	     
                           <option value="/visa/renewal/listapplications_byofficer?officer=${username.name}&status=${stat}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                            </select>
            
            </th>
            
            
							  <th class="ndisplay">Edit</th>
							  <th class="ndisplay">View</th>
							  <c:if test="${role.id == 6 || role.id == 5 || role.id == 4}"><th>Deactivate</th></c:if>
							</tr>  
							
							
						
							
							
							<!-- renewallist -->
							<c:set var="offset" value="0"></c:set>
							 <c:if test="${!empty renewallist}">
						   
						  <c:forEach items="${renewallist}" var="applicant" varStatus="itr">
				           
				               <c:if test="${! empty applicant.status }">
				               
				                
				               <%-- 	<c:out value="${applicant.visa_number}"/>  --%>
				         	  	 	
				         	    	<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									
									<c:set target="${yourNewMap}" property="check_eligibility" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="re_dirapproval1" value="Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="re_geninvoice" value="Generate Invoice"/>
									<c:set target="${yourNewMap}" property="re_dirapproval2" value="Pending Final Approval"/>
									<c:set target="${yourNewMap}" property="re_invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
									<c:set target="${yourNewMap}" property="not_eligible" value="Not Eligible"/>
									<c:set target="${yourNewMap}" property="re_renew_visa" value="Renew Visa"/>
									<c:set target="${yourNewMap}" property="Rejected" value="Rejected"/> 
<%-- 									<c:set target="${yourNewMap}" property="Reject" value="Rejected"/>
 --%>									<c:set target="${yourNewMap}" property="renewed" value="Renewed"/>
									<c:set target="${yourNewMap}" property="need_dtl_initial" value="Need Further Details"/>
								    <c:set target="${yourNewMap}" property="need_dtl_final" value="Need Further Details"/>
				         	    	
				         	    	<%-- ${applicant.visainfo.issued_date]} --%>
				   <fmt:formatDate value="${applicant.create_date}" var="create_date" 
				         	     type="date" pattern="dd-MMM-yyyy" />  	
				               <fmt:formatDate value="${applicant.renewal_requestdate}" var="formattedDate" 
                type="date" pattern="dd-MMM-yyyy" />
                <c:choose>
                <c:when test="${!empty applicant.issued_date}">
                <fmt:formatDate value="${applicant.issued_date}" var="formattedDate1" 
                type="date" pattern="dd-MMM-yyyy" />
                </c:when>
                <c:otherwise>
                <c:set var="formattedDate1" value="None"></c:set>
                </c:otherwise>
                </c:choose>
                
                <c:choose>
                <c:when test="${!empty applicant.expiry_date}">
                <fmt:formatDate value="${applicant.expiry_date}" var="formattedDate2" 
                type="date" pattern="dd-MMM-yyyy" />
                </c:when>
                <c:otherwise>
                <c:set var="formattedDate2" value="None"></c:set>
                </c:otherwise>
                </c:choose>
                 
                
				                	 <tr class="${rowColor}">
				                	  <td>${offset + itr.index +1 }</td>
				                	 <c:if test="${applicant.visa_number==null}">
				                	 
				                	 <c:set value="None" var="visa_no"/>
				                	 <td><c:out value="${visa_no}"/></td>
				                	 </c:if>
				                	 <c:if test="${applicant.visa_number!=null}">
				                	 
				                	 <td><c:out value="${applicant.visa_number}"/></td>
				                	 </c:if>
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                   	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
				                   	<td class="ndisplay"><c:out value="${applicant.nationality}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${create_date}"></c:out></td>
				                	<%-- <c:set value="${applicant.duration}" var="dur"></c:set>
				                	
				                	<c:set value="${applicant.duration_type }" var="type"></c:set>
				                	
				                	
				                	<c:if test="${dur == 1 }">
				                	<c:set value="1 Month" var="mon"></c:set>
				                	<td class="ndisplay"><c:out value="${mon}"></c:out></td>
				                	</c:if>
				                	
				                	
				                	<c:if test="${dur>12 && type == 0 }">
				                    <c:set value="${dur/12 }" var="year"></c:set>
							
							       <c:set value="${fn:substringBefore(year, '.')} " var="mon"></c:set>
                                   <td class="ndisplay"><c:out value="${mon} Years"></c:out></td>

				                	</c:if>
				                		<c:if test="${dur>12 && type == 1 }">
                                   <td class="ndisplay"><c:out value="${dur} Months"></c:out></td>

				                	</c:if>
				                	
				                	
				                	
				                   <c:if test="${dur>1 && dur<=12 }">
				                	
				                	<td class="ndisplay"><c:out value="${dur} Months"></c:out></td>
				                	</c:if> --%>
				                	<%-- <td class="ndisplay"><c:out value="${applicant.duration}"></c:out></td> --%>
				                	<td class="ndisplay"><c:out value="${formattedDate1}"></c:out></td>
				                <%-- 	<td class="ndisplay"><c:out value="${formattedDate2}"></c:out></td> --%>
				                	<%-- <td><c:out value="${yourNewMap[applicant.status]}"></c:out></td> --%>
				                	<%-- <td class="ndisplay"><c:out value="${applicant.issued_date}"></c:out></td> --%>
				                	
				                
				                	<%-- 	<c:out value="${applicant.status}"></c:out> --%>
				                	
				                	
				                	<c:choose>
				                	<c:when test="${applicant.status == 'cancelled' || applicant.status == 'Rejected'}">
				               		 <td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                	</c:when>
				               
				                		<%-- <c:when test="${applicant.status == 'cancelled' || applicant.status == 'Rejected' } ">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when> --%>
				                		
				                		<c:when test="${applicant.status == 'issued' || applicant.status == 'renewed'  }">
				                			<td><span class="label label-success"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span></td>
				                		</c:when>
				                		
				                		<c:otherwise>
				                			<td> <span class="label label-default"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:otherwise>
				                	</c:choose>
				                	
				                	<td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out>
				                		
				                	<%-- <c:choose>
				               
				                	
				                	
				                	
				                		<c:when test="${applicant.status == 'cancelled' || applicant.status == 'Rejected' } ">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when>
				                		
				                		<c:when test="${applicant.status == 'issued' || applicant.status == 'renewed'  }">
				                			<td><span class="label label-success"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span></td>
				                		</c:when>
				                		
				                		<c:otherwise>
				                			<td> <span class="label label-default"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:otherwise>
				                	</c:choose> --%>
				                	 
				                	
				                	
				                	
				                	
				                	<c:choose>
				                	
				                	
				                    <c:when test="${role.role_name=='clerk' && applicant.status=='re_dirapproval1'|| role.role_name=='clerk' && applicant.status=='re_dirapproval2' || role.role_name=='admin' && applicant.status=='re_dirapproval1'|| role.role_name=='admin' && applicant.status=='re_dirapproval2'}">
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                	
				                		 
				                <%-- 		COMMENTING  DIRECTOR PREVILAGE 
				                		 
				                    <c:when test="${role.role_name=='director' && applicant.status=='check_eligibility' || role.role_name=='director' && applicant.status=='re_geninvoice' || role.role_name=='director' && applicant.status=='re_invoiced'  || role.role_name=='director' && applicant.status=='re_renew_visa' }">
				                   
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when> 
				                			
				                		
				                     <c:when test="${role.role_name=='director' && applicant.status=='need_dtl_initial' || role.role_name=='director' && applicant.status=='need_dtl_final'}">
				                     
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                	
				                	 --%>
				                	
				                	  <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                	 
				                	
				                	
				                
				                	
				                	
				                
				                		<c:when test="${ applicant.status == 'renewed'   
				                		|| applicant.status == 'Rejected' ||  applicant.status == 'cancelled' || applicant.status=='Reject'  }">
				                			<td class="ndisplay"><a href=""><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		<c:otherwise>
				                		<%-- <td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${applicant.renewal_id }/${applicant.status}/${applicant.id}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                		<td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/renewal/get/requests/${applicant.renewal_id }/${applicant.status}/${applicant.id}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:otherwise>
				                	</c:choose>
				                	
				                	
				                	 
				                	
				       
				                	<%-- <td class="ndisplay"><a href="/visa/edit/${applicant.id }"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                	
				                	
				                <%-- 	<c:out value="${applicant.renewal_id}"></c:out> --%>
				                	
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/renewal/view/${applicant.renewal_id}/${applicant.id}"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				               
				                <c:if test="${role.id == 4 || role.id == 5}"> 
				                <c:if test="${applicant.renewal == false}">
				                <td>	
				               </td></c:if> 
				                <c:if test="${applicant.renewal == true}">
				                	<td><img id="true"  src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>
				               
				                <c:if test="${role.id == 6}"> 
				                <c:if test="${applicant.renewal == false && applicant.status != 'renewed'}">
				                <td>	<img id="logo" data-id="${applicant.visa_id}" src='<c:url value="/resources/images/deactivate.png"></c:url>' class="img-thumbnail logo_deactivate" alt="abc" width="30" height="30"/>
				               </td></c:if>
				                <c:if test="${applicant.renewal == true ||applicant.status == 'renewed' }">
				                	<td><img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td></c:if> 
				                 </c:if>
				                
				               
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
    </tiles:putAttribute>
    </tiles:insertDefinition>
    <!--main body part**ends-->