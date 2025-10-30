<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<tiles:insertDefinition name="innerTemplate">
     <tiles:putAttribute name="body">
<c:forEach items="${applicantlist}" var="applicant">
</c:forEach>

 <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
<div id="flipkart-navbar" style="width:100%;margin: 100px 10px;">
    <div class="container" style="width:100%;">
        <div class="row row2" style="padding: 40px;">
          
            <div class="flipkart-navbar-search smallsearch col-sm-8 col-xs-11" style="margin: 0 auto;float: none;">
               
                <div class="row">
                    <input class="flipkart-navbar-input col-sm-10 col-xs-8" type="" placeholder="Visa Number / Passport Number" name="" id="in" path="" value="${search_value }" autofocus="autofocus"/>
                   <button id="search" class="flipkart-navbar-button col-sm-2 col-xs-4"> Search </button>
               		
           <!--   <a href="search_result"> <button id="search" class="flipkart-navbar-button col-sm-2 col-xs-4" >Search</button></a>  -->
                </div>
             <p id="notificationStatus"></p>
            </div>
               
        </div>
      
       
    </div>
     
</div>


<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
<input type="hidden" value="${role.id}" id="role">
 	</div>
 	</div>
 	<div id="tab_search">
				
	<table   id="t1" class="table table-striped table-hover table-responsive table-condensed ">  
						  <tr><th id="visnumm">Visa Number</th><th>Passport No.</th><th>First Name</th><th class="ndisplay">Surname</th><th>Nationality</th><th>Status</th><th class="ndisplay">Cancel</th><th class="ndisplay">Renewal</th><th class="ndisplay">Re-Evidencing</th><th>Expire On</th><th>View</th></tr>
						  <tbody id="tab2">
						   <c:if test="${!empty applicantlist}">
						   
						  <c:forEach items="${applicantlist}" var="applicant">
				               
				             
				                	<tr class="${rowColor}">  
				              		<td><c:out value="${applicant.visa_number}"/></td>
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<td>${applicant.email }</td>
				                	<td class="ndisplay"><c:out value=""></c:out></td>
				                	<td class="ndisplay"><c:out value=""></c:out></td>
				                	<td><c:out value=""></c:out></td>
				                	<td class="ndisplay"><c:out value=""></c:out></td>
				                	<td><c:out value="${yourNewMap[applicant.status]}"></c:out></td>
				                	 
				                	
				                <%--	
				                	<td class="ndisplay"><a href="/visa/edit/${applicant.id }"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	 <td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${applicant.id }/${applicant.status}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                </tr>
                			</c:forEach>      
						  
							</c:if> 						  
</tbody>
						</table> 
						
<!-- 					  <div class="form-group text-center" id="new"> <button style="background: #EEC947;border:thin solid;height: 35px;" id="newbutton"  onclick="window.location.href='/visa/renewal/newapplication'" >Add New</button></div>
 -->						
						
						</div>  
						
						
						
	<c:if test="${!empty applicantlist}">					
						
 	<div id="tab_search1">
				
	<table   id="t12" class="table table-striped table-hover table-responsive table-condensed ">  
						  <tr><th id="visnumm">Visa Number</th><th>Passport No.</th><th>First Name</th><th class="ndisplay">Surname</th><th>Nationality</th><th>Status</th><th class="ndisplay">Cancel</th><th class="ndisplay">Renewal</th><th class="ndisplay">Re-Evidencing</th><th>Expire On</th><th>View</th></tr>
						  <tbody id="tab3">
						   <c:if test="${!empty applicantlist}">
						   
						  <c:forEach items="${applicantlist}" var="applicant">
						  
						  
						  	<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<!-- renewal -->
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
								    
								    <!-- issuance -->
								    <c:set target="${yourNewMap}" property="check" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="pending_approval1" value="Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="geninvoice" value="Generate invoice"/>
									<c:set target="${yourNewMap}" property="invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
								    <c:set target="${yourNewMap}" property="pending_approval2" value="Pending Final Approval"/>
								    <c:set target="${yourNewMap}" property="issue_visa" value="Issue visa"/> 
									<c:set target="${yourNewMap}" property="issued" value="Issued"/> 
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="renewal" value="Renewal Pending Initial Approval"/>
				         	    	
				         	    	<!-- reevidence -->
									
									
									<c:set target="${yourNewMap}" property="rejected" value=" Rejected"/>
				         	   		<c:set target="${yourNewMap}" property="reevidence"  value="Issue Re-evidence"/>	
				         	   		<c:set target="${yourNewMap}" property="reevidenced" value=" Re-evidenced"/>
				         	  		<c:set target="${yourNewMap}" property="reevidence_check_eligibility" value="Check Eligibility"/>
				         	   		<c:set target="${yourNewMap}" property="rev_need_dtl" value="Need Further Details"/>
				         	   		
				         	    	<!-- cancel -->
				         	    	
				         	    	<c:set target="${yourNewMap}" property="pending_approval" value="Pending Approval"/>
									<c:set target="${yourNewMap}" property="Rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Visa Cancelled"/>
									<c:set target="${yourNewMap}" property="need_dtl" value="Need Further Details"/>
									
				         	    	
				               
