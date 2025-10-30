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
		      
		   <%--        <div class="tbll">
					<h1> MANAGE VISA TYPES </h1>  
					
					<br/>
					<br/>
					<table class="table table-striped table-hover table-responsive table-condensed "> 
					
					<tr>
						<th> Category </th>
						<th> Fee </th>
						<th> Processing Fee </th>
						<th> Edit </th>
						<th> Delete </th>
					</tr>
						<c:if test="${!empty alltypes}">
						  <c:forEach items="${alltypes}" var="type">
						  	<tr>
						  		<td><c:out value="${type.category }"></c:out></td>
						  		<td><c:out value="${type.fees}"></c:out></td>
						  		<td><c:out value="${type.processing_fees }"></c:out></td>
						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/visatypes/edit/${type.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/visatypes/delete/${type.id }"><img id="logo" src='<c:url value="/resources/images/delete_icon.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
						  	</tr>
						  
						  		
						  
						  </c:forEach>
						 </c:if>
						
						 
					
					</table>
					
					
					</div>
					</br> --%>
					<hr>
		    
			    <div class="tbll">
					<h1> EDIT VISA TYPE</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/admin/visatypes/edit/${ id }" method="post" commandName="visatypeinfo">  
					    <div class="form-class-nw" >
					    
					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="caregory"> Visa Type </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="type"  path="visa_type"/></div> 
						    </div>
					    
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="caregory"> Visa Category </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="category"  path="category"/></div> 
						    </div> 
						    
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="classification">
							    <form:option value="no" >select</form:option> 
							    <form:option value="Employment(Gov) ">Employment(Gov)</form:option>
							    <form:option value="Employment(RPC)">Employment(RPC)</form:option>
							    <form:option value="General">General</form:option>
							    <form:option value="Others(Domestic Duties)">Others(Domestic Duties)</form:option>	
							    <form:option value="Diplomatic">Diplomatic</form:option>
							    <form:option value="Education">Education</form:option>
							    <form:option value="Media">Media</form:option>
							    <form:option value="Religious Vocation">Religious Vocation</form:option>	
							    <form:option value="Research">Research</form:option>	
							    <form:option value="Dependent(Gov)">Dependent(Gov)</form:option>
							    <form:option value="Dependent(Others)">Dependent(Others)</form:option>
							    <form:option value="Visit">Visit</form:option>
							    <form:option value="Tourist">Tourist</form:option>
							</form:select></div> 
                            </div> 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fee"> Visa Fee </label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control"  id="fees" path="fees" />
						     </div> 

						  </div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee"> Processing Fee <span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="processing_fees" path="processing_fees"/>
						     </div> 

						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa_number_format"> Visa Number Format  </label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control"  id="visa_number_format" path="visa_number_format" />
						     </div> 
						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="renewal_format"> Visa Renewal Format  </label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control"  id="renewal_format" path="renewal_format" />
						     </div> 
						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="invoice_format"> Invoice Format  </label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control"  id="invoice_format" path="invoice_format" />
						     </div> 
						  </div> 
						  
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa_template"> Select Visa Template </label>  
						    <div class="col-sm-5 col-xs-10">
						    <form:select class="form-control" id="visa_template" path="visa_template">
							    <form:option value="0" >select</form:option> 
							    <c:if test="${!empty visaTemplates }">
							    	<c:forEach items="${visaTemplates}" var="visatemplate">
							    		<form:option value="${visatemplate.id }">${ visatemplate.template_name }</form:option>
							    	</c:forEach>
							    </c:if>
							 </form:select></div>  
						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="invoice_template"> Select Invoice Template </label>  
						    <div class="col-sm-5 col-xs-10">
						    <form:select class="form-control" id="invoice_template" path="invoice_template">
							    <form:option value="0" >select</form:option> 
							    <c:if test="${!empty invoiceTemplates }">
							    	<c:forEach items="${invoiceTemplates}" var="invoicetemplate">
							    		<form:option value="${invoicetemplate.id }">${ invoicetemplate.template_name }</form:option>
							    	</c:forEach>
							    </c:if>
							 </form:select></div>  
						  </div> 
						  
						 <%--     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="reevidence_template"> Select Re-evidence Template </label>  
						    <div class="col-sm-5 col-xs-10">
						    <form:select class="form-control" id="reevidence_template" path="reevidence_template">
							    <form:option value="0" >select</form:option> 
							    <c:if test="${!empty reevidenceTemplates }">
							    	<c:forEach items="${reevidenceTemplates}" var="reevidencetemplate">
							    		<form:option value="${reevidencetemplate.id }">${ reevidencetemplate.template_name }</form:option>
							    	</c:forEach>
							    </c:if>
							 </form:select></div>  
						  </div>  --%>
								  
						 
						  </br>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder"> Save </button>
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
    