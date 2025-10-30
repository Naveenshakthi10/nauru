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
					<h1>VIEW - COUNTRY</h1>  
					<br/><br/>
					
					    <div class="form-class-nw" >
						 
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="name"> Country Name</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" id="country_name" value="${country.country }" readonly="readonly"/></div> 
						    </div> 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="country_code"> Country Code <span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" id="country_code" value="${country.country_code }" readonly="readonly"/>
						     </div> 

						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Is Visa Required</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<c:if test="${country.is_visarequired == 1 }">
										<input type="text" class="form-control preview-style" id="country_code" value="Yes" readonly="readonly"/>
									</c:if>
									<c:if test="${country.is_visarequired == 0 }">
										<input type="text" class="form-control preview-style" id="country_code" value="No" readonly="readonly"/>
									</c:if>
							    
							 </div>  
						  </div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Is Arrival </label>  
						    <div class="col-sm-5 col-xs-10">
						    		<c:if test="${country.is_arrival == 1 }">
										<input type="text" class="form-control preview-style" id="is_arrival" value="Yes" readonly="readonly"/>
									</c:if>
									<c:if test="${country.is_arrival == 0 }">
										<input type="text" class="form-control preview-style" id="is_arrival" value="No" readonly="readonly"/>
									</c:if>
							    
							 </div>  
						  </div>
						
						  </br>
						  <div class="form-group text-center">
						  	<a href="${pageContext.request.contextPath}/admin/allcountries" class="btn btn-primary rectborder">Submit</a>
						  
						  	<a href="${pageContext.request.contextPath}/admin/countries/edit/country/${country.id }" class="btn btn-primary rectborder">Edit</a>
						    </div>
						    </div>
			    </div> 
			    </div>
            </div>
        </div>
       
    </div>  
    <!--main body part**ends-->
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>

