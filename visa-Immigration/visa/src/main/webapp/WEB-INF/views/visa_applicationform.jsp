<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<tiles:insertDefinition name="new_inner_Template">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA APPLICATION</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/visa/applynew" method="post" commandName="applicantbean" enctype="multipart/form-data">  
					    	<div class="form-class-nw" >
					    	
					    	
					    	 <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.request_date" cssClass="error"/></span></div>
					    	
					    	<div id="req_date_error" class="error_cus" style="color: red;" align="center">
					    	<!-- <label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"> -->Enter Date<!-- </span>
					    	 -->
					    	</div>
					    	
					    	 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_max" path="visainfo.request_date" id="quantity11"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                   
		                       
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.passport_num" cssClass="error"/></span></div> 
						  
						    <div id="pass_error" class="error_cus" style="color: red;" align="center">Enter Passport Number</div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="passportno" name="passport_num"/></div>  
						 	
						  </div> 
						  
						  	  <div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.passport_issueddate" id="pass_issue_f"  />

                            </div></div>
                          </div>
					
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'><!-- datepicker_min -->
                               <form:input type='text' class="form-control datepicker_pexp" path="passport_info.passport_expirydate" id="pass_expiry_f" />

                            </div></div>
                          </div>
					
						 
                          <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.sur_name" cssClass="error"/></span></div>
						 						  <div id="sname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>

                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sname"  path="passport_info.sur_name" /></div>  <!--  onblur="this.value=removeSpaces(this.value)" -->
							
							
						  </div> 
						  

                           <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.first_name" cssClass="error"/></span></div>
						 
						 						  <div id="fname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" path="passport_info.first_name"/></div> 
						    
						     
						    </div> 
						    	 
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label>
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.middle_name" cssClass="error"/></span></div>
					    	
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" path="passport_info.middle_name"/></div>  
						
						 
						  
						  </div> 
						  
						  
					
						  
						 
                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.address" cssClass="error"/></span></div>

<!-- 						  <div id="addr_error" class="error_cus" style="color: red;" align="center">Enter Address</div>
 -->						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  <!--  onblur="this.value=removeSpaces(this.value)" -->
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="addr"  path="passport_info.address"></form:textarea></div>  
						   
						  
						  </div> 
						  <br/>


                            <%-- <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="phone" cssClass="error"/></span></div>
								
 --%>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="quantity" path="phone"/></div>  
						 
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="email" cssClass="error"/></span></div>
						 
						    <!-- <div id="email_error" class="error_cus" style="color: red;" align="center">Enter Email</div> -->
						    <div id="email_error" class="error_cus" style="color: red;" align="center">Invalid Email</div>
						    
						   <div style="height:20px;color:red;"><label class="col-sm-4 col-xs-12"></label ><span class="col-sm-5 col-xs-10"></span></div>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="emailid" path="email" onblur="this.value=removeSpaces(this.value)"/></div>
						    
						  </div>
						  
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="passport_info.gender" cssClass="error"/></span></div>

						  <div id="gender_error" class="error_cus" style="color: red;" align="center">Select Gender</div>

						  <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender<span class="required"> *</span></label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="passport_info.gender">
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
<div id="nation_error" class="error_cus" style="color: red;" align="center">Enter Nationality</div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="nationality" path="passport_info.country_name"  />
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control" id="nationality_code" path="passport_info.nationality" readonly="true" />
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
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
                            
                          <div id="classi_error" class="error_cus" style="color: red;" align="center">Select Classification</div>
						  


					<c:if test="${empty applicantbean.visainfo.classification }">

					   		<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                     </c:if>
                            
                    	<c:if test="${!empty applicantbean.visainfo.classification }">   
                       <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
						   <form:option  hidden="hidden" value="${applicantbean.visainfo.classification}"  selected="true" disabled="disabled" style="color:red;" >${applicantbean.visainfo.classification}</form:option>                               
							   
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                       
                       </c:if>
                             
						  
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.category" cssClass="error"/></span></div>
						  
 						<div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>

                            <c:if test="${empty applicantbean.visainfo.category  }">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <form:option value="0" >select</form:option> 
							   			  
							 </form:select></div>  
						  </div> 
						  
						  
						  
						  </c:if>
						
						 <c:if test="${!empty applicantbean.visainfo.category }">
						    
						  <%--    <c:out value="inside edit${category }"></c:out> --%>
						    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category" value="">
                            
                            <c:if test="${applicantbean.visainfo.category == 0}">
						   <%--  <c:out value="category value"></c:out> --%>
						    <form:option value="0" >select</form:option> 
 							</c:if>
 							<c:if test="${applicantbean.visainfo.category !=0 }">
 							      
                             <form:option  hidden="hidden" value="${applicantbean.visainfo.category}"  selected="true" disabled="disabled" style="color:red;" >${category}</form:option>                               
							</c:if>                            
							 </form:select></div>  
						  </div> 
						    
						    <%-- <form:hidden path="visainfo.category"/> --%>
						    </c:if>
						  
						  
						  
						  <form:hidden  path="passport_info.rev_id" id="revid"/>
						  <form:hidden path="passport_info.app_id" id="aid"/>
						  <form:hidden path="passport_info.previous_passid"/>
						  <form:hidden path="paymentinfo.id"/>
				          <form:hidden path="paymentinfo.total_amount"/>
			              <form:hidden path="paymentinfo.processing_fee"/>
			              <form:hidden path="visainfo.director_id"/>
						  

				
						  
	

 


                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="arrival_date" cssClass="error"/></span></div>
    
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min_arr" path="arrival_date" id="quantity2" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
			                   
		                    </div></div>
						  </div> 
						  

							  
  							<div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.duration" cssClass="error"/></span></div>
						  
