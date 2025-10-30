<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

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
					<h1>PASSENGER RECORD</h1>  
					<br/><br/>
					
					    <form:form action="" commandName="passportinfo" method="post">  
					    <div class="form-class-nw" >
						
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						
                            <div class="row" id="content_passanger">  

                                <div class="col-xs-12 col-sm-5"> 
	                                <div class = "row">
	                                   <div class = "col-sm-12 col-xs-12 scan-img-lg" id="carousel-bounding-box">
	                                   <div class="carousel slide" id="myCarousel">
						                                <!-- Carousel items -->
						                            <div class="carousel-inner">
						                            <c:if test="${ not empty passenger.visible_image  }"><!--ftp://192.168.2.14/visa/ ftp ${passenger.visible_image }   ftp://166.62.28.128/visa/-->
						                                <div class="active item" data-slide-number="0">
						                                    <img src='<c:url value="/resources/visaImages/${passenger.visible_image }"></c:url>' class="img-fluid" alt="Responsive image">
						                                </div>
						                               </c:if>
						                               
						                                  <c:if test="${ not empty passenger.uv_image  }"> 

						                                <div class="item" data-slide-number="1"><!--http://sociusigb.com/shared/visa/${passenger.uv_image }  -->
						                                    <img src="<c:url value="/resources/visaImages/${passenger.uv_image }"></c:url>" class="img-fluid" alt="Responsive image">
						                                </div>
						                                </c:if> 
														 <c:if test="${ not empty passenger.ir_image  }">
						                                <div class="item" data-slide-number="2">
						                                    <img src="<c:url value="/resources/visaImages/${passenger.ir_image }"></c:url>" class="img-fluid" alt="Responsive image">
						                                </div>
						                                </c:if>
						                            </div>                           
						                    </div>
	                                   </div>
	                                </div>
	                             
                                	<div class = "row img-row-tumbnal" id="slider-thumbs">
                                	<c:if test="${ not empty passenger.visible_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-0"><!-- ${passenger.visible_image } -->
									         <img src = "<c:url value="/resources/visaImages/${passenger.visible_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									   
									   <c:if test="${ not empty passenger.uv_image  }"> 
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-1">
									         <img src = "<c:url value="/resources/visaImages/${passenger.uv_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   
									   </c:if> 
									    <c:if test="${ not empty passenger.ir_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-2">
									         <img src = "<c:url value="/resources/visaImages/${passenger.ir_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									 								   
									</div>
							    </div> 
<%-- 							     <fmt:formatDate value="${passenger.created_date}" var="formattedDate" type="date" pattern="dd-MMM-yyyy" />
 --%>				                <div class="col-xs-12 col-sm-7">

				                   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date</label>  
								    <div class="col-sm-7 col-xs-10"><div class="date" id='datetimepicker1'>
					                    <input type='hidden' class="form-control" value="${passenger.created_date}" id="viewpassengerdate" readonly="true"/>
					                                
         <form:input type='text' class="form-control datepicker_view" path="" value=""  id="viewdatevalue" readonly="true" />
 
				                    </div></div>
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="passportno">Passport Number</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" path="passport_num" id="arrival_passportno" readonly="true"/></div>  
								  </div> 

								   <!-- <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Passport Type</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div> 
 -->

		                           <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="sname">Surname</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="sur_name" class="form-control" id="sname" readonly="true"/></div>  
								   </div> 
								  


								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="fname">First Name</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="first_name" class="form-control" id="fname" readonly="true"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="mname">Middle Name</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="middle_name"  class="form-control" id="mname" readonly="true"/></div>  
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date of Birth</label>  
								    <div class="col-sm-7 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input type='text' class="form-control datepicker_12423" path="dob" readonly="true"/>
				                    </div></div>
								  </div> 
								    
								    <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="mname">Gender</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="gender"  class="form-control" id="gender" readonly="true"/></div>  
								  </div> 
								  
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Nationality</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" id="arrival_nationality" path="nationality" readonly="true"/></div>  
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
								  
								
								    <c:if test="${passenger.holdType != 0 }">
								  		  <jsp:useBean id="banTypes" class="java.util.HashMap" scope="request"/>
											<c:set target="${banTypes}" property="1" value="BlackListed"/>
											<c:set target="${banTypes}" property="2" value="Deported"/>
											<c:set target="${banTypes}" property="3" value="Travel ban"/>
											<c:set target="${banTypes}" property="4" value="Over Stayed"/>
											<c:set target="${banTypes}" property="5" value="No Visa Found"/><!--Override  -->
											<!-- Black Listed -->
											<c:if test="${passenger.holdType == 1 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="BlackListed" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
									  		<!-- Deported -->
									  		<c:if test="${passenger.holdType == 2 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="Deported" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
									  		
									  		<!-- Travel ban -->
									  		<c:if test="${passenger.holdType == 3 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="TravelBanned" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
									  		<!-- OverStayed -->
									  		<c:if test="${passenger.holdType == 4 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="Over Stayed" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
									  		<!-- OverStayed -->
									  		<c:if test="${passenger.holdType == 5 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="No Visa Found" readonly="true"/></div><!--Override  -->  
									  			</div> 
									  		</c:if>
								  </c:if>
								  
								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Officer</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" name="checking_officer"  id="checking_officer" value="${passenger.checking_officer}" readonly="true"/></div>  
								  </div> 
								  
								    <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Flight Code</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" name="flight_num"  id="flight_num" value="${passenger.flight_num}" readonly="true"/></div>  
								  </div> 
								  
								     <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Flight Name</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" name="flight_name"  id="flight_name" value="${passenger.flight_name}" readonly="true"/></div>  
								  </div> 
								  
					<div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="reason"> Reason </label>  
									    				<div class="col-sm-7 col-xs-10">
									    				<textarea class="form-control lg-inp" name="reason" id="ban_reason" readonly="true">${passenger.reason }</textarea>
									    				<%-- <input type="text" class="form-control" id="ban_reason" value="${passenger.reason }" readonly="true"/> --%>
									    				</div>  
								  	</div>
								  	<br>
								  	<br>
								  	<br>
								  	
								  	
								  
								  	<div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="document_upload"> Document Attached </label>  
									    				<div class="col-sm-5 col-xs-8">
									    				<input type="text" class="form-control" id="ban_document" value="${passenger.documentupload }" readonly="true"/>
									    				</div>  
									    				<div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="passenger_document" href="#"> 
													<c:if test="${! empty passenger.documentupload }">
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal" class="img-thumbnail" src="/visa/resources/images/view.png">
												</c:if>
												</a>
												</div>
								  	</div>
								  	
								  	<!-- Modal -->
									<div id="myModal" class="modal fade" role="dialog">
  										<div class="modal-dialog" style="width:70%; height:90%">
    									<!-- Modal content-->
    										<div class="modal-content">
      											<div class="modal-header">
        											<button type="button" class="close" data-dismiss="modal">&times;</button>
        												<h4 class="modal-title">Document Preview</h4>
      												</div>
												      <div class="modal-body" id="passenger_document_append">
												      
												      </div>
												      <div class="modal-footer">
												        <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
												      </div>
												    </div>
									
									  </div>
									</div>
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	
								  	 
								  <jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<c:set target="${yourNewMap}" property="inprogress" value="InProgress"/>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="overstayed" value="Over Stayed"/>
									<c:set target="${yourNewMap}" property="override" value="Over Ride"/>
								  
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="status">Status</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="arrival_nationality" value="${yourNewMap[passenger.status]}" readonly="true"/></div>  
								  </div> 
								  
								  <div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="reason"> Remark </label>  
									    				<div class="col-sm-7 col-xs-10">
									    				<textarea class="form-control lg-inp" name="reason" id="ban_reason" readonly="true">${passenger.remark }</textarea>
									    				<%-- <input type="text" class="form-control" id="ban_reason" value="${passenger.reason }" readonly="true"/> --%>
									    				</div>  
								  	</div>
								  
								  
								</div>

							</div>	 

							
							<c:if test="${!empty visa}">
							<div class="row visa-detail-table1">
								<div class="col-sm-5 col-xs-12"></div>
								<div class="col-sm-7 col-xs-12">
									<fieldset class="fieldsetstyle field-custom">
										<legend class="lagendstyle leg-custom">Visa Details</legend>
					                    
					           <fmt:formatDate value="${visa.issued_date}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
					                    
					                     <fmt:formatDate value="${visa.expiry_date}" var="formattedDate1" 
                                type="date" pattern="dd-MMM-yyyy" />
					                    
					                    <table id ="arrival_table" class="table table-bordered table-responsive table-condensed">
										  <thead>
										    <tr>      
										      <th class="c-black">Visa No.</th>
										      <th class="c-black">Visa Issue Date</th>
										      <th class="c-black">Visa Expiry Date</th>
										      <th class="c-black">Visa Type</th>
										       <th class="c-black">Category</th>
										    </tr>
										  </thead>
										  <tbody>
										    <tr>
										      <td>${visa.visa_number}</td>
										      <td>${formattedDate}</td>
										      <td>${formattedDate1}</td>
										      <td>${visa.visa_type }</td>
										      <td>${category }</td>
										    </tr> 
										  </tbody>
										</table>
	                                </fieldset>	
								</div>
							</div>
							</c:if>

							
							    

							<br/>


						    <div class="form-group text-center" id="button_actions">
						    	<!-- <button type="submit" name="checkout" value="checkout1" class="btn btn-primary rectborder grencolor checkout"> Immigration Cleared</button>
						    	<button type="submit" name="eligible" value="eligible1" class="btn btn-primary rectborder grencolor eligible">Eligible for On Arrival Visa</button>
						        <button type="submit" name="onhold" value="onhold1" class="btn btn-primary rectborder yellocolor onhold">On Hold</button>
							    <button type="submit" name="rejected" value="rejected1" class="btn btn-primary rectborder redcolor rejected">Rejected</button>
								<button type="submit" class="btn btn-primary rectborder cancel" id="live_cancel">Cancel</button>    -->    			    
								<a class="btn btn-primary rectborder" id="passanger_print">Print</a>  
						       <%--   <a href="${pageContext.request.contextPath}/arrival/list" class="btn btn-primary rectborder" id="">Send Via Email</a>    --%>
								<a href="${pageContext.request.contextPath}/arrival/list" class="btn btn-primary rectborder">Back</a>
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