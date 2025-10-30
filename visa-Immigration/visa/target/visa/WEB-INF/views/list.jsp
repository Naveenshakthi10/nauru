<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>


<tiles:insertDefinition name="new_inner_Template">
    <tiles:putAttribute name="body">
    <!--main body part starts-->
   <!--  advanced serach -->
   <div class="container search_container"> 
    <div style="width:104%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" style="padding:20px;">
		  <form:form action="${pageContext.request.contextPath}/visa/search/list" method="post">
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
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/visa/listapplications"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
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
        <div class="maindiv" style="width:104%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		      
		      <!-- 	 advanced serach
 -->
		      <%--  <div class="container">
	<div class="row">
        <div id="filter-panel" class="collapse filter-panel">
            <div class="panel panel-default">
                <div class="panel-body">
        			<div id="botherror" class="error_cus" style="color: red; margin-right: 327px;" align="center">Fill Fields </div>  
                
                    <form class="form-inline" role="form">
                        <div class="form-group">
                            <label class="filter-col" style="margin-right:8px;margin-top:7px" for="pref-perpage">Filters:</label>
                                                      
                        </div> <!-- form group [rows] -->
                       
                       <!-- form group [search] -->
                        <div class="form-group">
                            <label class="filter-col" style="margin-right:0;" for="pref-orderby">Status:</label>
                            <select id="filter_status" class="form-control">
                               <option value="">Select</option>
 <option value="issued">Issued</option>
 <option value="check">Check Eligibility</option>
 <option value="invoiced">Invoiced</option>
 <option value="pending_approval1">Pending Initial Approval</option>
 <option value="pending_approval2">Pending Final Approval</option>
 <option value="need_dtl_initial">Need Further Details Initial</option>
 <option value="need_dtl_final">Need Further Details Final</option>
 <option value="geninvoice">Generate invoice</option>
 <option value="cancelled">Cancelled</option>
 <option value="issue_visa">Issue visa</option>
 <option value="Rejected">Rejected</option>

                            </select>                                
                        </div> <!-- form group [order by] --> 
                         <div class="form-group">
                            <label class="filter-col" style="margin-right:0;" for="pref-orderby">Officer:</label>
                            <select id="filter_officer" class="form-control">
                                <option value="">Select</option>
<!--         	     <option value="/visa/visa/listapplications_bystatus">All</option>
 -->						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	     
                           <option value="${username.name}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>       
                            </select>                                
                        </div>
                        <div class="form-group">    
                       
                            <button type="button" class="btn btn-primary" id="filter_submit">
                                <span class="glyphicon glyphicon-record"></span> Filter
                            </button>  
                           
                             
                        </div>
                    </form>
                </div>
            </div>
        </div>    
        <button type="button" class="btn btn-primary" data-toggle="collapse" data-target="#filter-panel">
            <span class="glyphicon glyphicon-cog"></span> Advanced Search
        </button>
       <c:if test="${! empty fcount}">
		       	 <div class="glyphicon"   ><a href="/visa/visa/listapplications"><p><i class=""></i>Back to List</p> </a></div>
		       	 </c:if>
        
	</div>
</div>
 --%>
