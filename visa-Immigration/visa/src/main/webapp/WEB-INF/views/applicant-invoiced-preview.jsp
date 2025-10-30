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
		    
			    <div class="tbll preview_disable">
					<h1>VISA APPLICATION - INVOICE</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}" method="post" commandName="applicantinfo">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  path="passport_info.passport_num" class="form-control preview-style" id="passportno" readonly="readonly"/></div> 
						  </div> 
						  
                                                   
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control preview-style" id="sname" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control preview-style" id="fname" readonly="readonly"/></div> </div> 
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control preview-style" id="mname" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="passport_info.address" class="form-control lg-inp preview-style" id="addr" readonly="readonly"></form:textarea> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control preview-style" id="phno" readonly="readonly"/></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="email" class="form-control preview-style" id="emailid" readonly="readonly"/></div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select path="passport_info.gender" class="form-control preview-style"  id="gendr" disabled="disabled">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>								  
							</form:select></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control preview-style" id="nationality" readonly="readonly"/>  
						  </div> </div>
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="visainfo.visa_type" class="form-control preview-style" id="visa-type" disabled="disabled">
							    <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>							  
							</form:select></div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="visainfo.category" class="form-control preview-style " id="categry" disabled="disabled">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    <%-- <form:option value="Others">Others</form:option>	 --%>						  
							</form:select></div> 
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="visainfo.duration" class="form-control preview-style" id="duratn1" disabled="disabled">
							     <form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>			  
							</form:select> </div>
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" disabled style="display:none" id="duratn2"/>
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="arrival_date" class="form-control preview-style" readonly="readonly"/>
			                    
		                    </div></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                      <form:input type='text' path="departure_date" class="form-control preview-style" readonly="readonly" />
			                   
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="visainfo.request_date" class="form-control preview-style" readonly="readonly" />
			                    
		                    </div></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="sponsor_name" class="form-control preview-style" id="client-dept-sponsr" readonly="readonly"/>
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" path="officer_name" class="form-control preview-style" readonly="readonly"  id="officer-name"/>  
						  </div> </div>
						  

						  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Visa Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="visainfo.visa_waiver" class="form-control preview-style" disabled="disabled"  id="eligible-waiver">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select> </div>   
						  </div> 
						  

						  <div class="form-group sel-icon-hide">  
						   <label class="col-sm-4 col-xs-12" for="eligible-visa">Eligible For Visa</label>  
						  <div class="col-sm-5 col-xs-10"><form:select path="is_eligible" class="form-control preview-style" disabled="disabled"  id="eligible-visa">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select>  </div>
						  </div> 
						  

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Invoice</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="paymentinfo.total_amount" class="form-control  preview-style" id="invoice-amt" readonly="readonly"/>  </div> 
						  </div> 
						  

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp preview-style" readonly="readonly" id="remarks"></form:textarea>  </div> 
						  </div> 
						  

						<div class="form-group text-center">						
							  <button type="submit" class="btn btn-primary rectborder">Send for Approval</button>
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>       			    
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
  
  <script type="text/javascript">
	 $(function () {
   var bindDatePicker = function() {
		$(".date").datetimepicker({
        format:'YYYY-MM-DD',
			icons: {
				time: "fa fa-clock-o",
				date: "fa fa-calendar",
				up: "fa fa-arrow-up",
				down: "fa fa-arrow-down"
			}
		}).find('input:first').on("blur",function () {
			// check if the date is correct. We can accept dd-mm-yyyy and yyyy-mm-dd.
			// update the format if it's yyyy-mm-dd
			var date = parseDate($(this).val());

			if (! isValidDate(date)) {
				//create date based on momentjs (we have that)
				date = moment().format('YYYY-MM-DD');
			}

			$(this).val(date);
		});
	}
   
   var isValidDate = function(value, format) {
		format = format || false;
		// lets parse the date to the best of our knowledge
		if (format) {
			value = parseDate(value);
		}

		var timestamp = Date.parse(value);

		return isNaN(timestamp) == false;
   }
   
   var parseDate = function(value) {
		var m = value.match(/^(\d{1,2})(\/|-)?(\d{1,2})(\/|-)?(\d{4})$/);
		if (m)
			value = m[5] + '-' + ("00" + m[3]).slice(-2) + '-' + ("00" + m[1]).slice(-2);

		return value;
   }
   
   bindDatePicker();
 });
</script>
    