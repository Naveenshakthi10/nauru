<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>


<tiles:insertDefinition name="new_inner_Template">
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
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}/preview" method="post"  commandName="applicantinfo" id="myForm">
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control" id="passportno" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
		                  <form:hidden path="create_date"/>
		                  <form:hidden path="passport_info.id"/>
						  <form:hidden path="visainfo.id"/>
						  <form:hidden path="passport_info.previous_passid"/>
						  <form:hidden path="paymentinfo.id"/>
					      <form:hidden path="paymentinfo.is_invoiced"/>
<%-- 					      <form:hidden path="passport_info.country_name"/>
 --%>						  
                          
                           <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-hist" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="pass-details" data-target="#demo2">Passport Details</button>   
						    </div>
                          
                           <div class="collapse" id="demo1" >
						    <fieldset class="fieldsetstyle field-custom" >
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                   
			                    <table class="table table-bordered table-responsive table-condensed" id="results">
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
							
								
				
							<div class="collapse" id="demo2">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1">
			                   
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
                          
                          
     <div id="sname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname"/>  
						  </div></div> 
						  
     <div id="fname_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" path="passport_info.first_name"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" path="passport_info.middle_name"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp" id="addr" path="passport_info.address"/> 
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" path="phone"/>  
						  </div></div> 
						  
