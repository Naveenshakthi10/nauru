<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    
    								<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="check" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="pending_approval1" value="Pending Approval"/>
									<c:set target="${yourNewMap}" property="geninvoice" value="Geninvoice"/>
									<c:set target="${yourNewMap}" property="invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
								    <c:set target="${yourNewMap}" property="pending_approval2" value="Pending Final Approval"/>
								    <c:set target="${yourNewMap}" property="issue_visa" value="Issue visa"/> 
									<c:set target="${yourNewMap}" property="issued" value="Issued"/> 
									
									
				         	    	<c:set target="${yourNewMap}" property="reevidenced" value="Reevidenced"/>
    
    
 <!--main body part starts-->
      <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll preview_disable">
					<h1>VISA  - VISA REEVIDENCING</h1>  
					<br/><br/>
					
					    <form:form action=" " commandName="reevidence">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">New Passport Number</label> 
						   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" path="passport_info.passport_num" id="passportno" />  
						  </div>
						  <%-- 
						   <div class="col-sm-2 col-xs-2">
					        <a data-target="#visaLetterModel" data-toggle="modal" data-id="${id}" id="rev_id_print" class="btn btn-primary rectborder" href="#"> 
							 <img  alt="" class="img-thumbnail" src="/visa/resources/images/view.png" width="30" height="30" style="max-width: inherit;">
 			       		   </a>
					       </div> --%>
					       
					       <c:if test="${reevidence.status== 'reevidenced' }">
					       
					       <div class="col-sm-2 col-xs-2">
					       		<a href="#" data-target="#visaLetterModel" data-toggle="modal" data-id="${id}" id="rev_id_print" class="rev_id_print_c"> 
					       			<img width="30" height="30" src="/visa/resources/images/view.png" class="img-thumbnail" alt="" title="View" data-placement="top" data-toggle="tooltip" style="max-width: inherit;">
 			       		   		</a>
					       </div>
						  </c:if>
						   </div>
						   
						   
						   
						   
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Old Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${passport_info.passport_num}"  id="passportno" path="" readonly="true" />  <!-- passportno -->
						  </div> </div>
								
								
								  	<div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-rev-hist" data-toggle="collapse" data-target="#demo1_rev">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="rev-pass-details" data-target="#demo2_rev">Passport Details</button>   
						    </div>
								
								
								
								  <div class="collapse" id="demo1_rev" >
						    <fieldset class="fieldsetstyle field-custom" >
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                   
			                    <table class="table table-bordered table-responsive table-condensed" id="results_reevidence">
								  <thead>
								    <tr>      
								     <th class="c-black">Visa No.</th>     
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Name</th>
								      <!-- <th class="c-black ndisplay">DOB</th> -->
								      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black ndisplay">Gender</th>
								      <th class="c-black ndisplay">Duration Of Stay</th>
								      <th class="c-black ndisplay">Visa Type</th>
									<th class="c-black ndisplay">Expiry Date</th> 	
								      <th class="c-black">Status</th>
								    <th class="c-black">Active/ Inactive</th>
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>	
                            </div>
							
								
				
							<div class="collapse" id="demo2_rev">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1_reevidence">
			                   
								  <thead>
								    <tr>      
								       <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>
								    	     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>
                            </div>
						  
								
								 	
						  
							<form:hidden value="" id="visa-type" path=""/>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname" />  
						  </div></div> 
						  
		 
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control" id="fname"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control" id="mname"/></div>
						  </div> 
						  						 

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="passport_info.address" id="addr"/> 
						  </div> </div>
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${applicant.phone}" class="form-control" id="phno"/>   
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						   <div class="col-sm-5 col-xs-10"> <form:input type="email" path="" value="${applicant.email}" class="form-control" id="email_id"/> 
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input class="form-control" path="passport_info.gender" id="gendr"/>
							    <%--  <form:option value="Male">Male</form:option>
							     <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>								  
							 </form:select> --%></div>
						  </div> 
						
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" value="" path="passport_info.dob" id="dob"  readonly="true"/>  
						  </div> </div>
						  
						
						 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control" id="nationality"/>  
						  </div> </div>
						  
						  
						    <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_issueddate" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
                          
                          	<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true"/>

                            </div></div>
                          </div>
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${visainfo.visa_number}" path="" class="form-control " id="visa-no" readonly="true"/>  
						  </div> </div>  
						  <form:hidden path="visainfo.visa_number"/> 
						  
					
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" id=""   path="officer_name" class="form-control" />  
						  </div> </div>  
						 
						    <!-- Modal -->
