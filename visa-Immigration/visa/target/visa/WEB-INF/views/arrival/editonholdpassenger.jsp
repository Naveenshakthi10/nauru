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
			    	<c:choose>
			    		<c:when test="${passenger.status == 'override' }">
			    			<h1>EDIT - OVER RIDE</h1> 
			    		</c:when>
			    		<c:when test="${passenger.status == 'onhold' }">
			    			<h1>EDIT - ON HOLD</h1> 
			    		</c:when>
			    		<c:otherwise>
			    			<h1>EDIT </h1> 
			    		</c:otherwise>
			    	</c:choose>
					 
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/passengerlist/edit/onhold/${id }" commandName="passportinfo" method="post" enctype="multipart/form-data">  
					    <div class="form-class-nw" >
						
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						
                            <div class="row">  

				                <div class="col-xs-12 col-sm-7">

				                   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date</label>  
								    <div class="col-sm-7 col-xs-10"><div class="date" id='datetimepicker1'>
<!-- 					                    <input type='text' class="form-control datepicker" id="current_datepicker" readonly="true"/>
 -->					           <input type='hidden' class="form-control" value="${passenger.created_date}" id="viewpassengerdate" readonly="true"/>
					                                
         <form:input type='text' class="form-control datepicker_view" path="" value=""  id="viewdatevalue" readonly="true" />
 
				                    </div></div>
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="passportno">Passport Number</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" path="passport_num" id="arrival_passportno" readonly="true"/></div>  
								  </div> 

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
					                    <form:input type='text' class="form-control datepicker" path="dob" readonly="true"/>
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
								  <c:if test="${passenger.holdType != 0 }">
								  		  <jsp:useBean id="banTypes" class="java.util.HashMap" scope="request"/>
											<c:set target="${banTypes}" property="1" value="BlackListed"/>
											<c:set target="${banTypes}" property="2" value="Deported"/>
											<c:set target="${banTypes}" property="3" value="Travel ban"/>
											<c:set target="${banTypes}" property="4" value="Over Stayed"/>
											<c:set target="${banTypes}" property="5" value="Override"/>
											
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
									  		<c:if test="${passenger.holdType == 5 }">
												 <div class="form-group">  
									    			<label class="col-sm-5 col-xs-12" for="banTypes"> Ban Type</label>  
									    				<div class="col-sm-7 col-xs-10"><input type="text" class="form-control" id="ban_type" value="No Visa Found" readonly="true"/></div>  
									  			</div> 
									  		</c:if>
								  </c:if>
							
								  <div id="reason_error" class="error_cus" style="color: red; padding-left:165px;"  align="center" >Enter Reason</div> 
								  
								  <c:if test="${passenger.status == 'override' || passenger.status == 'onhold' }">
								   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Officer</label>  
								    <div class="col-sm-7 col-xs-10"><input type="text" class="form-control" name="checking_officer"  id="checking_officer" value="${passenger.checking_officer}" readonly="true"/></div>  
								  </div> 
								  	<div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="reason"> Reason <span class="required"> *</span></label>  
									    				<div class="col-sm-7 col-xs-10">
									    				<textarea class="form-control lg-inp" name="reason" id="ban_reason">${passenger.reason }</textarea>
									    				<%-- <input type="text" class="form-control" id="ban_reason" value="${passenger.reason }" readonly="true"/> --%>
									    				</div>  
								  	</div>
								  	<br>
								  	<br>
								  	<br>
								  	
								  	<c:choose>
								  		<c:when test="${not empty passenger.documentupload  }">
								  		
								  		<div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="document_upload"> Document Attached </label>  
									    				<div class="col-sm-5 col-xs-8">
									    				<input type="text" class="form-control" id="ban_document" value="${passenger.documentupload }" readonly="true"/>
									    				</div>  
									    				<div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="passenger_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
								  	</div>
								  		
								  		</c:when>
								  		<c:otherwise>
								  				
								  		<div class="form-group">
								  		<label class="col-sm-5 col-xs-12" for="document_upload"> Attach Document </label>  
									    				<div class="col-sm-7 col-xs-8">
									    				<input type="file" class="form-control file_attach_style" name="file" id="document_ban">
									    				</div>  
									    				<!-- <div class="col-sm-2 col-xs-2">
															<a class="pop_class" id="pop_0" href="#"> 
																<img width="30" height="30" style="max-width: inherit;" alt="" class="img-thumbnail" src="/visa/resources/images/view.png">
															</a>
														</div> -->
								  	</div> 
								  		</c:otherwise>
								  	</c:choose>
								  	
								  	<!-- Modal -->
									<div id="myModal" class="modal fade" role="dialog">
  										<div class="modal-dialog" style="width:70%; height:80%">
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
								  	
								  	
								  </c:if>
								<c:set var="passenger_status" value="${passenger.status}" />
								  <jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<%-- <c:set target="${yourNewMap}" property="inprogress" value="InProgress"/> --%>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<%-- <c:set target="${yourNewMap}" property="overstayed" value="Over Stayed"/> --%>
									<c:set target="${yourNewMap}" property="override" value="Override"/>
								  <%-- <c:if test="${!empty visa}"> --%>
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="status">Status</label>  
								    <div class="col-sm-7 col-xs-10">
								    <%-- <input type="text" class="form-control" id="arrival_nationality" value="${yourNewMap[passenger.status]}" readonly="true"/> --%>
								    <select class="form-control" id="" name="status">
								    	<c:forEach var="status" items="${yourNewMap}">
    											<%-- Country: ${status.key}  - Capital: ${status.value} --%>
    											<c:choose>
    											<c:when test="${status.key == passenger_status }">
    												<option value="${status.key}" selected><c:out value="${status.value}" ></c:out></option>
    											</c:when>
    											<c:otherwise>
    												<option value="${status.key}"><c:out value="${status.value}" ></c:out></option>
    											</c:otherwise>
    											</c:choose>
    											
    											
											</c:forEach>
									   <%--  <option value="approved"> Immigration cleared</option>
									    <option value="rejected"> Rejected </option>
									    <option value="override">Over Ride</option>			 --%>				  
									 </select>
								    
								    </div>  
								  </div> 
								  
								 <%--  </c:if> --%>
								  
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
										    </tr>
										  </thead>
										  <tbody>
										    <tr>
										      <td>${visa.visa_number}</td>
										      <td>${formattedDate}</td>
										      <td>${formattedDate1}</td>
										      <td>${visa.visa_type }</td>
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
								<button type="submit" class="btn btn-primary rectborder" id="up_hold"> Update </button>  			    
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
    
    </tiles:putAttribute>
</tiles:insertDefinition>
