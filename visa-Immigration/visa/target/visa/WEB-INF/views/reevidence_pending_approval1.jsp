<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">




  
    <!--main body part starts-->
    <div class="container">  	  
        <div class="maindiv">  
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body"> 
		    
			    <div class="tbll">
					<h1>VISA APPLICATION - DIRECTOR APPROVAL </h1>  
					
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/directorapproval/${id }/${rstatus}/${pid}/preview"  method="post"  commandName="reevidence" id="myForm">
					    <div class="form-class-nw" >
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Re-Evidence Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="reevidence_requestdate" id="quanti" readonly="true"/>
			                    
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                       
						  </div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Old Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.passport_num}"  id="passportno" path="" readonly="true" />  
						  </div> </div>
								 			
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control" id="passportno" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
						  
		                 <%-- <form:hidden path="create_date"/> --%>
						  
                            <form:hidden path="" id="visa-type"/>
                            <form:hidden path="applicant_id"/>
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname" readonly="true"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" path="passport_info.first_name" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" path="passport_info.middle_name" readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp" id="addr" path="passport_info.address" readonly="true"/> 
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" path="" value="${applicant.phone}" readonly="true"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" id="emailid" path="" value="${applicant.email}" readonly="true"/>  
						  </div></div> 
						  
						  
						  
						
						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control"  id="gendr" path="passport_info.gender" readonly="true">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>	
							     <form:option value="Others">Others</form:option>							  
							 </form:select>
						  </div> </div>
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control " value="" path="passport_info.dob" id="dob"  readonly="true"/>  
						  </div> </div>
						  
						

						   
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="nationality" path="passport_info.country_name"  readonly="true"/>
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control" id="nationality_code" path="passport_info.nationality"  readonly="true"/>
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 

						  
				
						  

                     
                 

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control " path="visainfo.request_date" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
                           --%>
<%-- 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr" path="sponsor_name"/>  
						  </div> </div>
		                	<c:if test="${!empty username }">
				 
		                    <c:forEach items="${username}" var="username" varStatus="loop">	
						  
                            <c:out value="${username1}"></c:out>
                             </c:forEach>
                             </c:if> --%>

                     <%--    <c:if test="${rolename=='director'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="officer_name"  class="form-control">
						   
						  
						   
						      <form:option style="color:red"  value="${applicantinfo.officer_name}" /> 
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select> <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />  
						  </div> </div>
						  
						  </c:if> --%>
						  
						<%--   <c:if test="${rolename!='director'}"> --%>
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>  <%--  ${username1} --%>
						  
						  
						  
						   <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${reevidence.paymentinfo.total_amount}" /></c:set>
						   
						   
