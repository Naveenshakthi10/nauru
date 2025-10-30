<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
     
 
 <!--main body part starts-->
    <div class="container">  

        <div class="maindiv">    

		    <div class="panel panel-default panel-style">  
		      
		        <div class="panel-body panel-border-black">  
		    
				    <div class="tbll">
						<h1>VISA CANCELLATION APPLICATION</h1>  
						<br/><br/>
						
						<form:form action="${pageContext.request.contextPath}/cancel/application/${rid}/preview/submit?visaid=${visaid}&passid=${passid}" method="post" commandName="cancell">  
							<div class="form-class-nw" >
<%-- <c:out value="${cancell.id }"></c:out>
<c:out value="${rid}"></c:out>
<c:out value="${idd }"></c:out> --%>


								<div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="visa-no" readonly="true"  value="${visainfo.visa_number}"  path=""/>  
								    </div> 
								</div>


								<div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${passport_info.passport_num}" path="" id="passportno" readonly="true"/>  
									</div> 
								</div>
									  

								<div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${passport_info.sur_name}" path="" id="sname" readonly="true"/>  
									</div>
							    </div> 
									  
			                          
							    <div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${passport_info.first_name}" path="" id="fname" readonly="true"/>
									</div>
								</div>  
									    

							    <div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${passport_info.middle_name}" path="" id="mname" readonly="true"/>  
									</div> 
								</div>
									  <%-- 
															<div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="">Date of Birth</label>  
									    <div class="col-sm-5 col-xs-10"><div class='' id=''>
						                    <form:input type='text' class="form-control preview-style" readonly="readonly" path="" value="${applicant.passport_info.dob}"/>
					                    </div></div>
							    </div>  --%>


							    <div class="form-group lg-inp">  
									<label class="col-sm-4 col-xs-12" for="addr">Address</label>  
									<div class="col-sm-5 col-xs-10"> <textarea class="form-control preview-style lg-inp" value="" id="addr" readonly="true" >${passport_info.address}</textarea>
									</div>
							    </div> 
							    <br/>

							    <div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
									<div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.phone}"  path="" id="phno" readonly="true"/>  
									</div>
								</div> 
									  

							    <div class="form-group">  
									<label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
									<div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control preview-style" value="${applicant.email}"  path="" id="emailid" readonly="true"/>  
									</div>
								</div> 
									  

								
								
								  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${passport_info.gender}" class="form-control preview-style" id="gendr" readonly="true"/></div>  
						  </div> 
						  
						  <fmt:formatDate value="${passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control preview-style" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>  
									  

							    <div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${passport_info.nationality}" path="" id="nationality" readonly="true"/>  
									  </div> 
								</div>
									  