<div id="email_error" class="error_cus" style="color: red;" align="center">Invalid Email</div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" id="emailid" path="email"/>  
						  </div></div> 
						  
						  
						 
						  
						    
						 <%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="passport_info.gender" readonly="true"/>  
						  </div></div>  --%>
						  
						  
	<div id="gender_error" class="error_cus" style="color: red;" align="center">Select Gender</div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control"  id="gendr" path="passport_info.gender">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>	
							     <form:option value="Others">Others</form:option>							  
							 </form:select>
						  </div> </div>
			<div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date of Birth</div>
						
							<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.dob" id="dob" />

                            </div></div>
                          </div>
						
						

						  <%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" path="passport_info.nationality"/>  
						  </div> </div>
						   --%>
			<div id="nation_code_error" class="error_cus" style="color: red;" align="center">Enter a valid Nationality</div>					  
						   
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="nationality" path="passport_info.country_name"  />
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control" id="nationality_code" path="passport_info.nationality" readonly="true" />
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 
						  
						  
						  	     	<div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.passport_issueddate" id="pass_issue" />

                            </div></div>
                          </div>
					
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_min" path="passport_info.passport_expirydate" id="pass_expiry" />

                            </div></div>
                          </div>
					
						  
						  
						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="visa-type" path="visainfo.visa_type">
							  
							   <c:if test="${!empty visatypes }">
				 
				                  <c:forEach items="${visatypes}" var="visatypes">	
				 	      
                                  <form:option value="${visatypes}">${visatypes}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 
							  
							  		  
							 </form:select></div>  
						  </div> 
				 <div id="classi_error" class="error_cus" style="color: red;" align="center">Select Classification</div>
						  
						  <c:if test="${empty applicantinfo.visainfo.classification }">

					   		<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                     </c:if>
                            
                    	<c:if test="${!empty applicantinfo.visainfo.classification }">   
                       <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
						   <form:option  hidden="hidden" value="${applicantinfo.visainfo.classification}"  selected="true" disabled="disabled" style="color:red;" >${applicantinfo.visainfo.classification}</form:option>                               
							   
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                       
                       </c:if>
                             
						  
									  <div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>
						  
						  
					  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  <%-- <c:out value="${applicantinfo.visainfo.category }"></c:out> --%>
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category" value="">
							   
							   
					   <form:option  hidden="hidden" value="${applicantinfo.visainfo.category }"  selected="true" disabled="disabled"  style="color:red;" >${category}</form:option>                               
							   
							   
							  
							 </form:select> </div> 
						  </div> 
						  
					
						   

 
						  
						  

                            
                          <%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control " path="arrival_date" id="dir_issue" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
                            
                            
						  <c:set value="${applicantinfo.visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur == 1}">
							
							
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 </div>
						 </div> 
							
						</c:when>
							
						<c:when test="${dur>12 && type == 0 }">
						<c:set value="${dur/12 }" var="year"></c:set>
							
						<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<c:out value="${final1 }"></c:out>
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="duratn_one" path="" value="${final1} Years" readonly="true" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:when test="${dur>12 && type == 1 }">
						
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="duratn_one" path="" value="${dur} Months" readonly="true" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:otherwise>
					    <div class="form-group">  
					    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
					    <div class="col-sm-5 col-xs-10">
						<form:input type="text" class="form-control " id="duratn1" path="" value="${dur} Months"  readonly="true"/>  
						  
						</div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						</div> 
						</c:otherwise>
						</c:choose>
						
						
				
						  
						 <form:hidden path="visainfo.duration"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
						 
						
							
                           


						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control " path="departure_date" id="can_date" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> 
						  </div>  --%>
						  
						  
			<!-- Expiry date manual entry  -->
			
			  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="arrival_date" id="quantity2"/>
			                </div></div>
						    </div> 
						 <c:set value="${applicantinfo.visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur==1 }">
						 <c:set value="${dur} Month" var="final2"></c:set>
						 </c:when>
						 </c:choose>
						 
						<%--  <c:if test="${dur ==1 }">
						<c:set value="${dur } Month" var=final2></c:set>
						</c:if>	 --%>
						 <c:if test="${dur > 12 && type == 0}">
						 <c:set value="${dur/12 }" var="year"></c:set>
						 <c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
						 <c:set value="${final1} Years" var="final2"></c:set>
						
						 </c:if>
						 
						 
					 
						<c:if test="${dur <= 12 }"> 
						<c:set value="${dur} Months" var="final2"></c:set>
						</c:if>
						
												
					<!-- duration edit -->	 
					 
					 
					 	 <c:if test="${dur > 12 && type == 1 }">
							
							<%--  <c:out value="hello${final2}"></c:out> --%>
							 <c:set value="${dur} Months" var="final2"></c:set>
							
							</c:if>
		        <div id="duration_error" class="error_cus" style="color: red;" align="center">Select Duration</div>
					
					 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration"   >
				 				
				 				<form:option  hidden="hidden" value="${dur}"  selected="true" disabled="disabled" style="color:red;" >${final2}</form:option>
				 				<form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>
							    <form:option value="0">Others</form:option>	
							 </form:select> </div>
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control" style="display:none" id="duratn2"/></div>
						  </div> 
						  
						   <div style="" class="form-group" id="dur">  	
						  
						  <div class="yearmontherror">
									  <label class="col-sm-4 col-xs-12"></label>
									  <div id="month_error" class="error_cus col-sm-2 col-xs-10" style="color: red; display: block;" align="center">Enter Value</div>
									  <div id="year_error" class="error_cus col-sm-6 col-xs-10" style="color: red; display: block;" align="center">Select Year/Month</div>
							</div>
						  
						  
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:input class="form-control "  id="mon" type="text" path="visainfo.months" maxlength="2" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:select class="form-control"  path="visainfo.duration_type" id="dur_type">
						     <form:option value="9">select</form:option>
						     <form:option value="0">Years</form:option>	
							 <form:option value="1">Months</form:option>						    					  				    					  
							</form:select>
						  </div>
						   </div>
						 
				

							
						  <form:hidden path="visainfo.duration"/> 
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>

						 <div id="arri_error" class="error_cus" style="color: red;" align="center">Enter Expiry date.</div>
						

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min depdate" path="departure_date" id="quantity3"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> </div>
							
					<%-- 	<c:out value="${applicantinfo.departure_date}"></c:out> --%>
						
						<fmt:formatDate value="${applicantinfo.departure_date}" var="newdate" 
                                type="date" pattern="dd-MMM-yyyy" />
									  
						  <form:hidden path="" value="${newdate}" id="depdate"/>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control " path="visainfo.request_date" id="quantity11" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
                          

						  
					
						   
						    <div class="sponsrerror" style="height:20px;">
									  <label class="col-sm-4 col-xs-12"></label>
									  <div class="col-sm-5 col-xs-12">
									  <div id="" class="col-sm-6 col-xs-10" style="color: red;" align="center"></div>
									 <div id="sothr_error" class="error_cus col-sm-6 col-xs-10" style="color: red;" align="center">Enter sponsor name</div>
									</div>
							</div>
						   
						   
						   
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   <c:if test="${! empty applicantinfo.sponsor_name}">
				       		 <option value="${applicantinfo.sponsor_name}">${applicantinfo.sponsor_name}</option>
						   </c:if>
						   
						   <c:if test="${empty applicantinfo.sponsor_name}">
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
						  
						   
						  
						 <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
 				    	
                                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   
						   <c:if test="${! empty applicantinfo.sponsor_name}">
				        <option value="${applicantinfo.sponsor_name}">${applicantinfo.sponsor_name}</option>
						   
						   
						   </c:if>
						   
						   <c:if test="${empty applicantinfo.sponsor_name}">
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
						  
						  
						  
		                	<c:if test="${!empty username }">
				 
		                    <c:forEach items="${username}" var="username" varStatus="loop">	
						  
                          <%--   <c:out value="${username1}"></c:out> --%>
                             </c:forEach>
                             </c:if>