<%-- 				              <c:out value=" ${applicant.rid }"></c:out>
 --%>				               <c:set var ="visa" value="${applicant.visa_number}"></c:set>
				               <c:set var="expiry" value="${applicant.expiry_date}"></c:set>
				               
				                  	
				              
				             
				             <c:choose>
				                	<c:when test="${! empty applicant.expiry_date }">
				                	
				              		 <fmt:formatDate value="${applicant.expiry_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
				              		</c:when>
				              		<c:otherwise>
				              		 <c:set value="None" var="formattedDate"></c:set>
				              		</c:otherwise>
				              		</c:choose>
				             
				                	<tr class="${rowColor}"> 
				                	<c:choose>
				                	<c:when test="${! empty applicant.visa_number }">
				                	
				              		<td><c:out value="${applicant.visa_number}"/></td>
				              		</c:when>
				              		<c:otherwise>
				              		<td><c:out value="None"/></td>
				              		</c:otherwise>
				              		</c:choose> 
				              		
				              		
				                	
				                	<td><c:out value="${applicant.passport_num}"/></td>
				                	<%-- <td>${applicant.email }</td> --%>
				                	<td class="ndisplay"><c:out value="${applicant.first_name}"></c:out></td>
				                	<td class="ndisplay"><c:out value="${applicant.sur_name}"></c:out></td>
				                	<td><c:out value="${applicant.nationality }"></c:out></td>
				                	<c:choose>
				                	<c:when test="${applicant.is_cancelled==1 }">
				                	<td class="ndisplay"><c:out value="Cancelled"></c:out></td>
				                	</c:when>
				                	<c:when test="${applicant.is_renewed==1 }">
				                	<td class="ndisplay"><c:out value="Inactive"></c:out></td>
				                	</c:when>
				                	<c:otherwise>
				                	<td class="ndisplay"><c:out value="${yourNewMap[applicant.status]}"></c:out></td>
				                	</c:otherwise>
				                	</c:choose>
				                	<%-- <td><c:out value="${yourNewMap[applicant.status]}"></c:out></td> --%>
				                	
				                <%--   <c:out value="${ applicant.status}"></c:out>
				                  <c:out value="${ applicant.is_cancelled}"></c:out> 
				                  <c:out value="${ applicant.is_expired}"></c:out> 
				                  <c:out value="${applicant.aid}"></c:out>
				                	 --%>
				                	
				                	<%-- <c:out value="${ applicant.status}"></c:out> --%>
				                	<%-- <c:out value="appli${applicant.is_cancelled}"></c:out>
				                	<c:out value="rene${applicant.is_renewed}"></c:out> --%>
				                  	<%-- <c:out value="${applicant.is_cancelled}"></c:out> --%>
				                	
				                	<c:set var ="status" value="${applicant.status}"></c:set>
				                	
				                	<c:choose>
				                	<c:when test="${applicant.status == 'issued' && applicant.is_cancelled == 0 && applicant.is_expired == 0 && applicant.is_renewed==0 && role.id !=7 && role.id !=8 && role.id !=9}">
				                	
				                	
				           
				                	 
				                	
				                    <td><a href='/visa/cancel/application/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>
         		                    <td><a href='/visa/renewal/application/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/visarenew.png' width='25' height='25'></a></td>
         		                    <td><a href='/visa/renewal/re-evidensing/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>
         		                    <td><c:out value="${formattedDate}"/></td>
         		                    
         		                    <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                    
         		                    <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                      </c:otherwise>
         		                      </c:choose>
         		                    </c:when>
         		                     
         		                 	<c:when test="${applicant.status == 'issued' && applicant.is_cancelled == 1 && applicant.is_expired == 0 && role.id !=7 && role.id !=8 && role.id !=9}">
         		                      
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='/visa/renewal/re-evidensing/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>
         		                    <td><c:out value="${formattedDate}"/></td>
         		                    
         		                    <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                    
         		                    <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                      </c:otherwise>
         		                      </c:choose>
         		                    
         		                    
