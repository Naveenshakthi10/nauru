<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA APPLICATION - INVOICE22</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}/preview" method="post" commandName="applicantinfo" id="main">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						  
						  <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" id="passportno" class="form-control" readonly="true" />  
						  </div>
						 </div>
						 
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
				          <form:hidden path="passport_info.country_name"/>
				          <form:hidden path="passport_info.id"/>
						  <form:hidden path="visainfo.id"/>
						  <form:hidden path="paymentinfo.id"/>
					      <form:hidden path="paymentinfo.is_invoiced"/>
					       <form:hidden path="paymentinfo.invoice_no"/>
				          <form:hidden path="visainfo.director_id"/>
				          
				            <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-hist" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="pass-details" data-target="#demo2">Passport Details</button>   
						    </div>

                               

                            <%--   
 --%>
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
				          
				          

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control " readonly="true"  id="sname"/>  
						  </div></div> 
						  
                             <form:hidden path="create_date"/>
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control " readonly="true"  id="fname"/>
						    </div></div>

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control " readonly="true"  id="mname"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><form:textarea  class="form-control lg-inp "   id="addr" path="passport_info.address" readonly="true"></form:textarea>  
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control " readonly="true"  id="phno"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="email" class="form-control " readonly="true"  id="emailid"/>  
						  </div></div> 
						  
						  
						    
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="passport_info.gender" readonly="true"/>  
						  </div></div> 
						  
						  
						  <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control " path="passport_info.dob" id="" readonly="true" />

                            </div></div>
                          </div>
						  
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="passport_info.gender" class="form-control "  id="gendr">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>								  
							 </form:select>
						  </div> </div>
						   --%>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control " readonly="true"  id="nationality"/>    
						  </div> </div>
						  
						  
						
						  
						  
						  <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_issueddate" id="pass_issue" readonly="true"/>

                            </div></div>
                          </div>
                          
                          <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true"/>

                            </div></div>
                          </div>
					
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control " path="visainfo.visa_type" disabled="disabled" id="visa-type">
							    <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>									  
							 </form:select></div>  
						  </div>  --%>
						  <%-- 
						      <c:set value="${applicantinfo.visainfo.visa_type }" var="type"></c:set>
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
							</c:if> --%>
							
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_type"  value="" class="form-control " id="visa-type" readonly="true" /></div>  
						  </div> 
						  
					
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category}" class="form-control" id="categry" readonly="true"/></div>  
						  </div>
						  
						  <form:hidden path="visainfo.category"/>
					  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' path="arrival_date" class="form-control " readonly="true"  />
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
							
						<c:when test="${dur>12 && type == 0  }">
						<c:set value="${dur/12 }" var="year"></c:set>
							
						<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:when test="${dur>12 && type == 1}">
					
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="" path="" value="${dur} Months" readonly="true" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						
						<c:otherwise>
					    <div class="form-group">  
					    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
					    <div class="col-sm-5 col-xs-10">
						<form:input type="text" class="form-control " id="duratn1" path="" value="${dur} Months" readonly="true"/>  
						  
						</div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						</div> 
						</c:otherwise>
						</c:choose>
						
						
				
						  
						 <form:hidden path="visainfo.duration"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
						  <form:hidden path="passport_info.previous_passid"/>
						   
						   
						


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                     <form:input type='text' path="departure_date" class="form-control " readonly="true"  />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                        <form:input type='text' path="visainfo.request_date" class="form-control " readonly="true"  />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="sponsor_name" path="sponsor_name" readonly="true" />
                                  <!-- </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
						  
						  
						  
						 <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="sponsor_name" path="sponsor_name" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div>
						  
						   --%>
						  
						  