<%--                             <form:input type="text" class="form-control" id="officer-name" path="officer_name" readonly="true"/>  
 --%><%-- <c:out value="${rolename}"></c:out> --%>
<%--  <c:out value="${applicantinfo.officer_name }"></c:out>
 --%>                
                        <c:if test="${rolename=='director'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="officer_name"  class="form-control">
						   
						  
						   
						      <form:option style="color:red"  value="${applicantinfo.officer_name}" /> 
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>
						  
						  </c:if>
						  
						  <c:if test="${rolename!='director'}">
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>  <%--  ${username1} --%>
						  
						  
						  </c:if>
						  
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Visa Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="eligible-waiver" path="visainfo.visa_waiver">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select> </div>  
						  </div> 
						  
						 --%>
						   <c:set var="sum"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount}" /></c:set>
					 <c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.processing_fee}" /></c:set>
					<c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.special_fee}" /></c:set>  
						 

                            <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Visa Fee</label>
						    <div class="col-sm-5 col-xs-10">
<!-- 						    <div data-tip="Changing visatype/category after editing will affect the visa fee">
 -->						    <form:input type="text" class="form-control" id="visa_fee" value="${sum}" path="paymentinfo.total_amount" readonly="true"/>  
<!-- 						      </div>
 -->						  </div></div> 
						  
						   <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Processing Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control" id="processing_fee" value="${processfee}" path="paymentinfo.processing_fee" readonly="true" /> 
						  </div></div> 
						  
						<%--   <c:out value="${applicantinfo.paymentinfo.is_special_fee }"></c:out> --%>
						 <%--  <c:if test="${is_special_fee == 1 }">
						  	<c:out value="${applicantinfo.paymentinfo.is_special_fee }"></c:out>
						  </c:if> --%>
						  	<div id="special_fee_error" class="error_cus" style="color: red;" align="center">Enter Valid Fee</div>
						  
						   <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="special_fee">Special Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control" id="special_fee" value="${specialfee}"  path="paymentinfo.special_fee" /> 
						  </div>
						  <div class="col-sm-2 col-xs-2">
						  	
					       <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
					       </div>
						  
						  </div>

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fee-waiver">Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control fee_waiver_change" id="fee-waiver1" path="visainfo.fee_waiver">
							    <form:option value="0">No</form:option>
							    <form:option value="1">Yes</form:option>							  
							 </form:select> </div>  
						  </div> 

						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="eligible-visa">Eligible For Visa</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="eligible-visa" path="is_eligible">
							    <form:option value="0">Yes</form:option>
							    <form:option value="1">No</form:option>							  
							 </form:select> </div>
						  </div> 
						  
			<c:if test="${!empty applicantinfo.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${applicantinfo.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						 <%--  <form:hidden path="visainfo.reason" value="${applicantinfo.visainfo.reason}"/> --%>
				</c:if>	
						  
						  
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
                          <div id="doc_append" >
				 	    <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }" class="pop_class"> 
					               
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
						          <div class="modal-dialog" style="width:75%;height:90%;">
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
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  </div>
						  
						  
						 <!--  UPLOAD POP UP ENDS -->

						  
						  	  <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="pop" data-toggle="collapse" > Add More </button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse" id="doc_refresh" data-id="${id}"> Refresh </button>   
						    </div>
					
					      <!-- ADD-MORE POP-UP LINK ENDS -->
						
						  
						    <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="director_approval" path="visainfo.director_approval" >
							
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>
							    <form:option value="2">Need Further Details</form:option>							  
							 </form:select> </div>
						  </div>  
						  
						  <br>
						  
						  
						  
						  <div id="err" style="color: red;" align="center"></div>
						   <div class="form-group lg-inp" id="reason"  style="color: red;" >  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>  
						  </div></div> 
						  <br>
						  
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  
						  </div></div> 
						
						
							  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
<%-- 						<form:hidden path="remark_details" value="Officer:${username1} Date:${date}"/>
 --%>						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_checks4"  >Preview</button>							
							  <button id="cancel" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div>	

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

                            <form:form action="${pageContext.request.contextPath}/visa/addmore/${id}"    method="post"  enctype="multipart/form-data"  id="form" >
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>						  
							 </select></div> 
						   </div>
						  
						   <input type="hidden" value="/visa/checkavailability/directorapproval/${id}/${status}" name="page_path">
 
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
				
				          <%--    <c:out value="${id}"></c:out>
 --%>				
				             <input type="hidden"  value="${id}" id="idd"/>
				 
				             <div class="form-group text-center">
				                 
				              <button type="button" id="btnSubmit" class="btn btn-primary rectborder">Submit</button>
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