<%-- 						  <c:out value="${dur}"></c:out>
 --%>
 
                            <div id="duration_error" class="error_cus" style="color: red;" align="center">Select Duration</div>
 
							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
						   
						    <c:if test="${!empty dur}">
						    <form:option hidden="hidden" value="0 ">Others</form:option> 
						    </c:if>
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
						    <%--  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.months" cssClass="error"/></span>
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.duration_type" cssClass="error"/></span>
					    	</div> --%>
					    	
					    	<div class="yearmontherror">
									  <label class="col-sm-4 col-xs-12"></label>
									  <div id="month_error" class="error_cus col-sm-2 col-xs-10" style="color: red; display: block;" align="center">Enter Value</div>
									  <div id="year_error" class="error_cus col-sm-2 col-xs-10" style="color: red; display: block;" align="center">Select Year/Month</div>
							</div>
					    	
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:input class="form-control "  id="mon" type="text" path="visainfo.months" maxlength="2" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:select class="form-control"  path="visainfo.duration_type" id="dur_type">
						     <form:option value="9">select</form:option>
						     <form:option value="0">Years</form:option>	
							 <form:option value="1">Months</form:option>						    					  				    					  
							</form:select>
						  </div> </div>
						 

					
						  
                            <div id="arri_error" class="error_cus" style="color: red;" align="center">Enter Expiry date.</div>

						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="departure_date" cssClass="error"/></span></div>
						  
						 <%--  <div style="height:20px;color:red;"><label class="col-sm-4 col-xs-12"></label ><span class="col-sm-5 col-xs-10"><form:errors path="visainfo.request_date" cssClass="formError"/></span></div> --%>
						  <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
<%-- 			                    <form:input type='text' class="form-control datepicker_min" path="departure_date" id="quantity3"/>
 --%>			                    
			                    <form:input type='text' class="form-control datepicker_exp" path="departure_date" id="quantity3" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
			                    
		                    </div></div> 
						  </div> 
						  
						  	<fmt:formatDate value="${applicantbean.departure_date}" var="newdate" 
                                type="date" pattern="dd-MMM-yyyy" />
									  
						  <form:hidden path="" value="${newdate}" id="depdate"/>
						  
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   <c:if test="${! empty applicantbean.sponsor_name}">
				       		 <option value="${applicantbean.sponsor_name}">${applicantbean.sponsor_name}</option>
						   </c:if>
						   
						   <c:if test="${empty applicantbean.sponsor_name}">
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


						 <%--   <div class="sponsrerror" style="height:20px;">
									  <label class="col-sm-4 col-xs-12"></label>
									  <div class="col-sm-5 col-xs-12">
									  <div id="" class="col-sm-6 col-xs-10" style="color: red;" align="center"></div>
									 <div id="sothr_error" class="error_cus col-sm-6 col-xs-10" style="color: red;" align="center">Enter sponsor name</div>
									</div>
							</div>
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
 				    	
                                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   
						   <c:if test="${! empty applicantbean.sponsor_name}">
				        <option value="${applicantbean.sponsor_name}">${applicantbean.sponsor_name}</option>
						   
						   
						   </c:if>
						   
						   <c:if test="${empty applicantbean.sponsor_name}">
						     <option value=""   disabled="disabled" selected="selected">select</option>
						    	</c:if>					    					  				    					  
							</form:select>
 
                                  </div>
                              
						    	<div class="col-sm-6 col-xs-4 sp" id="sp">
						             <form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> --%>
					  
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
							
							<c:if test="${not empty applicantbean.id }">
							
							<form:hidden path="Id"/>
							</c:if>
							
							<%-- <c:out value="${cat_id}"></c:out>
							
								<c:if test="${not empty cat_id}">
								
								<c:out value="${cat_id}"></c:out>
							
							<form:hidden path="visainfo.category" value="${cat_id}"/>
							</c:if>
							 --%>
							
				              <!--UPLOAD DOCUMENTS-ENDS -->
				 
				 
 <%-- <form:hidden path="visainfo.category" value="${applicantbean.visainfo.category}" /> --%>
 
 
				 	    <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					               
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
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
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
										</object>--%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
						  
				 
				 
				 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" id="officer-name" value="${username}" path="officer_name" readonly="true"/>  
						  </div> </div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  
						  </div>
						 
						  </div> 
						  
						  
<%-- 						  <c:out value="${lastupdated}"></c:out>
 --%>						  
						  <c:choose>
						  
						  
						  <c:when test="${!empty lastupdated}">
						  
						
						  
						 <%--  <c:when test="${!empty lastupdated }"> --%>
						  
						 <%--  <c:out value="hello"></c:out> --%>
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea  class="form-control lg-inp" id="remarks" readonly="true">${lastupdated}</textarea> 
						  </div></div> 
						  
				<form:hidden path="remark_details" value="${lastupdated}"/>
						  
						 
						  </c:when>
						  
						
						 <c:otherwise>
					
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="remarks" readonly="true">Officer:${username} Date:${date}</textarea> 
						  </div></div> 
						  
					<form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
						  
						</c:otherwise>
						
						</c:choose>
						  
						 
							<br/>
						  <div class="form-groupdiv text-center VisaInfo">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_submit" disabled>Preview</button>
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