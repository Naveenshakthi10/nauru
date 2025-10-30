<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA APPLICATION - DIRECT ENTRY</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/visa/visaentry/preview" method="post" commandName="newapplicant"  enctype="multipart/form-data">  <!-- applicantvisa -->
					    	
					  <div class="form-class-nw" >  	
					    	
					    	 <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.request_date" cssClass="error"/></span></div>
					    
					    <div id="req_date_error" class="error_cus" style="color: red;" align="center">Enter Date	</div>
					    	 
					   	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_max" path="visainfo.request_date" id="quantity11"/><!-- visainfo.request_date -->
			                   
		                    </div></div>
						  </div> 
						  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.visa_number" cssClass="error"/></span></div> 
						 
								    <div id="vno_error" class="error_cus" style="color: red;" align="center">Enter Visa number	</div>
						 
						 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="visainfo.visa_number" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="visa_number" name="visa_num"/></div>  
						 	
						  </div> 
						  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.passport_num" cssClass="error"/></span></div> 
											 
					   <div id="pass_error" class="error_cus" style="color: red;" align="center">Enter Passport Number</div>
						  
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="passportno1" name="passport_num"/><!-- passport_info.passport_num -->
						    </div>  
						 	
						  </div> 
						 
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.sur_name" cssClass="error"/></span></div>
      
      						 						  <div id="sname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
                       
                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sname" onblur="this.value=removeSpaces(this.value)" path="passport_info.sur_name" /></div>  <!-- passport_info.sur_name -->
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.first_name" cssClass="error"/></span></div>
						 
						 						  <div id="fname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
						 
						 
							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" onblur="this.value=removeSpaces(this.value)" path="passport_info.first_name"/><!-- passport_info.first_name -->
						    </div> 
						    </div> 
						    
						     <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label>
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.middle_name" cssClass="error"/></span></div>
					    		 
						
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" onblur="this.value=removeSpaces(this.value)" path="passport_info.middle_name"/></div>  <!-- passport_info.middle_name -->
						  
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.address" cssClass="error"/></span></div>
   
   
                       
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="addr" path="passport_info.address"></form:textarea></div>  <!-- passport_info.address -->
						  </div> 
						  <br/>
						  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="phone" cssClass="error"/></span></div>
							
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="quantity" path="phone"/></div>  <!-- phone -->
						 
						  </div> 
						  
						<div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="email" cssClass="error"/></span></div>
						 
						    <div id="email_error" class="error_cus" style="color: red;" align="center">Invalid Email</div>
						  
						   <div style="height:20px;color:red;"><label class="col-sm-4 col-xs-12"></label ><span class="col-sm-5 col-xs-10"></span></div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="emailid" path="email" onblur="this.value=removeSpaces(this.value)"/></div><!-- email -->
						    
						  </div>
						 
						 
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.gender" cssClass="error"/></span></div>
						  
						  <div id="gender_error" class="error_cus" style="color: red;" align="center">Select Gender</div>
						 
						  <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender<span class="required"> *</span></label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="passport_info.gender"><!-- passport_info.gender -->
						   <form:option value="no" >select</form:option> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>	 				  
							 </form:select></div>
						  </div> 
						  
						  
						  
						  	<div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date of Birth</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.dob" id="dob" />

                            </div></div>
                          </div>





						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.nationality" cssClass="error"/></span></div>
						  
					
						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" path="passport_info.nationality"  /></div><!-- passport_info.nationality -->   <!-- onblur="this.value=removeSpaces(this.value)" -->
						   
						  </div>  --%>