<%-- 
								   <c:set value="${applicant.visainfo.visa_type }" var="type"></c:set>
							<c:if test="${type==1}">
							<c:set var="business" value="Business"></c:set>
							</c:if>
							<c:if test="${type==2}">
							<c:set var="business" value="Education"></c:set>
							</c:if>
							<c:if test="${type==3}">
							<c:set var="business" value="Residence"></c:set>
							</c:if>
							<c:if test="${type==4}">
							<c:set var="business" value="Visit"></c:set>
							</c:if>
							<c:if test="${type==5}">
							<c:set var="business" value="Others"></c:set>
							</c:if>
							 --%>
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${visainfo.visa_type }" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${visainfo.classification}" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
<%-- 						<form:hidden path="visainfo.visa_type" value="${applicant.visainfo.classification}"/>
 --%>			
									  
									  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category }" class="form-control preview-style" id="categry" readonly="true"/></div>  
						  </div> 

						  
						  
						  
						  
							    
						<!-- UPLOAD DOCUMENTS -->		  
								
							<!-- 	<div class="form-group" >  
									   <label class="col-sm-4 col-xs-12" for="">Upload Documents</label>  
									    <div class="col-sm-5 col-xs-10">
									    <input  type="text" class="form-control preview-style" readonly/>
									   </div>
							    </div>  -->
							    
							     <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						   		  <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />

							    <div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  						 
									    <div class="col-sm-5 col-xs-10"><div class='' id=''>
						                    <%-- <form:input type='text' class="form-control preview-style" value="${applicant.arrival_date}" path="" readonly="true"/> --%>
						                       <form:input type='text' value="${arivaldate}" path=""  class="form-control preview-style" readonly="true"/>			                   
					                    </div></div>
							    </div> 
						<c:if test="${! empty visainfo.duration}">		
						 <c:set value="${visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur == 1}">
							
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Month" readonly="true"/>  
						 </div>
						 </div> 
							
						</c:when>
							
						<c:when test="${dur>12 }">
						<c:set value="${dur/12 }" var="year"></c:set>
							
						<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control preview-style" id="" path="" value="${final1} Years" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:otherwise>
					    <div class="form-group">  
					    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
					    <div class="col-sm-5 col-xs-10">
						<form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Months" />  
						  
						</div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						</div> 
						</c:otherwise>
						</c:choose>
						</c:if>	
					
						 <%-- <form:hidden path="visainfo.duration"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/> --%>
						 
									  

								<%-- <div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
									
									    <div class="col-sm-5 col-xs-10"><div class='' id=''>
						                    <form:input type='text' class="form-control preview-style"  value="${applicant.departure_date}" path="" readonly="true"/>
						                    <form:input type='text' value="${departuredate}" path=""  class="form-control preview-style" readonly="true"/>
					                    </div></div> 
							    </div>  --%>
							    
							    
							  <fmt:formatDate value="${visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     
						     
						      <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Visa Issued Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="" value="${parivaldate}" class="form-control preview-style" readonly="true"  />
			                   
		                    </div></div>
						  </div> 
 
                        <%--       <c:set value="${renewal.visainfo.issued_date}" var="issue_date"></c:set> --%>
                                             
 
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${pdeparturedate }" path="" class="form-control preview-style" readonly="true" />
			                    
		                    </div></div>
						  </div> 
							    
									  

							    <div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="">Visa Cancellation Request Date</label>  
									   
									    <div class="col-sm-5 col-xs-10"><div class='' id=''>
						                    <form:input type='text' class="form-control preview-style"  path="cancel_requestdate" readonly="true"/>
						                   
					                    </div></div>
								</div> 
								
								
									<div class="form-group lg-inp">  
								    <label class="col-sm-4 col-xs-12" for="">Reason For Visa Cancellation</label>  
								    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control preview-style lg-inp" readonly="true" id="" path="reason"/> 
								    </div>
								</div>

								<%-- <div class="form-group">  
									    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="client-dept-sponsr" readonly="true" value="${applicant.sponsor_name}" path=""/>  
									  </div> 
								</div> --%>

								<div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
								    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control preview-style" readonly="true"  id="officer-name" path="officer_name"/>  
								    </div> 
								</div>




                              <%--  <c:out value="${cancell.applicant_id }"></c:out>
                               <c:out value="${cancell.visa_id }"></c:out> --%>

                                <form:hidden path="applicant_id" value="${cancell.applicant_id }"/> 
		                        <form:hidden path="visa_id" value="${cancell.visa_id }"/> 
							  <form:hidden path="passport_id" value="${cancell.passport_id }"/> 
							  
						<%--   <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		   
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
							
 
							    
								<div class="form-group lg-inp">  
									    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
									    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control preview-style lg-inp" id="remarks" readonly="true" path="remarks" />
									  </div>
							    </div> 
									  
									  
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Last Updated Details</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remark_details" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
									  
									  
								<br/>	
								
								
												
								

						    <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                    
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_history_preview">
								  <thead>
								    <tr>      								      
								      <th class="c-black">Visa No.</th>
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Name</th>
								     <!--  <th class="c-black ndisplay">DOB</th> -->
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

							
							<br/>
							
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_pass_preview">
								  <thead>
								    <tr>      
								      <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>
								     <!--  <th class="c-black ndisplay">Issuing Country</th>
								      <th class="c-black ndisplay">Place Of Issue</th>
								      <th class="c-black">Issued Date</th>
								      <th class="c-black">Expiration Date</th>
								      <th class="c-black">Passport Type</th> -->		     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>
								
								<br/>
								
						<div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Previous Documents</label> </div>
						 
						
						
						 <!-- PREVIOUS DOCUMENTS VIEW -->
<%-- 						 <c:out value="${pdocuments }"></c:out>
 --%>				<%-- 			  <c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="pdocument" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${pdocument.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ pdocument.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_p${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_p${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						             <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ pdocument.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ pdocument.file_name }" target="_blank">Download</a>
						             
						              
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						   --%>
						   
						    		 	<c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_p${loop.index }"> 
					               
					                <c:choose>
					            
					                  <c:when test="${final2 == 'doc' || final2 == 'docx'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   </a>
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_p${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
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
										</object>--%>
										<a href="${pageContext.request.contextPath}/resources/images/${document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						   
						   
						  
						  
						 
						 
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
						 
						 <hr>
						 
                          <!--  DOCUMENTS VIEW -->
                           
                         <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Cancel Documents</label> </div>
                           
                           	  
                     <%--       	  
						  <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		   
					       		   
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
						             
						              
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if>  --%>
						  
						  		  <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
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
					              
					              </a>
						  
					              <%-- <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		    --%>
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
						             
						             
						             <%-- 
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object> --%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             </div>
					       
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  												  
                              <!--  DOCUMENTS VIEW -->
								
								
								
								
							    <div class="form-group text-center">
									<button type="submit" class="btn btn-primary rectborder">Submit</button>
							                                   
                					  <button type="button" id="edit_preview223" onclick="window.location.href='/visa/cancel/applications/${rid}/${idd }?param=${search_value}&visaid=${visaid}&passid=${passid}'"  class="btn btn-primary rectborder"> Edit </button>    	    
                        
                        
								</div>						    
							</div>
						</form:form>		
					</div>			
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
    
    
    </tiles:putAttribute>
  </tiles:insertDefinition>
  