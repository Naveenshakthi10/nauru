<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 <!--main body part starts-->
    <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body panel-border-black">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL INVOICE</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/preview" method="post" commandName="renewal">  
					    <div class="form-class-nw">

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control preview-style" value="${applicant.visainfo.visa_number }" path="" id="visa-no" readonly="readonly"/>  
						  </div> </div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control preview-style" value="${applicant.passport_info.passport_num}" path="" id="passportno" readonly="readonly"/> </div> 
						  </div> 
						  
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.sur_name}" path="" class="form-control preview-style" id="sname" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.first_name}" path="" class="form-control preview-style"   id="fname" readonly="readonly"/></div> </div> 
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.middle_name}" path="" class="form-control preview-style" id="mname" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp preview-style" id="addr" readonly="readonly">${applicant.passport_info.address} </textarea></div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.phone}" path="" class="form-control preview-style" id="phno" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>
						    <div class="col-sm-5 col-xs-10"><form:input type="email" value="${applicant.email}" path="" class="form-control preview-style" id="emailid" readonly="readonly"/> </div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" value="${applicant.passport_info.gender}" path="" id="gendr" disabled="disabled">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>	
							     <form:option value="Others">Others</form:option>						  
							 </form:select></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  value="${applicant.passport_info.nationality}" path="" class="form-control preview-style" id="nationality" readonly="readonly"/>  
						  </div> </div>
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" value="" path="visainfo.visa_type" id="visa-type" disabled="disabled">
							     <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>	
							  
							 </form:select> </div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" path="visainfo.category"  id="categry" disabled="disabled">
							    <form:option value="Single">Single</form:option>
							    <%-- <form:option value="Others">Others</form:option>	 --%>
							    <form:option value="Multiple">Multiple</form:option>							  
							 </form:select> </div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style"  path="visainfo.duration" id="duratn1" disabled="disabled">
							    <form:option value="1">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12">12 Months</form:option>		
							 </form:select> </div>
							 <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" disabled="disabled" style="display:none" id="duratn2"/>
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${applicant.arrival_date}" path=""  class="form-control preview-style" readonly="readonly"/>
			                    
		                    </div></div>
						  </div> 
						  
						  <form:input type="hidden"  path="applicant_id" class="form-control" id="applicant_id"/> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${applicant.departure_date}" path="" class="form-control preview-style" readonly="readonly"/>
			                   
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="renewal_requestdate" class="form-control preview-style" readonly="readonly"/>
			                    
		                    </div></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.sponsor_name}" path="" class="form-control preview-style" id="client-dept-sponsr" readonly="readonly"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control preview-style" id="officer-name" readonly="readonly"/>  
						  </div> </div>
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" path="visainfo.fee_waiver" id="eligible-waiver" disabled="disabled">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select></div>   
						  </div> 
						  

						<%--   
						 <div class="form-group sel-icon-hide">  
						   <label class="col-sm-4 col-xs-12" for="">Eligible For Visa Extension</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" path="visainfo.renewal" id="" disabled="disabled">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select> </div>
						  </div> 
 --%>

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Invoice</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${paymentinfo.total_amount}" path="paymentinfo.total_amount" id="invoice" readonly="readonly"/> </div> 
						  </div> 
						  

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" value="" path="remarks" id="remarks" readonly="readonly"/></div> 
						  </div> 
						  
                        <%--  <form:hidden path="passport_id"/>  --%>
                        
						<div class="form-group text-center">						
							  <button type="submit" class="btn btn-primary rectborder">Submit</button><!-- Send for Approval -->
							  <button type="submit" class="btn btn-primary rectborder" id="edit_preview">Edit</button>       			    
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
    <!--main body part**ends-->