<div id="nation_error" class="error_cus" style="color: red;" align="center">Enter Nationality</div>
						  
						  	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="nationality" path="passport_info.country_name"  />
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control" id="nationality_code" path="passport_info.nationality" readonly="true"  />
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 
						  
						  
						  		
					<div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.passport_issueddate" id="pass_issue" />

                            </div></div>
                          </div>
					
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_min validation_directentry" path="passport_info.passport_expirydate" id="pass_expiry" />

                            </div></div>
                          </div>
					
						  
						  
						  
                          <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.visa_type" cssClass="error"/></span></div>
				
						<div id="visa_type_error" class="error_cus" style="color: red;" align="center">Select Visa type</div>
						

						  <div class="form-group" id="gen">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control" id="visa-type" path="visainfo.visa_type">
							   <form:option value="no" >select</form:option>
							 
							       <c:if test="${!empty visatypes }">
				 
				                  <c:forEach items="${visatypes}" var="visatypes">	
				 	      
                                  <form:option value="${visatypes}">${visatypes}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 
							 				  
							 </form:select></div>  
						  </div> 
                            
                         
                         	<c:if test="${empty newapplicant.visainfo.classification }">
						<div id="visa_classi_error" class="error_cus" style="color: red;" align="center">Select Visa Classification</div>

                         
					   		<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                     </c:if>
                            
                    	<c:if test="${!empty newapplicant.visainfo.classification }">   
                    	
                       <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
						   <form:option  hidden="hidden" value="${newapplicant.visainfo.classification}"  selected="true" disabled="disabled" style="color:red;" >${newapplicant.visainfo.classification}</form:option>                               
							   
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                       
                       </c:if>
                             
						  
                         
                <form:hidden path="passport_info.rev_id"/>
				<form:hidden path="passport_info.app_id"/>
				<form:hidden path="passport_info.id"/>
				<form:hidden path="visainfo.id"/>
				<form:hidden path="passport_info.previous_passid"/>
                         
                            
                            
                            
					
					 	  
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.category" cssClass="error"/></span></div>
						  
   						<div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>

                            <c:if test="${empty newapplicant.visainfo.category  }">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <form:option value="0" >select</form:option>
							    </form:select></div>  
						  </div> 
						  
						  </c:if>
						
						 <c:if test="${!empty newapplicant.visainfo.category }">
						   
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category" value="">
                            
                            <c:if test="${newapplicant.visainfo.category == 0}">
						  
						    <form:option value="0" >select</form:option> 
 							</c:if>
 							<c:if test="${newapplicant.visainfo.category !=0 }">
 							      
                             <form:option  hidden="hidden" value="${newapplicant.visainfo.category}"  selected="true" disabled="disabled" style="color:red;" >${category}</form:option>                               
							</c:if>                            
							 </form:select></div>  
						  </div> 
						    
						
						    </c:if>
						  
						  
						  
					<%-- 	  <form:hidden  path="passport_info.rev_id" id="revid"/>
						  <form:hidden path="passport_info.app_id" id="aid"/> --%>
						  
						  
						  <%-- <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="arrival_date" cssClass="error"/></span></div>
    
        
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_max" path="arrival_date" id="quantity2" /><!-- arrival_date -->
			                  
		                    </div></div>
						  </div> 
						  

						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="departure_date" cssClass="error"/></span></div>
						  
						  
						  <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="departure_date" id="quantity3"  /><!-- departure_date -->
			                   
		                    </div></div> 
						  </div> 
						   --%>
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.issued_date" cssClass="error"/></span></div>
   					
   						<div id="issue_error" class="error_cus" style="color: red;" align="center">Enter Date</div>
						  
						
						  <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Visa Issued Date<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'> <!-- datepicker_max -->
			                    <form:input type='text' class="form-control datepicker_direct_issue" path="visainfo.issued_date" id="dir_issue"  /><!--  -->
			                   
		                    </div></div> 
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.expiry_date" cssClass="error"/></span></div>
						  
   						<div id="exp_error" class="error_cus" style="color: red;" align="center">Enter Date</div>
						<div id="exp_iss_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
						   <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Visa Expiry Date<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'> <!-- datepicker -->
			                    <form:input type='text' class="form-control datepicker_prev_past" path="visainfo.expiry_date" id="dir_expiry"  /> <!-- quantity3 --><!-- visainfo.expiry_date -->
			                   
		                    </div></div> 
						  </div>
						  

					
					<%-- 	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr" path="sponsor_name"/></div> <!-- sponsor_name --> 
						 
						  </div> 
					   --%>
					   
					   	 <%--  <div class="form-group">     
					   	     <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   
						   <c:if test="${! empty applicantbean.sponsor_name}">
				        <option value="${applicantbean.sponsor_name}">${applicantbean.sponsor_name}</option>
						   
						   
						   </c:if>
						   
						   <c:if test="${empty applicantbean.sponsor_name}">
						     <option value=""   disabled="disabled" selected="selected">select</option>
						    	</c:if>					    					  				    					  
							</form:select></div>
							
						 
						  </div>  --%>
						  
						  
						  
						<%--   
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
 				    	
                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   
						   <c:if test="${! empty newapplicant.sponsor_name}">
				        <option value="${newapplicant.sponsor_name}">${newapplicant.sponsor_name}</option>
						   
						   
						   </c:if>
						   
						   <c:if test="${empty newapplicant.sponsor_name}">
						     <option value=""   disabled="disabled" selected="selected">select</option>
						    	</c:if>					    					  				    					  
							</form:select>
 
                                  </div>
                              
						    	<div class="col-sm-6 col-xs-4 sp" id="sp">
						             <form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div>
       
						   --%>
				 
				 
				 
				 	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   <c:if test="${! empty newapplicant.sponsor_name}">
				       		 <option value="${newapplicant.sponsor_name}">${newapplicant.sponsor_name}</option>
						   </c:if>
						   
						   <c:if test="${empty newapplicant.sponsor_name}">
						     <option value=""   disabled="disabled" selected="selected">select</option>
						    	</c:if>					    					  				    					  
							</form:select>
 							</div>   
						  </div>
						  
						 <div id="sothr_error" class="error_cus" style="color: red;" align="center">Enter sponsor name</div>
						 <div class="form-group sp" id="sp" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other"  />
						  </div></div>
				 
				 
						 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" id="officer-name" value="${username}" path="officer_name" readonly="true"/>  
						  </div> </div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  <!-- remarks -->
						  </div>
						 
						  </div> 
						  
						  
		  <!--    UPLOAD DOCUMENTS  -->

						   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							    <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>				  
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
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>	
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
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>							  
							 </select></div> 
						   </div>
						  

						  <div class="form-group" id="chose-file3" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file3"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file3" name="files"/></div>
							   
							    <div class="col-sm-2 col-xs-2" >
								  <img id="addmore3"  src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30" onclick="show_upload_option3()" />
								</div>								 
							</div> 
							
							<%-- <c:out value="${applicantbean.id}"></c:out> --%>
							
							<c:if test="${not empty newapplicant.id }">
							
							<form:hidden path="Id"/>
							</c:if>
							
							
						<%--   <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  	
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
						   
						    <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}">  
<!-- 						  		<div class="form-group" >  
 -->						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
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
						   
						   
						  
						  
						
							<br/>
						  <div class="form-groupdiv text-center VisaInfo">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_submit1">Preview</button>
							  <button type="button" class="btn btn-primary rectborder" id="cancel_dir">Cancel</button>      			    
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