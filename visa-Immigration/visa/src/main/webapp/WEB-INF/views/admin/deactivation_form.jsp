<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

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
    
    
    
     <div class="container">  
       
       
      <h1 align="center" style="color: grey">${message}</h1>       
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		      
		    
		    
			    <div class="tbll">
					<h1> DEACTIVATED VISA</h1>  	
					
					<br/>
					<br/>
							
							
							
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
<%-- 				            <c:out value="${username.name}"></c:out>
 --%>				 	      </c:forEach>
				 	      </c:if>
							
						  <c:if test="${!empty applicantlist}">
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
					    <!-- <th class="ndisplay">Gender</th>  -->
					
		    <tr><th>Visa No.</th><th>Passport No.</th><th>First Name</th><th class="ndisplay">Surname</th><th>Nationality</th><!-- <th class="ndisplay">Submitted On</th> --> <th>
            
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
            <th class="ndisplay">Edit</th><th class="ndisplay">View</th><!-- <th>Extend</th> --></tr>
						  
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
				                    <%-- <td>${offset + itr.index +1 }</td> --%>
				                    <td>${visano}</td>
				                	<td><c:out value="${applicant.passport_info.passport_num}"/></td>
				                	<td class="ndisplay"><c:out value="${applicant.passport_info.first_name}"></c:out></td>
				                	<%-- <td class="ndisplay"><c:out value="${applicant.passport_info.gender}"></c:out></td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.passport_info.sur_name}"></c:out></td>
				                	<td><c:out value="${applicant.passport_info.nationality}"></c:out></td>
				                <%-- 	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td> --%>
				                	
					 
			            
			 	
							
				            
				                	
				                	 <c:choose>
				                		<c:when test="${applicant.visainfo.renewal ==true}">
				                			<td> <span class="label label-danger"> <c:out value="Deactivated"></c:out> </span> </td>
				                		</c:when>
				                		
				                		
				                	</c:choose>
				                	 
				                		 <!--  OFFICER_NAME --> <%-- <td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out>
			                                 </td> --%>
				                	<c:choose>
				                	
				                	
				                  
				                		 
				              		 
				                      <c:when test="${role.id == 8 || role.id == 9 || role.id == 7}">
				                   
				                   
				                  
				                     <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/disabled.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                     </c:when>
				          
				                	 
				                	
				     
				                		<c:when test="${ applicant.visainfo.renewal == true }">
				                		<td class="ndisplay"><a class="dis_right"><img id="logo_click" data-id=${applicant.visainfo.id} src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                		</c:when>
				                	
				                	</c:choose>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/view/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	 <td>
				                <c:if test="${applicant.visainfo.apply_type == 2 && role.id != 8 && role.id != 9 && role.id != 7 }">
				                	<a href="${pageContext.request.contextPath}/arrival/onarrival/extend/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/extend.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a>
				                </c:if> 
				                </td>
				                </tr>
				                
				                </c:if>
				                
				               
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table> 
						</c:if>
						
						
							<%-- <tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/listapplications" next="&raquo;" previous="&laquo;" />    --%>
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
    
    
    
    
    
    	 <!--main body part starts-->
    	<div class="container">  	 
        	<div class="maindiv">
        		<div class="panel panel-default panel-style">  
		      		<div class="panel-body">
		      			<div class="tbll">
<!-- 		      				<h1> DEACTIVATE VISA</h1>  
 -->							<br/><br/>
								<form:form action="${pageContext.request.contextPath}/admin/deactivate/visa/submit" method="post" commandName="visainfo">
									<div class="form-class-nw" >
									
										<!-- Field Visa Number -->
                         				<div class="form-group"> 
                         					<div id="passport_num_error" class="error_cus" style="color: red;" align="center">Invalid Visa Number.</div> 
						    				 <label class="col-sm-4 col-xs-12" for="passport_num"> Visa Number<span class="required"> *</span> </label>  
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control" id="deactivate_visanum" data-id="visa" path="visa_number"/>
						   					 </div> 
						   				</div><!--  Field Passport Number Ends -->
						   			
										<%--   <!-- Remarks  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Deactivating Reason<span class="required"> *</span> </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="blacklisted_reason"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  			   <!-- Document upload  -->
						  				  <div class="form-group">
						   						<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Upload a Document </label>
						   						<div class="col-sm-5 col-xs-10">
						   							<input type="file" class="form-control" id="blacklisted_date" name="file" style="  border: none;padding-bottom: 45px;box-shadow: none;"/>
						     					</div> 
						   					</div> 	<!-- Document upload Ends 
						   					 --> --%>
						   					<div class="form-group text-center">
							  					<button type="submit" class="btn btn-primary rectborder" id="deactivate_save"> Deactivate </button>
												<a href="/visa/visa/listapplications"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
						    				</div>
						   				
									</div><!-- form-class-nw Ends -->
								</form:form><!-- form Ends -->
		      			</div><!-- tbll Ends -->
		      		</div><!-- panel-body Ends -->
		      	</div><!-- panel Ends -->  
        	</div><!-- maindiv Ends -->
        </div><!-- container Ends -->  
        
    
      
	</tiles:putAttribute>
</tiles:insertDefinition>
    