<%-- <c:out value="${rolename}"></c:out>
<c:out value="name${username1}"></c:out> --%>

                       <%--  <c:if test="${rolename=='director'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="officer_name"  class="form-control">
						   
						      <form:option style="color:red"  value="${applicantinfo.officer_name}" /> 
						    <c:if test="${!empty username}">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select> <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />  
						  </div> </div>
						  
						  </c:if> --%>
						  
						 <%--  <c:if test="${rolename!='director'}"> --%>
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div><%-- ${username1} --%>
						  
						  
						 <%--  </c:if> --%>
						  
					  
					<c:if test="${!empty applicantinfo.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn"  readonly="true">${applicantinfo.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						  
					</c:if>	
						  
						  

						   
						   
						      
						    <c:set value="${applicantinfo.visainfo.fee_waiver}" var="fee"></c:set>
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>

							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="fee_waiver1"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.fee_waiver"/>

							  <c:set value="${applicantinfo.is_eligible}" var="eligible"></c:set>
						  <c:if test="${eligible == false}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						   <c:if test="${eligible == true}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>

                              

							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Eligible For Visa</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="eligible-visa"/>  
						  </div> </div>
						
						
						 <form:hidden path="is_eligible"/>
<%-- 						<c:out value="${applicantinfo.paymentinfo.total_amount}"></c:out>
 --%>						 <c:set var="sum"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount}" /></c:set>
					 <%-- <c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.processing_fee}" /></c:set> --%>
				     <c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.special_fee}" /></c:set>
						   
						   
						  <%--  <c:out value="${applicantinfo.visainfo.category }"></c:out> --%>
						   
						   
						    <c:if test="${applicantinfo.visainfo.director_approval== 0}" >
							<c:set value="Approve" var="approve"></c:set>
						  </c:if>
						     <c:if test="${applicantinfo.visainfo.director_approval== 1}" >
							<c:set value="Reject" var="approve"></c:set>
						  </c:if>
							
							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${approve}" class="form-control" id="director_approval" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.director_approval"/>
						  <form:hidden path="paymentinfo.is_special_fee" id="is_special_fee_invoice"/>
						  <form:hidden path="paymentinfo.special_fee"/>
						  
						<c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.processing_fee}" /></c:set>
						  
						  
						  <%-- <c:if test="${applicantinfo.paymentinfo.is_special_fee }"></c:if> --%>
						  
<%-- 						  <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
 --%>					
						 <c:if test="${applicantinfo.visainfo.fee_waiver==0}">
						 
<%-- 						 		<c:out value="${applicantinfo.paymentinfo.is_special_fee }"></c:out>
 --%>						 		<c:choose>
						 			<c:when test="${applicantinfo.paymentinfo.is_special_fee  == true}">
						 				<div id="err" style="color: red;" align="center"></div>
							 			<div class="form-group bg-backgrnd" id="inv" >  
						   				<label class="col-sm-4 col-xs-12" for="invoice">Special Fee</label><%--  value="${visa_fee}" --%> 
						   				 <div class="col-sm-5 col-xs-10">
						   				 <form:input path="paymentinfo.special_fee"  type="text" value="${specialfee}" class="form-control" id="quantity" readonly="true"/>   
						  				</div> </div>
						 			<form:hidden path="paymentinfo.total_amount"/>
						 			</c:when>
						 			<c:otherwise>
						 				<div id="err" style="color: red;" align="center"></div>
							 			<div class="form-group bg-backgrnd" id="inv" >  
						   				<label class="col-sm-4 col-xs-12" for="invoice">Visa Fee</label><%--  value="${visa_fee}" --%> 
						    			<div class="col-sm-5 col-xs-10">
						    			<form:input path="paymentinfo.total_amount"  type="text" class="form-control" value="${sum}"  id="quantity" readonly="true"/>   
						  				</div> </div>
						  				
						  				
						  				
						 
						  <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Processing Fee</label>  <%-- value="${process_fee}" --%>
						    <div class="col-sm-5 col-xs-10">
						    <form:input value="${processfee}" path="paymentinfo.processing_fee"  type="text" class="form-control" id="quantity" readonly="true"/>   
						  </div> </div>
						  				
						 			</c:otherwise>
						 		</c:choose>
							
							
						  
						 <%--  <form:hidden path="paymentinfo.total_amount"/> --%>
						  
						  
						  
							</c:if>
					       
							
							<form:hidden path="paymentinfo.processing_fee"/>
							
							  <form:hidden path="Id"/>
						  
						      <!-- UPLOAD POP UP STARTS-->
                          <div id="doc_append">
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
						  
						  
						  
						<!--   UPLOAD POP UP ENDS -->
 							<div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="pop" data-toggle="collapse" > Add More </button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse" id="doc_refresh" data-id="${id}"> Refresh </button>   
						    </div>
					    <!--   ADD-MORE POP-UP LINK ENDS-->
						
							
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp " id="remarks"></form:textarea>  
						  </div></div> 
					
					
						  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
