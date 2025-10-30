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
			    
			     <div class="records_prints">
					<h1 class="print_report_center">REPORT ON RENEWAL VISA FEE</h1>  	
					
					<br/>
					<br/>
							<c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				            
			 	      </c:forEach>
				 	      </c:if>
							
						
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
			
					
	        <tr><th>S.No</th><th>Visa No.</th><th>Passport No.</th><th>Surname</th><th class="ndisplay">Firstname</th><th>Middle name</th><th>Visa Fee</th><th class="ndisplay">Processing Fee</th><th>Total Amount</th><th>Status</th>
         <th>Officer  </th>
    <!--  <th class="ndisplay">View</th> --></tr>
						  
						   <c:if test="${!empty applicantlist}">
						   
						   	<c:set var="total" value="${0}"/>
						<c:set var="totalp" value="${0}"/>
						   
						  <c:forEach items="${applicantlist}" var="applicant" varStatus="itr">
				               
				               <c:if test="${!empty applicant.status }">
				         
				         	  	 	
				         	    	<jsp:useBean id="yourNewMap"  class="java.util.HashMap" scope="request"/>
									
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
									<c:set target="${yourNewMap}" property="renewed" value="Renewed"/>
									<c:set target="${yourNewMap}" property="need_dtl_initial" value="Need Further Details"/>
								    <c:set target="${yourNewMap}" property="need_dtl_final" value="Need Further Details"/>
				         	    	
				         	    	
				         	    	
				         	    	
				         	    <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
				         	   
				         	     <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicant.total_amount }" /></c:set>
				       			 <c:set var="billableTime_pay"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicant.processing_fee}" /></c:set>
							          <c:set var="total_fee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicant.total_amount+ applicant.processing_fee}" /></c:set>
				         	 	
				         	    	
				               <fmt:formatDate value="${applicant.visainfo.request_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
                                
                                <fmt:formatDate value="${applicant.visainfo.issued_date}" var="formattedDate1" 
                                type="date" pattern="dd-MMM-yyyy" />
                                
				                	 <tr class="${rowColor}">  
				              
				                <%--    <c:out value="${applicant.paymentinfo.processing_fee }"></c:out>  --%> 
	                                           
				                    <td>${offset + itr.index +1 }</td>
				                   <td><c:out value="${applicant.visa_number}"/></td>
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.middle_name}"></c:out></td>
				                	<td><c:out value="${billableTime}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${billableTime_pay}"></c:out></td>
				  					 <td class="ndisplay"><c:out value="${total_fee}"></c:out></td>
				                	
				               <c:set var="total" value="${total + applicant.total_amount}" />
				               <c:set var="totalp" value="${totalp +  applicant.processing_fee}"/>
				                
				                <c:set var="sum"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${total}" /></c:set>
				        		<c:set var="sump"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${totalp}" /></c:set>
				                	
			
				                	 <c:choose>
				                		<c:when test="${applicant.status == 'cancelled' || applicant.status == 'Rejected' }">
				                			<td> <span class="label label-danger"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:when>
				                		
				                		<c:when test="${applicant.status == 'renewed' }">
				                			<td><span class="label label-success"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span></td>
				                		</c:when>
				                		
				                		<c:otherwise>
				                			<td> <span class="label label-default"> <c:out value="${yourNewMap[applicant.status]}"></c:out> </span> </td>
				                		</c:otherwise>
				                	</c:choose>
				                	 
				                	 <c:out value="${applicant.visa_fee }"></c:out>
				                	 
				                		 <!--  OFFICER_NAME --> <td class="ndisplay"> <c:out value="${applicant.officer_name}"></c:out>
			                                 
			                                 
			                                 
			                                 </td>
				                	
<%-- 				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/renewal/view/${applicant.renewal_id}/${applicant.id}"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
 --%>				                </tr>
				               
				                </c:if>
				               
				                
                			</c:forEach>  
                			
                			
                			 
				                 <tr  style="font-size: 20px"><td></td><td></td><td></td><td></td><td></td><td>TOTAL</td>
				                <td class="ndisplay"> <c:out value="${sum}"></c:out>
				                	
				                	</td>
				                	<td class="ndisplay"> <c:out value="${sump}"></c:out>
				                	
				                	</td>
				                				                					                
								 <c:set var="gtotal" value="${total+ totalp}" />
								 
				                	  <c:set var="grand_total"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${gtotal}" /></c:set>
				             
				               	<td class="ndisplay" > <c:out value="${grand_total }"></c:out>
				                	
				                	</td>
				                	<td></td><td></td><td></td>
				                	</tr>    
						  
							</c:if> 						  

						</table> 
						</div>
						
						<%-- 	<tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/renewal/renewal_fee_report" next="&raquo;" previous="&laquo;" />   
			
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
