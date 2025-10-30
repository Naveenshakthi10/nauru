<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container">  	
        <div class="maindiv">    
             <div class="panel panel-default " style="margin-top: 0px;">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
			    <div align="center">
					<h1> EXTEND VISA </h1>  </div>
					<br/><br/>
					<form:form action="${pageContext.request.contextPath}/arrival/onarrival/extend/${id }" method="post" commandName="visainfo" enctype="multipart/form-data" id="myForm">  
							<div class="form-class-nw" >
							
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passport_num"> Passport Number </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.passport_num }" path=""  class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="surname"> Sur Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.sur_name }" path=""   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="first_name"> First Name </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.first_name }" path=""   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="middle_name"> Middle Name </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.middle_name }" path=""   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div>
						  
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa_number">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="visa_number"   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Date</label>  
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="issued_date" value="" class="form-control  preview-style" id="pop_issued-officer" /></div>
		                    </div>  
		                    </div>
		                    
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date"> Expiry Date</label>  
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="expiry_date" value="" class="form-control  preview-style" id="pop_issued-officer" /></div>
		                    </div>  
		                    </div>
		                    
		                    
		                     <div id="extend_error" class="error_cus" style="color: red;" align="center">Select Date</div>
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="extended_date">Extended Date</label>  
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="new_expiry_date"  class="form-control datepicker_all" id="extended_visa_date" /></div>
		                    </div>  
		                    </div>
		                    
		                    
		                    <div class="form-group text-center">
		                    	<button type="submit" class="btn btn-primary rectborder"> Submit </button>
								
								<a href="/visa/visa/listapplications">
								<button type="button" class="btn btn-primary rectborder" id=""> Cancel </button> </a>
							</div>  								 							
						    </div>
						    </div>
				</form:form>
					
					
		<%-- 			    <form:form  commandName="applicantinfo">  
					    <div class="form-class-nw" >
					    
					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_number"   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div> 

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> </span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email"  path="email" class="form-control preview-style" id="pop_email_id" disabled="disabled" style="width:280px"/> </div> 
						  </div> 
						  
						  
						  
						  <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						  
						
						 
						  <div class="form-group">  
						 
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Date</label>  
						   
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.issued_date" value="" class="form-control  preview-style" id="pop_issued-officer" /></div>
			                   
		                    </div>  
		                    </div>
		                    
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Officer</label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text'  path="visainfo.issued_officer" value="${username}" class="form-control  preview-style"  readonly="true" style="width:280px"/></div>
			                 <!--   id="issued_officer_p" -->
		                    </div> 
						  </div> 
						  
						  
						 						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Expiry Date </label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.expiry_date" value="" class="form-control  preview-style" id="visa-exp-date_p" /></div>
			                   
		                    </div> 
						  </div> 
						 
						  
						  <!-- <div id="div1"></div> -->

					
						    <div class="form-group text-center">
						    	<a class="btn btn-primary rectborder" href="${pageContext.request.contextPath}/arrival/list">Issue</a>
								<button  class="btn btn-primary rectborder" id="cancel_arr"> Cancel </button> 
							</div>  								 							
						    </div>
						  
						</form:form> --%>
						</div>			
			    </div> 
            </div>
        </div>
    </div>  
    <!--main body part**ends-->
    </tiles:putAttribute>.
</tiles:insertDefinition>