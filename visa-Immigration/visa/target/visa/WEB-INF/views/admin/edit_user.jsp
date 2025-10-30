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
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>EDIT USER</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/admin/users/edit/${id}" method="post" commandName="user_obj" enctype="multipart/form-data" >  
					    <div class="form-class-nw" >
						 
                          
						  <div class="form-group">  
							<div id="name_error" class="error_cus" style="color: red;" align="center">Enter Name</div>
						    <label class="col-sm-4 col-xs-12" for="name">Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="name" path="name"/></div> 
						    </div> 
						 <input type="hidden" value="Business" id="type">
						  <div class="form-group">
							 <div id="email_error" class="error_cus" style="color: red;" align="center">Enter Email</div>
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control " id="emailid" path="email"/>
						     </div> 

						  </div> 
						  <input type="hidden" value="Business" id="visa-type">

						<%--   <div class="form-group"> 
						  	 <div id="password_error" class="error_cus" style="color: red;" align="center">Enter Password</div>
						    <label class="col-sm-4 col-xs-12" for="">Password</label>
						    <div class="col-sm-5 col-xs-10"><form:input type="password" class="form-control " id="password" path="password"/>
						     </div> 

						  </div>  --%>
					<%-- 
						  <form:hidden path="password"/>
						  <form:hidden path="create_date" value="${user_obj.create_date }"/>
						 <form:input path="create_date"/>
						   --%>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Roles</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="roles" name="role" path="role_id">
							    <c:if test="${!empty roles }">
							    	<c:forEach items="${roles}" var="role">
							    		<c:if test="${role.role_name=='clerk'}">
							    	<c:set value="Officer" var="roless"></c:set>
							    	</c:if>
							    	<c:if test="${role.role_name != 'clerk'}">
							    	<c:set value="${role.role_name}" var="roless"></c:set>
							    	</c:if>
							    		<form:option value="${role.id }">${roless}</form:option>
							    	</c:forEach>
							    </c:if>					   					  
							 </form:select></div>  
						  </div>
						  
						   <div id="role_div">
						   <div id="sig_error" class="error_cus" style="color: red;" align="center">Please select a file</div>
						  	<div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for=""> Signature </label>  
						    <div class="col-sm-5 col-xs-10">
						     <div data-tip="Choose a file of size 100 X 100 px">
						    <input type="file" id="director_signature" name="file" /></div> </div> 
						  </div>
						  
						  <!-- </div> -->
						  <%-- <c:out value="${user_obj.signature }"></c:out> --%>
						  <!--  <div id="role_di"> -->
						   <div id="desi_error" class="error_cus" style="color: red;" align="center">Enter Designation</div>
						   <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="emailid">Designation<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="designation" path="designation"/>
						     </div> 

						  </div>
						  <form:hidden path="" value="${signature}" id="sig"/>
						    	<div class="form-group">  
						   		<label class="col-sm-4 col-xs-12" for="visa-no"> Signature </label>   <!-- issue_signature -->
						   		 <div class="col-sm-5 col-xs-10"><input id="dir_signature" name="dir1_signature"  class="form-control" value="${signature }"  type="text"> 
						 		 </div> 
						  		<div class="col-sm-2 col-xs-2">
					              	 <a data-target="#myModal" data-toggle="modal" id="popmodal_8095" class="sign" href="#"> 
										  <img style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Signature" alt="" class="img-thumbnail" src="/visa/resources/images/view.png" width="30" height="30">
 			       		  			 </a>
					    		  </div>
						  </div>
						  
						  		<!-- Modal -->
								<div id="myModal" class="modal fade" role="dialog">
 									 <div class="modal-dialog">
    									<!-- Modal content-->
    									<div class="modal-content">
      										<div class="modal-header">
        										<button type="button" class="close" data-dismiss="modal">&times;</button>
        										<h4 class="modal-title">Signature Preview</h4>
      										</div>
      										<div class="modal-body">
        										<img  alt="Issue Signature" src="/visa/resources/images/${user_obj.signature }">
      										</div>
      										<div class="modal-footer">
        										<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
      										</div>
    									</div>
  									</div>
								</div>
						  
						   </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for=""> Is Active </label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="is_active" name="active" path="is_active">
							    		<form:option value="1">Yes</form:option>
							    		<form:option value="0">No</form:option>
							 </form:select></div>  
						  </div>
						  
						  <c:if test="${user_obj.role_id == 5 }">
						  	<%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for=""> Temp Director </label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control" id="temp_director" name="temp_director" path="issue_director">
							    		<form:option value="1">Yes</form:option>
							    		<form:option value="0">No</form:option>
							 </form:select> <form:input type="checkbox" id="enable_temp" path="issue_director" /></div>  
						  </div> --%>
						    <c:choose>
						  <c:when test="${!empty user_obj.signature}">
						  
						  
						<%--   	<div class="form-group">  
						   		<label class="col-sm-4 col-xs-12" for="visa-no"> Signature </label>   <!-- issue_signature -->
						   		 <div class="col-sm-5 col-xs-10"><input id="dir_signature" name="dir_signature" class="form-control" value="${user_obj.signature }" disabled="disabled" type="text"> 
						 		 </div> 
						  		<div class="col-sm-2 col-xs-2">
					              	 <a data-target="#myModal" data-toggle="modal" id="popmodal_8095" class="sign" href="#"> 
										  <img style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Visa" alt="" class="img-thumbnail" src="/visa/resources/images/view.png" width="30" height="30">
 			       		  			 </a>
					    		  </div>
						  </div>
						  
						  		<!-- Modal -->
								<div id="myModal" class="modal fade" role="dialog">
 									 <div class="modal-dialog">
    									<!-- Modal content-->
    									<div class="modal-content">
      										<div class="modal-header">
        										<button type="button" class="close" data-dismiss="modal">&times;</button>
        										<h4 class="modal-title">Signature Preview</h4>
      										</div>
      										<div class="modal-body">
        										<img  alt="Issue Signature" src="/visa/resources/images/${user_obj.signature }">
      										</div>
      										<div class="modal-footer">
        										<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
      										</div>
    									</div>
  									</div>
								</div> --%>
						  </c:when>
						 <%--  <c:otherwise>
						  	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for=""> Signature </label>  
						    <div class="col-sm-5 col-xs-10"> <input type="file" id="director_signature" name="file" /></div>  
						  </div>
						
						  
						  </c:otherwise> --%>
						  </c:choose>
						  
						  </c:if>
					 <%--  <c:if test="${user_obj.role_id == 5}"> --%>
					<%--  <div id="role_di">
						   <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="emailid">Designation<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="designation" path="designation"/>
						     </div> 

						  </div></div> --%>
						<%--   </c:if> 
						   --%>
						  <form:hidden path="signature" />
						  
						  <div align="center">
						  	 <label for="changepass"  style="color: #263c75">
                              <input type="checkbox" id="changepass" />
                                  Change Password
                              </label>
							</div>
						<div id="dvChange" style="display: none">  
						    <div class="form-group">
							 <div id="newpass_error" class="error_cus" style="color: red;" align="center">Enter Password</div>
						    <label class="col-sm-4 col-xs-12" for="newpass">New password<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="password" class="form-control " id="newpass" path="new_password" showPassword="true"/>
						     </div> 

						  </div> 

						  <div class="form-group"> 
						  	 <div id="conpass_error" class="error_cus" style="color: red;" align="center">Enter Password</div>
						   	 <div id="matchpass_error" class="error_cus" style="color: red;" align="center">Should match with new password</div>
						   
						    <label class="col-sm-4 col-xs-12" for="">Confirm Password<span class="required"> *</span></label>
						    <div class="col-sm-5 col-xs-10"><form:input type="password" class="form-control " id="conpass" path="con_password"/>
						     </div>
						  </div>
						  <div class="form-group text-center" id="">
							  <button type="submit" class="btn btn-primary rectborder" id="edit_user_match">Submit</button>
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div>
						</div>
						
						  </br>
						  <div class="form-group text-center" id="normal">
							  <button type="submit" class="btn btn-primary rectborder" id="edit_user">Submit</button>
							<!--   <button type="submit" class="btn btn-primary rectborder">Cancel</button>    -->    			    
							<a href="/visa/admin/listusers"><button type="button" class="btn btn-primary rectborder">Cancel</button>  </a>    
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

