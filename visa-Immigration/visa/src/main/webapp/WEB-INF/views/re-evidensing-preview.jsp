<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container"> 
    <div class="maindiv"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>PREVIEW RE-EVIDENCING</h1>  
					<br/>
					<br/>
					<%-- <c:out value="${sav_id }"></c:out> --%>
				      <form:form action="${pageContext.request.contextPath}/renewal/re-evidensing1/${aid}/${revid}/preview/submit?visaid=${visaid}&passid=${passid}" enctype="multipart/form-data" method="post" commandName="reevidence"  >    <!-- enctype="multipart/form-data" -->
					
					    	<div class="form-class-nw" >
					   	  <form:hidden path="passport_info.country_name"/>
					      <form:hidden path="Id"/>
					      
					     <form:hidden path="passport_info.id"/>
						 <form:hidden path="visainfo.id"/>
					     <form:hidden path="re_visaid"/>
					     <form:hidden path="re_passid"/>
					      
					    	
					    	 <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="" cssClass="error"/></span></div>
					    	 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Re-Evidence Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control preview-style" path="reevidence_requestdate" id="quantity11" readonly="true"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                   
		                       
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="" cssClass="error"/></span></div> 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">New Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control preview-style" id="passportno" name="passport_num" readonly="true"/></div>  
						 	
						  </div> 
						 
						 <form:hidden value="Business" path="" class="form-control" id="visa-type"/> 
                        
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Old Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.passport_num}"  id="passportno" path="" readonly="true" />  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" class="form-control preview-style" id="sname" path="passport_info.sur_name" readonly="true" />  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" class="form-control preview-style"  id="fname" path="passport_info.first_name" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="" id="mname" path="passport_info.middle_name" readonly="true" />  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" id="addr" path="passport_info.address" readonly="true"></form:textarea>  
						  
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="phno" value="${applicant.phone}" path="" readonly="true"/>  
						  </div></div> 
						  

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control preview-style" value="${applicant.email}" id="emailid" path="" readonly="true"/>  
						  </div></div> 
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control preview-style" value="" path="passport_info.gender" id="gendr"  readonly="true"/>  
						  </div> </div>
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control preview-style" value="" path="passport_info.dob" id="dob"  readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="nationality" value="" path="passport_info.nationality" readonly="true"/>  
						  </div> </div>
						  
						  
                        <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_issueddate" id="pass_issue" readonly="true" />
                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true" />
                            </div></div>
                          </div>
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${visainfo.visa_number}" path="" class="form-control preview-style" id="visa-no" readonly="true"/>  
						  </div> </div>  
						  <form:hidden path="visainfo.visa_number"/> 
						  
						    
						<%--    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="" cssClass="error"/></span></div>
					    	 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Issued Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control preview-style" path="passport_info.create_date" id="quanti" readonly="true"/>
			                    
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                   
		                       
						  </div> 
						  
						  
						  

				

                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="create_date" cssClass="error"/></span></div>
    
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control preview-style" path="passport_info.write_date" id="quantity2" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
			                   
		                    </div></div>
						  </div>  --%>
						  
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control preview-style" id="officer-name" value="${username}" path="officer_name" readonly="true"/>  
						  </div> </div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" id="remarks" path="remarks"></form:textarea>  
						  </div>
						 
						  </div> 

	
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Last Updated Details</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remark_details" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
						
						



			 
                          <!--  DOCUMENTS VIEW -->
                           
                         <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Re-Evidence Documents</label> </div>
                           
                           	  
                           	  
						  <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						  		
						  		<div class="form-group" >  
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
						  
						  <%--  <c:if test="${not empty renewal.id }">
							<form:hidden path="Id" value="${rid}"/>
							</c:if> --%>
						  
                              <!--  DOCUMENTS VIEW -->
                           
						
							<br/>
						  <div class="form-groupdiv text-center VisaInfo">
						  <button type="submit" class="btn btn-primary rectborder">Submit</button>
                          <button type="button" id="edit_preview22" onclick="window.location.href='/visa/renewal/re-edit/${aid}/${sav_id}?param=${search_value}&visaid=${visaid}&passid=${passid}'"  class="btn btn-primary rectborder"> Edit </button> 				    </div>
						    </div>
						</form:form>				
			    </div> 
            </div>
            
            </div>
    
      </div> 
    </div>  
    <!--main body part**ends-->

</body>
</tiles:putAttribute>.
</tiles:insertDefinition>