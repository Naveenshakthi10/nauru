<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
 

<tiles:insertDefinition name="innerTemplate1">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container"> 
    	<div class="row">
    		 <div class="form-group" >  
						     <div class="col-sm-4 col-xs-12col-sm-5 col-xs-10 chart_year_pic">
						     <select class="form-control year_select"  id="high_chart_container-year" path="">
						   <option value="no" >select</option> 
							    			  
							 </select></div>
						  </div> 
    	</div> 
    
    	<div class="row">
    		<div class="col-md-6">
    			<div id="high_chart_container" style="width:100%">
    			
    			</div>
    		
    		</div>
    		
    		<div class="col-md-6">
    		
    			<div id="high_chart_container1" style="width:100%">
    			
    			</div>
    		
    		</div>
    	</div>
    	
    	<br/>
    	
    	<div class="row">
    		<div class="col-md-6">
    		
    			<div id="container_pie_one" style="width:100%">
    			
    			</div>
    		
    		</div>
    		
    		 <div class="col-md-6">
    			<div id="container_passenger_list" style="width:100%">
    			
    			</div>
    		
    		</div> 
    	</div>
    	<br/>
    	<div class="row">
    		<div class="col-md-12">
    		
    			<div id="container_classification_bus">
    			
    			</div>
    		</div>
    		
    		
    	</div>
    	<br/>
    	<div class="row">
    	
    		<div class="col-md-6">
    	
    			<div id="container_classification_dep">
    			
    			</div>
    		</div>
    		
    		<div class="col-md-6">
    	
    			<div id="container_classification_visit">
    			
    			</div>
    		</div>
    
    	</div>
  
    </div>
    </tiles:putAttribute>
</tiles:insertDefinition>



 