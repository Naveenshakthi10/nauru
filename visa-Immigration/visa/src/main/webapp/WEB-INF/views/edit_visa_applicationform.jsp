<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
 
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body"></div>  
		    
			    <div class="tbll">
					<h1>VISA APPLICATION</h1>  
					<br/>
					<br/>
					    <form:form action="${pageContext.request.contextPath}/visa/edit/${id}" method="post" commandName="applicantbean">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" type="text" class="form-control" id="passportno" name="passport_num"/></div>  
						  </div> 
						  <br/><br/><br>
                          

                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sname" path="passport_info.sur_name" /></div>  
						  </div> 
						  <br/><br/>


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" path="passport_info.first_name"/></div> 
						    </div> 
						    <br/><br/>

						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<form:input type="text" class="form-control" id="mname" path="passport_info.middle_name"/></div>  
						  </div> 
						  <br/><br/> 

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="addr" path="passport_info.address"/></div>  
						  </div> 
						  <br/><br/><br/><br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="number" class="form-control" id="phno" path="phone"/></div>  
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control " id="emailid" path="email"/></div>  
						  </div> 
						  <form:errors path="email" cssClass="error"/>
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="passport_info.gender">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>							  
							 </form:select></div>
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" path="passport_info.nationality"/></div>  
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="visa-type" path="visainfo.visa_type">
							    <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>							  
							 </form:select></div>  
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    						  
							 </form:select></div>  
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
							   <form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>								    					  
							</form:select></div> 
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control " style="display:none" id="duratn2"/></div>
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control " id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control" path="arrival_date" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div>
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <!-- <input type="text" class="form-control " id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control" path="departure_date"/>
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div> 
		                    <form:errors path="visainfo.request_date" cssClass="formError"/>
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control " id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control" path="visainfo.request_date" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div>
						  </div> 
						  <br/><br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr" path="sponsor_name"/></div>  
						  </div> 
						  <br/><br/>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="remarks" path="remarks"/>  
						  </div></div> 
						  <br/><br/><br/><br/><br/><br/>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder">Preview</button>
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div>
						    </div>
						</form:form>				
			    </div> 
            </div>
    
       
    </div>  
    <!--main body part**ends-->

   

</body>
</tiles:putAttribute>.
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
	 /**select editable**/
$(document).ready(function(){
    $("#duratn1").dblclick(function(){
      
        $("#duratn2").css({display:"block"});
        $("#duratn1").css({display:"none"});
        $("#duratn2").focus();
    });
     $("#duratn2").dblclick(function(){
      
        $("#duratn1").css({display:"block"});
         $("#duratn2").css({display:"none"});
    });
});
/**select editable--ends**/
</script>