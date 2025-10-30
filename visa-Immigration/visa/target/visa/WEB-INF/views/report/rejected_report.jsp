<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
<!--main body part starts-->
       <div class="container" >  
       
       
      <h1 align="center" style="color: grey">${message}</h1>       
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
			    
			     <div class="records_prints">
					<h1 class="print_report_center">REPORT ON REJECTED VISA</h1>  	
					
					<br/>
					<br/>
							
							
							
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
					    
				
					
	        <tr><th>S.No</th><th>Passport No.</th><th>Surname</th><th class="ndisplay">Firstname</th><th>Middlename</th><th>Nationality</th><th>Create Dates</th><th>Flight No.</th>
           </tr>
						  
						   <c:if test="${!empty applicantlist}">
						   
						   
						   
						  <c:forEach items="${applicantlist}" var="applicant" varStatus="itr">
				               
				             
				             
				                
				         	  	 	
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
				              
				              
	                                           
				                    <td>${offset + itr.index +1 }</td>
				                  
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.middle_name}"></c:out></td>
				                	<td><c:out value="${applicant.nationality}"></c:out></td>
				                	<%-- <td><c:out value="${applicant.blacklisted_reason}"></c:out></td> --%>
				                	<td class="ndisplay"><c:out value="${formattedDate}"></c:out></td>
				                	<td><c:out value="${applicant.flight_num}"></c:out></td>
				                             
			                           
				               </tr>
				                
				              
				              
				                
                			</c:forEach>      
						  
							</c:if> 						  

						</table> 
						
						</div>
						
						<%-- 	<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/blacklisted_report" next="&raquo;" previous="&laquo;" />   
			
			 --%>
			                              <div align="right">
										  <button type="button" id="btnPrint_report" class="btn btn-primary rectborder">Print</button>
			                              </div>
			
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 
    </tiles:putAttribute>
</tiles:insertDefinition>