<div id="visaLetterModel" class="modal fade" role="dialog">
  <div class="modal-dialog" style="width:1000px;">

    <!-- Modal content-->
    <div class="modal-content">
      <div class="modal-header">
        <button type="button" class="close" data-dismiss="modal">&times;</button>
       <!--  <h4 class="modal-title">Modal Header</h4> -->
        <h4 class="modal-title"></h4>
      </div>
      <div class="modal-body">
        <div class="visa_letter_append">
        </div>
      </div>
      <div class="modal-footer">
      	<button type="button" class="btn btn-primary" id="print_pdf"> Print </button>
      	<button type="button" class="btn btn-primary" data-id="${id}" id="send_rev_email"> Send Email </button>
      	
        <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
      </div>
    </div>

  </div>
</div>
					
						 
						    
						 
									 <c:if test="${! empty reevidence.dir_approval}">
								
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="director-approval">Director Approval</label>  
									   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="dir_approval" id="director-approval">
										    <form:option value="0">Approve</form:option>
										    <form:option value="1"> Reject </form:option>
										    <form:option value="2">Need Further Details</form:option>							  
										    							  
										 </form:select> </div>
									  </div> 
									  
									  
									  </c:if>
					
						<c:if test="${!empty reevidence.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${reevidence.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						
					</c:if>
									  
									  
									  
									  
							<%-- 		  <c:out value="${reevidence.paymentinfo.total_amount }"></c:out> --%>
									  
									  <c:if test="${reevidence.visainfo.fee_waiver==0 }">
									  
									  
									  
						 <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${reevidence.paymentinfo.total_amount}" /></c:set>
									  
						<c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						 </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						                 <c:if test="${reevidence.status== 'check' || reevidence.status== 'geninvoice' || reevidence.status== 'invoiced' || reevidence.status== 'pending_approval1' || reevidence.status== 'reevidence' || reevidence.status== 'reevidenced'}">
									  
									  	 
									  
									  <div class="form-group">  
										   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
										    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice"/>  
										 </div> <!-- </div> -->
										 
					
					     
					  <c:if test="${reevidence.status== 'invoiced' || reevidence.status== 'pending_approval1' || reevidence.status== 'reevidence' || reevidence.status== 'reevidenced'}">
    
						  <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_revevedence_invoice_template" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
					       		   </a>
					       </div>
						  </c:if>
						  
	 <div id="myModal123" class="modal fade">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview" style="width:900px;">
	      
	      <div class="invoice_template_append"></div>
	       <div class="form-group text-center">
	     						<button type="button" class="btn btn-primary rectborder" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder inv_revi_email" id="new_${id }" > Send Email</button>
						    	</div>
       
		    
			<!-- <button type="submit" id="print_pdf" class="btn btn-primary rectborder" >  Print  </button> Print
			<button type="submit" id="email" class="btn btn-primary rectborder"> Send Via Email </button> Email					
		  	 -->
	     </div>      
            </div>
        </div>
        </div>
        </div>

						  
	 <div id="myModal123" class="modal fade">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview" style="width:900px;">
	    
	    
	    <div class="invoice_template_append"></div>
	   
								
		  
	     </div>      
            </div>
        </div>
        </div>
        </div> 
      
      </div>
						  <form:hidden path="paymentinfo.processing_fee"/>
						  
										 
										
										 
						 <c:if test="${reevidence.status== 'pending_approval1' || reevidence.status== 'reevidence' || reevidence.status== 'reevidenced'}">

										 
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no"  class="form-control" id="payment-receiptno"/>   
									  </div> </div>
									  
			
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt"/>  
									  </div> 
									  
									  
									    <c:set var="name" value="${reevidence.paymentinfo.receipt}"></c:set>
						  	 <c:set value="${fn:substringAfter(name, '.')}" var="final4"></c:set>
						  		
						  		
						  
						  
						  
						  <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
						  
						  
						   
					                <c:choose>
					            
					                  <c:when test="${final4 == 'doc' || final4 == 'docx'}">
					                     <a href="#" id="pop_docu"> 
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    </a>
					                    </c:when>
					              
					              <c:otherwise>
					               <a href="#" id="pop_v"> 
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
						  
					             <%--  <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a> --%>
					       </div>
						  
						  
						  </div>
						</c:if>
						
						
						
						
						<!-- new -->
						
						 <div class="modal fade" id="imagemodal_v" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						          <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>
                                    <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" target="_blank">
                                      
                                    <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/${reevidence.paymentinfo.receipt}">
                                         </object> 
                                         </a>
 						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                             <div class="modal fade" id="imagemodal_docu" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						          <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						             
						        <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" target="_blank">
						             
						          <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/download3.png">
						             </object>
						             </a>
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                            
                            
                           
						
						<!-- new -->
						  	
					       
						  
						  
									  
					<%-- 				  
									   	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  
						  </div>
						  
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="${pageContext.request.contextPath}/resources/images/${ reevidence.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
									   --%>
								
										</c:if>
										
										</c:if>
										
										
										
										 <c:set value="${reevidence.visainfo.fee_waiver}" var="fee"></c:set>
						   <%--  <c:out value="${applicantinfo.visainfo.fee_waiver}"></c:out> --%>
						    
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						    
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fee-waiver">Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:input class="form-control " id="fee-waiver" value="${y}" path="" readonly="true" />
							    </div>  
						  </div> 
 
 						    <form:hidden path="visainfo.fee_waiver"/>
										
						<%-- <c:out value="${reevidence.status }"/> --%>
						  
						  <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="${yourNewMap[reevidence.status]}" class="form-control" id="invoice"/>  
								</div> 
							</div>
									
									
									       
                           <!-- UPLOAD POP UP STARTS-->
                           
                       <%--        <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          			 <img src="<c:url value="/resources/images/view.png" ></c:url>" class="img-thumbnail doc_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;"> 
					       		   </a>
					       		   
					       		   	 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail doc_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;"> 
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						              <div class="modal-body">
						             
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             </div>
						           </div>
						         </div>
                             </div>
                             
                             
                             
						  	
						  	</c:forEach>
						  
						  </c:if>   --%>
						  
						            	  
						  <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					              
					                 <c:choose>
					            
					                  <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   </a>
					       		   
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						               <c:choose>
					            
					                    <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document.file_name}" target="_blank">
					                    
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document.file_name}" >
										</object>
										
										</c:otherwise>
										</c:choose>
						             
						            <%--  <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object> --%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             
						              
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
						<!--   UPLOAD POP UP ENDS -->

									
										 
										 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp" path="remarks" id="remarks"/>
						  </div> </div>
						  
						    
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details"></form:textarea>  
						  </div></div> 
						  
		 
						<div class="form-group text-center">
						
						<c:if test="${reevidence.status=='reevidenced' }">
<!-- 						 <button type="button" class="btn btn-primary rectborder" id="print_pdf"> Print</button>    
 -->						 <button type="button" class="btn btn-primary rectborder rev_id_print_c" data-target="#visaLetterModel" data-toggle="modal" data-id="${id}" id="rev_id_print">Print</button>    
							 <button type="button" class="btn btn-primary rectborder rev_id_print_c" data-target="#visaLetterModel" data-toggle="modal" data-id="${id}" id="rev_id_print">Send Via Email</button>    
							
							</c:if>
							<a href="${pageContext.request.contextPath}/renewal/reevidencelistapplications_byofficer" class="btn btn-primary rectborder" role="button"> Cancel </a>
							  
							 <!--  <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#myModal">Open Modal</button> -->    			    
						    </div>
						   </div>
						   
						   </form:form>
							
						</div>		
			    </div> 
			    
			    </div> 
			    

   
            </div>
        </div>
      
    </tiles:putAttribute>
    </tiles:insertDefinition>