<!-- 	 advanced serach
 -->
		   <%--  <c:out value="${stat}"></c:out>
		    <c:out value="${off}"></c:out> --%>
		    
			    <div class="tbll">
					<h1>LIST OF VISA APPLICATIONS</h1>  	
					
					<br/>
					<br/>
							
							
							
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
<%-- 				            <c:out value="${username.name}"></c:out>
 --%>				 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!-- <th class="ndisplay">Gender</th>  -->
					
		    <tr><th>S.No</th><th>Visa No.</th><th>Passport No.</th><th>First Name</th><th class="ndisplay">Surname</th><th>Nationality</th><th class="ndisplay">Submitted On</th><th><select onchange="location = this.value;"  style="border: none;color: #263C75 !important;" id="list_status" > 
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
            </select></th>
         <th>   <select onchange="location = this.value;"  style="border: none;color: #263C75 !important;" id="list_officer" >
        	     <option value="#">Officer</option>
        	     <option value="/visa/visa/listapplications_bystatus">All</option>
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
                           <option value="/visa/visa/listapplications_bystatus?officer=${username.name}&status=${stat}" id="${loop.index }" >${username.name} </option>
                           
                           </c:forEach>
                            </c:if>                            </select>
            
            </th>
            <th class="ndisplay">Edit</th><th class="ndisplay">View</th><th>Extend</th>
            <c:if test="${role.id == 6 || role.id == 5 || role.id == 4}"><th>Deactivate</th></c:if></tr>
						  
						   <c:if test="${!empty applicantlist}">
						   
						   
						   
						  <c:forEach items="${applicantlist}" var="applicant" varStatus="itr">
				               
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
				         	
				         	    	
				               <fmt:formatDate value="${applicant.create_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
				                	 <tr class="${rowColor}">  
				              
				             
				              <c:choose>
				              <c:when test="${empty applicant.visainfo.visa_number}" >
				              <c:set var="visano" value="None"></c:set>
				              </c:when>
				              <c:otherwise>
				              <c:set var="visano" value="${applicant.visainfo.visa_number}"></c:set>
				              </c:otherwise>
	                             </c:choose> 
				                    <td>${offset + itr.index +1 }</td>
				                    <td>${visano}</td>
				                	<td><c:out value="${applicant.passport_info.passport_num}"/></td>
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
				                	<c:choose>
				                	
				                	
				                    <c:when test="${role.role_name=='clerk' && applicant.status=='pending_approval1'|| role.role_name=='clerk' && applicant.status=='pending_approval2' || role.role_name=='admin' && applicant.status=='pending_approval1' || role.role_name=='admin' && applicant.status=='pending_approval2'}">
				                   
				                     
				                   
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		 
				              		 
				                      <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                	 
				                	
				     
				                		<c:when test="${ applicant.status == 'cancelled'   
				                		|| applicant.status == 'Rejected' ||  applicant.status == 'cancelled' || applicant.status == 'issued'  }">
				                			<td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                		<c:otherwise>
				                		<%-- <td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${applicant.id }/${applicant.status}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                		<td class="ndisplay"><a class="dis_right" href="${pageContext.request.contextPath}/visa/get/requests/${applicant.id }/${applicant.status}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:otherwise>
				                	</c:choose>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/view/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	 <td>
				                <c:if test="${applicant.visainfo.apply_type == 2 && role.id != 8 && role.id != 9 && role.id != 7 }">
				                	<a href="${pageContext.request.contextPath}/arrival/onarrival/extend/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/extend.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
				                </c:if> 
				                </td>
				                
				                <c:if test="${ role.id == 4 || role.id == 5 }">
				                
				              <%--   <c:if test="${applicant.visainfo.renewal == false}">
				                <td><img src='<c:url value="/resources/images/deactivate.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				                 </td>
				                </c:if> --%>
				                
				                 <c:if test="${applicant.visainfo.renewal == true}">
				                <td class="ndisplay">	<img  id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				               </td>
				                </c:if>
				                <c:if test="${applicant.visainfo.renewal == false}">
				                 <td class="ndisplay">	
				               </td>
				                </c:if> 
				                </c:if>
				                
				                <c:if test="${role.id == 6 }">
				                
				                <c:if test="${applicant.visainfo.renewal == false && applicant.status != 'issued'}">
				                <td><img id="logo" data-id="${applicant.visainfo.id}" src='<c:url value="/resources/images/deactivate.png"></c:url>' class="img-thumbnail logo_deactivate" alt="abc" width="30" height="30"/>
				                 </td>
				                </c:if>
				                 <c:if test="${applicant.visainfo.renewal == true || applicant.status == 'issued'}">
				                <td>	<img id="logo" src='<c:url value="/resources/images/disable_deactivation.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/>
				               </td>
				                </c:if>  
				               
				                </c:if>
				                
				               
				                </tr>
				                
				                </c:if>
				                
				               
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table> 
						
							<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="${pageurl}" next="&raquo;" previous="&laquo;" />   
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
    </tiles:putAttribute>
</tiles:insertDefinition>