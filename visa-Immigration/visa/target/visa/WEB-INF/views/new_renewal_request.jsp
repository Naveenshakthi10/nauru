<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>NEW VISA RENEWAL APPLICATION</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/renewal/newapplication/preview" method="post" commandName="newapplicant" >  
					    	<div class="form-class-nw" >
					    	
					    	
					    	<div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.request_date" cssClass="error"/></span></div>
					    	
					    <%-- 	 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="visainfo.request_date" id="quantity11"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                   
		                       
						  </div> 
						   --%>
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.visa_number" cssClass="error"/></span></div> 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="visainfo.visa_number" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="passportno" name="passport_num"/></div>  
						 	
						  </div> 
						  
						  
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.passport_num" cssClass="error"/></span></div> 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="passportno" name="passport_num"/></div>  
						 	
						  </div> 
						 
                          <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.sur_name" cssClass="error"/></span></div>

                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sname" onblur="this.value=removeSpaces(this.value)" path="passport_info.sur_name" /></div>  
							
							
						  </div> 
						  

                           <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.first_name" cssClass="error"/></span></div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" onblur="this.value=removeSpaces(this.value)" path="passport_info.first_name"/></div> 
						    
						     
						    </div> 
						    	 
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label>
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.middle_name" cssClass="error"/></span></div>
					    	
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" onblur="this.value=removeSpaces(this.value)" path="passport_info.middle_name"/></div>  
						
						 
						  
						  </div> 
						  
                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.address" cssClass="error"/></span></div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="addr" onblur="this.value=removeSpaces(this.value)" path="passport_info.address"></form:textarea></div>  
						   
						  
						  </div> 
						  <br/>


                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="phone" cssClass="error"/></span></div>
								

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="quantity" path="phone"/></div>  
						 
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="email" cssClass="error"/></span></div>
						 
						  
						   <div style="height:20px;color:red;"><label class="col-sm-4 col-xs-12"></label ><span class="col-sm-5 col-xs-10"></span></div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="emailid" path="email" onblur="this.value=removeSpaces(this.value)"/></div>
						    
						  </div>
						  
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.gender" cssClass="error"/></span></div>

						  <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="passport_info.gender">
						   <form:option value="no" >select</form:option> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>	 				  
							 </form:select></div>
						  </div> 

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select multiple="single" class="form-control"  id="gendr" path="passport_info.gender">
							     <form:option value="" label="Select Filter" />
							     <form:options></form:options> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							    <form:option value="Others">Others</form:option>	
							   				  
							 </form:select></div>
						  </div>  --%>
						  
						  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.nationality" cssClass="error"/></span></div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" path="passport_info.nationality"  /></div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   
						  </div> 
						  
						  
						  
						   
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.visa_type" cssClass="error"/></span></div>
						

						  <div class="form-group" id="gen">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="visa-type" path="visainfo.visa_type">
							   <form:option value="9" >select</form:option> 
							    <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>							  
							 </form:select></div>  
						  </div> 

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="visa-type" path="visainfo.visa_type">
							    <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>							  
							 </form:select></div>  
						  </div>  --%>
						  
						  
						  
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.category" cssClass="error"/></span></div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <form:option value="no" >select</form:option> 
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    <%-- <form:option value="Others">Others</form:option>	 --%>						  
							 </form:select></div>  
						  </div> 

					<%-- 	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    <form:option value="Others">Others</form:option>							  
							 </form:select></div>  
						  </div>  --%>
						  
						
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
							    <form:option value="no" >select</form:option> 
							    <form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>	
							    <form:option value="0">Others</form:option>						    					  				    					  
							</form:select></div> 

