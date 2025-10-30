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
			    <c:if test="${! empty country.id }">
			    	<h1>EDIT - COUNTRY</h1>  
			    </c:if>
			    <c:if test="${empty country.id }">
			    	<h1>ADD - COUNTRY</h1>  
			    </c:if>
					
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/admin/countries/processform/${id}" method="post" commandName="country">  
					    <div class="form-class-nw" >
						 
                 <div id="name_error" class="error_cus" style="color: red;" align="center">Enter Country </div>
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="name"> Country Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="country_name" path="country"/></div> 
						    </div> 
						 
						 						  <div id="code_error" class="error_cus" style="color: red;" align="center">Enter Code.</div>
						 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="country_code"> Country Code <span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="country_code" path="country_code"/>
						     </div> 

						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Is Visa Required</label>  
						    <div class="col-sm-5 col-xs-10">
							    <form:select class="form-control" id="is_visa_required" name="is_visa_required" path="is_visarequired">
								  	<form:option value="1"> Yes </form:option>
								  	<form:option value="0"> No </form:option>
								 </form:select>
							 </div>  
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Is Arrival </label>  
						    <div class="col-sm-5 col-xs-10">
							    <form:select class="form-control" id="is_visa_arrival" name="is_visa_arrival" path="is_arrival">
								  	<form:option value="1"> Yes </form:option>
								  	<form:option value="0"> No </form:option>
								 </form:select>
							 </div>  
						  </div>
						
						  </br>
						  <div class="form-group text-center">
						  		
						  		 <c:if test="${!empty country.id }">
			    					<button type="submit" name="action" value="update"  class="btn btn-primary rectborder"> Update </button>
			    				</c:if>
			    				
			    				<c:if test="${empty country.id  }">
			    				<button type="submit" name="action" value="add" id="add_con"  class="btn btn-primary rectborder"> Add </button>
			    				</c:if>
							  
							    <a href="/visa/admin//allcountries">
							  <button type="button" class="btn btn-primary rectborder">Cancel</button>    </a>   			    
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

