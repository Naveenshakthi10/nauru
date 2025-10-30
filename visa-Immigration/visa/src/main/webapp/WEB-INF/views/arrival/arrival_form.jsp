<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    <!--main body part starts-->
    <div class="container">  	 
        <div class="maindiv">  
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body" >  
		 <!--    style="margin: 0px;margin-left: 12px;" -->
		  <%-- <a href="${pageContext.request.contextPath}/arrival/arrivalform" class="btn btn-primary" role="button">Load Data</a> --%>
			    <div class="tbll">
					<h1>IMMIGRATION - ON ARRIVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/arrivalform" commandName="passportinfo" method="post">  
					    <div class="form-class-nw" >
						
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						
                            <div class="row">  

                                <div class="col-xs-12 col-sm-5"> 
	                                <div class = "row">
	                                   <div class = "col-sm-12 col-xs-12 scan-img-lg" id="carousel-bounding-box">
	                                   <div class="carousel slide" id="myCarousel">
						                                <!-- Carousel items -->
						                            <div class="carousel-inner">
						                            <c:if test="${ not empty passportinfo.visible_image  }">
						                                <div class="active item" data-slide-number="0">
						                                    <img src='<c:url value="http://localhost:8080/visa/${passportinfo.visible_image }"></c:url>' class="img-fluid" alt="Responsive image">
						                                </div>
						                               </c:if>
						                               
						                                 <c:if test="${ not empty passportinfo.uv_image  }">

						                                <div class="item" data-slide-number="1">
						                                    <img src="<c:url value="http://localhost:8080/visa/${passportinfo.uv_image }"></c:url>" class="img-fluid" alt="Responsive image">
						                                </div>
						                                </c:if>
														 <c:if test="${ not empty passportinfo.ir_image  }">
						                                <div class="item" data-slide-number="2">
						                                    <img src="<c:url value="http://localhost:8080/visa/${passportinfo.ir_image }"></c:url>" class="img-fluid" alt="Responsive image">
						                                </div>
						                                </c:if>
						                            </div>                           
						                    </div>
	                                   </div>
	                                </div>
	                             
                                	<div class = "row img-row-tumbnal" id="slider-thumbs">
                                	<c:if test="${ not empty passportinfo.visible_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-0">
									         <img src = "<c:url value="http://localhost:8080/visa/${passportinfo.visible_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									   
									   <c:if test="${ not empty passportinfo.uv_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-1">
									         <img src = "<c:url value="http://localhost:8080/visa/${passportinfo.uv_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   
									   </c:if>
									    <c:if test="${ not empty passportinfo.ir_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-2">
									         <img src = "<c:url value="http://localhost:8080/visa/${passportinfo.ir_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									 								   
									</div>
							    </div>
				                <div class="col-xs-12 col-sm-7">

				                   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date</label>  
								    <div class="col-sm-7 col-xs-10"><div class="date" id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" id="current_datepicker"/>
					         
				                    </div></div>
								  </div> 
								  
								 <div id="flight_select_error" class="error_cus error-arrival" style="color: red;" align="right">Invalid Flight Number</div> 
								  
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for=""> Select Flight<span class="required"> *</span> </label>  
								    <div class="col-sm-7 col-xs-10"><form:select class="form-control" id="flight_no" name="flight_no" path="">
								    <form:option value="no" >select</form:option>
								    <c:if test="${!empty flights }">
				 
				                  <c:forEach items="${flights}" var="flight">	
				 	      
                                  <form:option value="${flight.flight_no}">${flight.flight_no}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 				  
									 </form:select></div>  
								  </div> 
								  

									<div id="passport_num_error" class="error_cus error-arrival" style="color: red;" align="right">Invalid Passport Number</div> 
								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="passportno">Passport Number</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" path="passport_num" id="arrival_passportno"/></div>  
								  </div> 

								   <!-- <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Passport Type</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div> 
 -->
									<div id="surname_error" class="error_cus error-arrival" style="color: red;" align="right">Invalid SurName</div> 
		                           <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="sname">Surname</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="sur_name" class="form-control" id="sname"/></div>  
								   </div> 
								  

									<div id="fname_error" class="error_cus error-arrival" style="color: red;" align="right">Invalid SurName</div> 
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="fname">First Name</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="first_name" class="form-control" id="fname"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="mname">Middle Name</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="middle_name"  class="form-control" id="mname"/></div>  
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date of Birth</label>  
								    <div class="col-sm-7 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input type='text' class="form-control datepicker" path="dob" />
				                    </div></div>
								  </div> 

								 <div id="country_code_error" class="error_cus error-arrival" style="color: red;" align="right">Invalid Country Code</div> 
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Nationality</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" id="arrival_nationality" path="nationality"/></div>  
								  </div> 
								  
								  
													<c:if test="${passenger.type == 0 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="types">Travel type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="type" value="InComing" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
									  		<c:if test="${passenger.type == 1 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="types">Travel type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="type" value="OutGoing" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
								  
								  
							<!-- 	  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Place of Birth</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div>

								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Place of Issue</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div>

								 <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date of Issue</label>  
								    <div class="col-sm-7 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" />
					                   
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date of Expiry</label>  
								    <div class="col-sm-7 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" />
					                  
				                    </div></div>
								  </div>  -->
								  <div class="append_visa_id"></div>
								 
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Visa Required</label>  
								    <div class="col-sm-7 col-xs-10">
								    
								    <input type="text" class="form-control" id="visa_required_arrival"  />
								    <!-- <select class="form-control" id="">
									    <option value="1">Yes</option>
									    <option value="0">No</option>							  
									 </select> -->
									 </div>  
								  </div> 
								  
								</div>

							</div>	 

							
							<div class="row visa-detail-table">
								<div class="col-sm-5 col-xs-12"></div>
								<div class="col-sm-7 col-xs-12">
									<fieldset class="fieldsetstyle field-custom">
										<legend class="lagendstyle leg-custom">Visa Details</legend>
					                    
					                    <table id ="arrival_table" class="table table-bordered table-responsive table-condensed">
										  <thead>
										    <tr>      
										      <th class="c-black">Visa No.</th>
										      <th class="c-black">Visa Issue Date</th>
										      <th class="c-black">Visa Expiry Date</th>
										      <th class="c-black">Visa Type</th>
										    </tr>
										  </thead>
										  <tbody>
										    <!-- <tr>
										      <td>13281352</td>
										      <td>15-06-2014</td>
										      <td>12-08-2015</td>
										      <td>Issued</td>
										    </tr> -->
										  </tbody>
										</table>
	                                </fieldset>	
								</div>
							</div>

							
							     <div class="blacklisted-div">Blacklisted</div>
							

							<br/>


						    <div class="form-group text-center" id="button_actions">
						    	<button type="submit" name="checkout" value="checkout1" class="btn btn-primary rectborder grencolor checkout"> Immigration Cleared</button>
						    	<button type="submit" name="eligible" value="eligible1" class="btn btn-primary rectborder grencolor eligible">Eligible for On Arrival Visa</button>
						        <button type="submit" name="onhold" value="onhold1" class="btn btn-primary rectborder yellocolor onhold">On Hold</button>
							    <button type="submit" name="rejected" value="rejected1" class="btn btn-primary rectborder redcolor rejected">Rejected</button>
								<button type="submit" class="btn btn-primary rectborder cancel" id="live_cancel">Cancel</button>       			    
							</div>
						</div>
					</form:form>				
			    </div> 
			    </div>
            </div>
        </div>
       
    </div>  
    <!--main body part**ends-->
    
    </tiles:putAttribute>.
</tiles:insertDefinition>