</div> --%>


						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Date Visa Issued</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'><!-- <div class='date' id='datetimepicker1'>  -->
			                    <form:input value="" path="arrival_date" type='text' class="form-control datepicker "  />  <!-- id="date-visa-issued"  -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 


                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="arrival_date" cssClass="error"/></span></div>
    
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min" path="arrival_date" id="quantity2" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
			                   
		                    </div></div>
						  </div> 
						  

							  
  							<div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.duration" cssClass="error"/></span></div>
						  

							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
							    <form:option value="9" >select</form:option> 
							    <form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>	
							    <form:option value="0">Others</form:option>						    					  				    					  
							</form:select></div> 
							
							
							 <!-- <div class="col-sm-5 col-xs-10" id="dur"><input  type="text" class="form-control "  id="duratn2"/></div> -->
							 
						  </div> 
						  
						 
						  
						   <div style="" class="form-group" id="dur">  	
						     <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.months" cssClass="error"/></span>
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.duration_type" cssClass="error"/></span>
					    	</div>
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:input class="form-control "  id="mon" type="text" path="visainfo.months" maxlength="2" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:select class="form-control"  path="visainfo.duration_type" id="dur_type">
						     <form:option value="9">select</form:option>
						     <form:option value="0">Years</form:option>	
							 <form:option value="1">Months</form:option>						    					  				    					  
							</form:select>
						  </div> </div>
						 

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
							    <form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>	
							    <form:option value="Others">Others</form:option>						    					  				    					  
							</form:select></div> 
							
							
							 <!-- <div class="col-sm-5 col-xs-10" id="dur"><input  type="text" class="form-control "  id="duratn2"/></div> -->
							 
						  </div>  --%>
						  <%-- <div style="" class="form-group" id="dur">  	
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-5 col-xs-10" ><form:input class="form-control " id="duratn2" type="text" path="visainfo.duration" /></div>
						  </div> --%>
						  

						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="departure_date" cssClass="error"/></span></div>
						  
						 <%--  <div style="height:20px;color:red;"><label class="col-sm-4 col-xs-12"></label ><span class="col-sm-5 col-xs-10"><form:errors path="visainfo.request_date" cssClass="formError"/></span></div> --%>
						  <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min" path="departure_date" id="quantity3"  />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
			                    
		                    </div></div> 
						  </div> 
						  
						  
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value=""  path="visainfo.expiry_date"  class="form-control datepicker"  /> <!-- id="visa-exp-date" -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control" path="visainfo.request_date"/>
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div>
		                      <form:errors path="visainfo.request_date" cssClass="error"></form:errors>  
						  </div>  --%>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr" path="sponsor_name"/></div>  
						 
						  </div> 
						  
						  
			<%-- 			  
						  
						  
						  
					  
       <!--    UPLOAD DOCUMENTS  -->

						   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							    <option value="passport">Passport</option>
							    <option value="id proof">ID Proof</option>	
							    <option value="others">Others</option>						  
							 </select></div> 
						   </div>
						  


						   <div class="form-group" id="chose-file1" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file1"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file1" name="files"/></div>
							    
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
							    <option value="others">others</option>
							    							  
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
							
							<c:out value="${applicantbean.id}"></c:out>
							
							<c:if test="${not empty applicantbean.id }">
							
							<form:hidden path="Id"/>
							</c:if>
				              <!--UPLOAD DOCUMENTS-ENDS -->
				 
				 
				  --%>
				 	  
				 	  
				 <%-- 	  
				 	  
				 	  
						  <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail doc_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		      <c:out value="${document.id }"></c:out>
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
				  --%>
				 
				 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" id="officer-name" value="${username}" path="officer_name" readonly="true"/>  
						  </div> </div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  
						  </div>
						 
						  </div> 
						  
					
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="remarks">Officer:${username} Date:${date}</textarea> 
						  </div></div> 
						  
					<form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>

							<br/>
						  <div class="form-groupdiv text-center VisaInfo">
							  <button type="submit" class="btn btn-primary rectborder">Preview</button>
							  <button class="btn btn-primary rectborder" id="cancel">Cancel</button>      			    
						    </div>
						    </div>
						</form:form>				
			    </div> 
            </div>
            
            </div>
    
       
    </div>  
    <!--main body part**ends-->

</body>
</tiles:putAttribute>.
</tiles:insertDefinition>