<%-- 					    <form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
						
 --%>						
					
						  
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
	     <form:form commandName="applicantinfo">  
	     
	     
	   <!--   APPENDING -->
	     	<div class="invoice_template_append"></div>
	     
	     
         <%--    <div class="row">
           
      
          <c:out value=""></c:out>
		            <div class="col-md-6">
		                <div class="pull-left">
			                <div class="row">
				                 <div class="col-md-12">
				       	              <img src="/visa/resources/images/preview_logo.png" class="img-thumbnail" alt="abc" width="800" height="500" style="width: 200px;
    border: none;">
				                  </div>
		                    </div>
		                    <div class="row">
				                 <div class="col-md-12">
				       	             <strong>Republic of Nauru</strong>
				       	             <div>Immigration Division</div>
									 <div>Department of Justice & Border Control</div>
				                  </div>
		                    </div>
		                </div>
		            </div>        
	            		       	             		            
		            <div class="col-md-6">
		                <div class="pull-right">
		       	         <h2>INVOICE</h2>
		       	         <p>INVOICE No: <span class="invno">VOPC842-16 </span></p>
		       	        </div>
		            </div>
	        </div> 
	        <div class="row" style="margin-top: 50px;">
		       <div class="col-md-8">
		       	   <div class="bordercl">
		       	        <div class="row">
			       	   	    <div class="col-md-4">
			       	   	    	<div>To:</div>
			       	   	    </div>
			       	   	    <div class="col-md-8">
			       	   	        <div><strong>Employer/Sponsor name : ${ applicantinfo.sponsor_name }</strong></div>				
	                            <div><strong>Name of applicant : ${ applicantinfo.passport_info.sur_name } ${ applicantinfo.passport_info.first_name } ${ applicantinfo.passport_info.middle_name } </strong></div>		
	                        </div>
                        </div>
		       	   </div>
		       </div>
		       <div class="col-md-4">
		    
		    
    
		       	     <div class="bordercl" >
		       	   	 
		       	   	
		       	   	
		       	   	 <!--   <div id="div1"></div> -->
		       	    <div><p  id="div1">Date: </p></div> 
    	
                        <div>Contact:visa@naurugov.nr</div>			
		       	   </div>
		       </div>		       
	        </div>
		
            <div class="row" style="margin-top: 50px;">
            	<table class="table table-striped">
				    <thead>
				      <tr>
				        <th class="col-md-1">ITEM</th>
				        <th class="col-md-5">DESCRIPTION</th>
				        <th class="col-md-2">UNIT PRICE</th>
				       
				        <th class="col-md-2">LINE TOTAL</th>
				      </tr>
				    </thead>
				    <tbody>
				      <tr>
				        <td>1</td>
				        
				    
				        
				        <td><c:out value="${applicantinfo.visainfo.visa_type}"></c:out>  (${category})</td>     
				        
				        <td id="amt"><span>AUD ${ visa_fee} </span></td>
				        
				        <td id="amt1"><span>AUD ${ visa_fee } </span></td>
				      </tr>
				      <tr>
				        <td>2</td>
				        <td>Processing Fee</td>
				         <td id="amtp1"><span>AUD ${ process_fee}</span></td>
				         <td id="amtp2"><span>AUD ${ process_fee}</span></td>
				      </tr>
				      <tr>
				        <td>  </td>
				        <td>  </td>
				        <td>  </td>
				        <td>  </td>
				      </tr>
				      
	      	  <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${visa_fee + process_fee}" /></c:set>
				      
				      
	          
				   <form:hidden path="paymentinfo.processing_fee" value="${process_fee }"/>
				   
				    <form:hidden path="paymentinfo.total_amount" value="${visa_fee}"/>  
				   
				      
				      
				      <tr style="border: none; background:none;">
				      	
				      <td style="border: none; background:none;text-align: right;" colspan="3">Sub Total </td>
				      	<td colspan="1" id="amt3"><span>AUD ${billableTime}</span> </td> <c:out value="${total_amount }"></c:out>
				      </tr>
				      <tr style="border: none;">
				      	
				      	
				      	
				      <td style="border: none; background:none;text-align: right;" colspan="3">Total </td>
				      	<td colspan="1" ><span id="amt4">AUD ${billableTime}</span></td><!-- <c:out value="${total_amount }"></c:out> -->
				      </tr>

                      

				       </tbody>
				  </table>
				 
            </div>
	        <div class="row" style="margin-top: 50px;">
		       <div class="col-md-10"  style="margin:0 auto;float:none;">
		       	   <div class="bordercl" style="font-size: 12px;">
                           <div>Make all cash payments to Nauru Revenue Office, Cvic Centre, Aiwo District Or by TT to the following bank account:</div>
                           <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Account Name:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>Nauru Receipting Account</div>
			       	   	       </div> 
			       	   	    </div>   
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>BSB Number:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div> 633-000</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Account Number:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>1549-08735</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>BankName:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>Bendigo & Adelaide Bank Limited</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Bank Address:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>The Bendigo Centre, Bendigo Victoria 3559 Australia</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Swift Code:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>BENDAU3BXXX</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Currency:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>AUD </div>
			       	   	       </div> 
			       	   	    </div> 
		       	   </div>
		       	</div>   
		    </div> 
		     --%>
		     
		             <div class="form-group text-center">
						        <button type="button" class="btn btn-primary rectborder inv_print_pop" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder inv_email" id="inv_email" data-id="new1_${id }" > Send Email</button><!-- new1_${id } -->
								<button type="submit" id="submit_invoice_pop" data-id="${id}" class="btn btn-primary rectborder">Submit</button>
								<button  class="btn btn-primary rectborder" id="cancelp"> Close </button> 
								<!-- <button type="button" class="btn btn-primary rectborder" >Cancel</button> -->
							</div>
		     
						   <%--  <div class="form-group text-center">
						        <button type="button" class="btn btn-primary rectborder" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder inv_email" id="new1_${id }" > Send Email</button>
								<button type="submit" class="btn btn-primary rectborder">Submit</button>
							</div>   --%>		
		    </form:form>  	
	     </div>      
            </div>
        </div>
        </div>
        </div>
        <!-- <div class="modal-footer">
          <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
        </div> -->
      </div>
      
                            
                               
						
						    <%--  <form:hidden path="paymentinfo.processing_fee"/> --%>
						
						    <div class="form-group text-center">
							  <!-- <button type="submit" class="btn btn-primary rectborder">Preview</button> -->
<!-- 							  <button type="submit" class="btn btn-primary rectborder show_invoice_template" id="showmodal">Generate Invoice</button> 
 -->
  <button type="submit" class="btn btn-primary rectborder show_invoice_template" id="new1_${id }" data-toggle="modal" data-target="#myModal123"> Generate Invoice</button> 
							 												 							 
							  <button class="btn btn-primary rectborder" id="cancel">Cancel</button>       			    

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
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/visa/addmore/${id}" method="post"  enctype="multipart/form-data"  id="form"  >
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
				
<div id="editor"></div>		 
							 <input type="hidden"  value="${id}" id="idd"/>
				             <div class="form-group text-center">
				                 
				              <button type="button" id="btnSubmit" class="btn btn-primary rectborder"   >Submit</button>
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
