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
					<h1>EDIT - OVER STAYED</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/passengerlist/edit/onhold/${id }" commandName="passportinfo" method="post">  
					    <div class="form-class-nw" >
						
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						
                            <div class="row">  

               <%--                  <div class="col-xs-12 col-sm-5"> 
	                                <div class = "row">
	                                   <div class = "col-sm-12 col-xs-12 scan-img-lg" id="carousel-bounding-box">
	                                   <div class="carousel slide" id="myCarousel">
						                                <!-- Carousel items -->
						                            <div class="carousel-inner">
						                            <c:if test="${ not empty passportinfo.visible_image  }">
						                                <div class="active item" data-slide-number="0">
						                                    <img src='<c:url value="http://localhost/visa/${passportinfo.visible_image }"></c:url>' class="img-fluid" alt="Responsive image">
						                                </div>
						                               </c:if>
						                               
						                                 <c:if test="${ not empty passportinfo.uv_image  }">

						                                <div class="item" data-slide-number="1">
						                                    <img src="<c:url value="http://localhost/visa/${passportinfo.uv_image }"></c:url>" class="img-fluid" alt="Responsive image">
						                                </div>
						                                </c:if>
														 <c:if test="${ not empty passportinfo.ir_image  }">
						                                <div class="item" data-slide-number="2">
						                                    <img src="<c:url value="http://localhost/visa/${passportinfo.ir_image }"></c:url>" class="img-fluid" alt="Responsive image">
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
									         <img src = "<c:url value="http://localhost/visa/${passportinfo.visible_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									   
									   <c:if test="${ not empty passportinfo.uv_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-1">
									         <img src = "<c:url value="http://localhost/visa/${passportinfo.uv_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   
									   </c:if>
									    <c:if test="${ not empty passportinfo.ir_image  }">
									   <div class = "col-sm-4 col-xs-4 img-tumbnal-single">
									      <a href = "#" class = "thumbnail" id="carousel-selector-2">
									         <img src = "<c:url value="http://localhost/visa/${passportinfo.ir_image }"></c:url>" alt = "Generic placeholder thumbnail">
									      </a>
									   </div>
									   </c:if>
									 								   
									</div>
							    </div> --%>
				                <div class="col-xs-12 col-sm-7">

				                   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Date</label>  
								    <div class="col-sm-7 col-xs-10"><div class="date" id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" id="current_datepicker" readonly="true"/>
					         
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
					                    <form:input type='text' class="form-control datepicker" path="dob" readonly="true"/>
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="nationality">Nationality</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" class="form-control" id="arrival_nationality" path="nationality" readonly="true"/></div>  
								  </div> 
								  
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
								 
								<!--   <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="">Visa Required</label>  
								    <div class="col-sm-7 col-xs-10"><select class="form-control" id="">
									    <option value="1">Yes</option>
									    <option value="0">No</option>							  
									 </select></div>  
								  </div>  -->
								  <jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<c:set target="${yourNewMap}" property="inprogress" value="InProgress"/>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="overstayed" value="Over Stayed"/>
								  <c:if test="${!empty visa}">
								  <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="status">Status</label>  
								    <div class="col-sm-7 col-xs-10">
								    <%-- <input type="text" class="form-control" id="arrival_nationality" value="${yourNewMap[passenger.status]}" readonly="true"/> --%>
								    <select class="form-control" id="" name="status">
									    <option value="approved"> Immigration cleared</option>
									    <option value="rejected"> Rejected </option>							  
									 </select>
								    
								    </div>  
								  </div> 
								  </c:if>
								  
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
							
							<!-- <div class="form-group">  
								    <label class="col-sm-5 col-xs-12" for="remove_overstay"> Remove OverStayed</label>  
								    <div class="col-sm-7 col-xs-10"><input type="checkbox" value=""></div>  
								  </div> 
							
							<div class="remove_overstay">
								<div class="checkbox">
 								 <label><input type="checkbox" value="">Option 2</label>
								</div>
							</div>
 -->
							
							    

							<br/>


						    <div class="form-group text-center" id="button_actions">
						    	<!-- <button type="submit" name="checkout" value="checkout1" class="btn btn-primary rectborder grencolor checkout"> Immigration Cleared</button>
						    	<button type="submit" name="eligible" value="eligible1" class="btn btn-primary rectborder grencolor eligible">Eligible for On Arrival Visa</button>
						        <button type="submit" name="onhold" value="onhold1" class="btn btn-primary rectborder yellocolor onhold">On Hold</button>
							    <button type="submit" name="rejected" value="rejected1" class="btn btn-primary rectborder redcolor rejected">Rejected</button>
								<button type="submit" class="btn btn-primary rectborder cancel" id="live_cancel">Cancel</button>    -->  
								<button type="submit" class="btn btn-primary rectborder" id=""> Update </button>  			    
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