<%--          		                    <td><a href='/visa/visa/view_search/${applicant.aid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
 --%>         		 
                                     </c:when>
                                     
                                  
                                     
                                    <c:when test="${applicant.status == 'renewed' && applicant.is_cancelled == 0 && applicant.is_expired == 0 && role.id !=7 && role.id !=8 && role.id !=9}">
                                         
                                         
                                         
                                         <td><a href='/visa/cancel/application/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>
         		                         <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='/visa/renewal/re-evidensing/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>
         		                    
<!--           		                         <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
 --> 
                                         <td><c:out value="${formattedDate}"/></td>
         		                    
         		                    <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                    
         		                    <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                      </c:otherwise>
         		                      </c:choose>
                                         
                                       </c:when> 
                                       
                                       <c:when test="${applicant.status == 'reevidenced' && applicant.is_cancelled == 0 && applicant.is_expired == 0}">
                                       
                                         <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><c:out value="${formattedDate}"/></td>
         		                    
         		                    <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                    
         		                    <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                      </c:otherwise>
         		                      </c:choose>
                                       
                                       </c:when>
                                       
                                     	<c:when test="${applicant.status == 'reevidenced' && applicant.is_cancelled == 1 && applicant.is_expired == 0 }">
                                     	
                                     	
                                     	 <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><c:out value="${formattedDate}"/></td>
         		                    
         		                    <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                    
         		                    <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                      </c:otherwise>
         		                      </c:choose>
         		                    
                                     	
                                     	</c:when>
                                       
                                       
                                       
                                        
                                     <c:otherwise>
                                      
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>
         		                    <td><c:out value="${formattedDate}"/></td>
         		                   
         		                   
         		                   <c:choose>
         		                    <c:when test="${status == 'renewed' || status == 're_renew_visa' || status == 'check_eligibility'|| status == 're_dirapproval1'  || status == 're_geninvoice' || status == 're_invoiced' || status == 're_dirapproval2' || status =='re_renew_visa'}">
         		                    
         		                    <td><a href='/visa/visa/view_search/renewal/${applicant.rid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                    </c:when>
         		                    <c:otherwise>
         		                     <td><a href='/visa/visa/view_search/${applicant.aid}?param=${search_value}&visaid=${visaid}&passid=${passid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
         		                    
         		                      </c:otherwise>
         		                      </c:choose>
         		                   
         		                   
<%--          		                    <td><a href='/visa/visa/view_search/${applicant.aid}'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td>
 --%>         		 
                                     
                                     </c:otherwise>
				                	 </c:choose>
				                <%--	
				                	<td class="ndisplay"><a href="/visa/edit/${applicant.id }"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	 <td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${applicant.id }/${applicant.status}"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
				                	<td class="ndisplay"><a href="${pageContext.request.contextPath}/visa/delete/${applicant.id }"><img id="logo" src='<c:url value="/resources/images/view.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
				                </tr>
                			</c:forEach>      
						  
							</c:if> 						  
</tbody>
						</table> 
						
<!-- 					  <div class="form-group text-center" id="new"> <button style="background: #EEC947;border:thin solid;height: 35px;" id="newbutton"  onclick="window.location.href='/visa/renewal/newapplication'" >Add New</button></div>
 -->						
						
						</div>  
						</c:if>
						
						
    <!--main body part**ends-->

    </tiles:putAttribute>
</tiles:insertDefinition>



 