<%-- 						   <c:out value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}"></c:out>
 --%>						  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						  
						  

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice" readonly="true"/>
						  </div> <!-- </div> -->
						  
						  
						    
						  	   <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_revevedence_invoice_template" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
					       		   </a>
					       </div>
						  <!--  </div> -->

						  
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
        <!-- <div class="modal-footer">
          <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
        </div> -->
      </div>
						 
						  
                          <!--  <div id="paymnt" style="color: red;" align="center"></div> -->
                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no" class="form-control" id="receiptno" readonly="true"/>  
						  </div> </div>
						  
						  
						<%--   </c:if>
						   --%>
						  
  					

						
						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt" readonly="true"/>  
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
						
						
						<!-- new -->
						
						 <div class="modal fade" id="imagemodal_v" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>
                                    <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" target="_blank">
                                      
                                    <object style="width:100%;height:300px;"  id="imagepreview1" data="/visa/resources/images/${reevidence.paymentinfo.receipt}">
                                         </object> 
                                         </a>
 						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                             <div class="modal fade" id="imagemodal_docu" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						        <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" target="_blank">
						             
						          <object style="width:100%;height:300px;"  id="imagepreview1" data="/visa/resources/images/download3.png">
						             </object>
						             </a>
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                            
                            
                           
						
						<!-- new -->
						  	
					       
					    <%--    <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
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
						  
						  </c:if>  
						  
						 --%>
						  
						            	  
						  <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}"> 
						  		<!-- <div class="form-group" >  --> 
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control " id="pay-receipt" readonly="true"/>  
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
					            <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		   
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <c:choose>
					            
					                    <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document.file_name}" target="_blank">
					                    
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document.file_name}" >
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
						  
						  
						 <!--  UPLOAD POP UP ENDS -->

						  
						  	   <!-- ADD-MORE POP-UP LINK STARTS -->
						 
						  <div class="form-group text-center"> 
					
						  
						   
					              <a href="#" id="pop"  id="addmore"> 
					                       
					                    
					                
					                 						    Add More Documents
					                  
 				       		   </a>
					    
						  
						  
						  </div>
					
					      <!-- ADD-MORE POP-UP LINK ENDS -->
						
						  
						    <div class="form-group bg-backgrnd">  <div id="err" style="color: red;" align="center"></div>
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="dir_approval" path="dir_approval" >
							
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>
							   <%--  <form:option value="2">Need Further Details</form:option>	 --%>						  
							 </form:select> </div>
						  </div>  
						  
						  <br>
						  
					
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  
						  </div></div> 
						
							  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
					
					
						
						
								
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pre"  >Preview</button>							
 <a href="javascript:history.go(-1)">
                          
                          <button type="button" class="btn btn-primary rectborder" id="">Cancel</button>
                          </a>						    </div>	

                             </div>
						</form:form>
						
						
						
						
							

 					</div>
			    </div> 
            </div>
       </div>  
    </div> 
   
  
    
                              <!-- ADD MORE POP-UP PAGE STARTS-->  
    						  
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						             
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						            
						             <div class="modal-body" style="width:100%;height:auto;">
						             
						         
					<!--${pageContext.request.contextPath}/visa/addmore/${id}  -->

                             <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/reevidence/addmore/${id}" method="post"  enctype="multipart/form-data" >
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							     <option value="passport">Passport</option>
							    <option value="id proof">ID Proof</option>	
							    <option value="others">others</option>							  
							 </select></div> 
						   </div>
						  
						   <input type="hidden" value="/reevidence/checkavailability/directorapproval/${id }/${rstatus}/${pid}" name="page_path">
 
						   <div class="form-group" id="chose-file1" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file1"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file1" name="files" style="width: 100%;"/></div>
							    
							    <div class="col-sm-2 col-xs-2" >
								<img onclick="show_upload_option1()" id="addmore1" src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30"/>
								</div>
								
							</div>
						  
						  
						  <div class="form-group" id="upload-cat2" style="display:none;">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc2"></label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile2()" id="upld-doc2" name="doc_type">
						        <option disabled="disabled" selected="selected" value="select">select</option>
							    <option value="passport">Passport</option>
							    <option value="id proof">ID Proof</option>
							    <option value="others">Others</option>
							    							  
							 </select></div> 
						   </div>
						  

						  <div class="form-group" id="chose-file2" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file2"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file2" name="files"/></div>
							    
							    <div class="col-sm-2 col-xs-2" >
								  <a><img  onclick="show_upload_option2()" id="addmore2"  src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30" /></a>
								</div>
							</div>
						  

						  <div class="form-group" id="upload-cat3" style="display:none;">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc3"></label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile3()" id="upld-doc3" name="doc_type">
							     <option disabled="disabled" selected="selected" value="select">select</option> 
							    <option value="passport">Passport</option>
							    <option value="id proof">ID Proof</option>
							    <option value="others">Others</option>							  
							 </select></div> 
						   </div>
						  

						  <div class="form-group" id="chose-file3" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file3"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file3" name="files"/></div>
							   
							    <div class="col-sm-2 col-xs-2" >
								  <img id="addmore3"  src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30" onclick="show_upload_option3()" />
								</div>								 
							</div> 
				
				 
				             <div class="form-group text-center">
				                 
				              <button type="submit" class="btn btn-primary rectborder">Submit</button>
				               </div>
						          </form:form>
						            
						            
						            
						            <!-- ADD MORE POP-UP PAGE ENDS--> 
						            
						            
						           
						              </div>
						           
						           </div>
						         </div>
                             </div>
    
    
    
     
    <!--main body part**ends-->
    
</tiles:putAttribute>
</tiles:insertDefinition>
