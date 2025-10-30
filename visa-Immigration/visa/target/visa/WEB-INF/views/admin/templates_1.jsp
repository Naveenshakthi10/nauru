<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1> TEMPLATES </h1> 
					
					<br>
					<h4> VISA TEMPLATE </h4> 
					<br>
					
					<div id="visa_letter">
					<div class="summernote"></div>
					

					 <a href="#" class="btn btn-primary rectborder summer_note_submit" id="visa_letter">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Template Saved Successfully.
						</div>
						
					</div>
					
					<br>
					<h4> INVOICE TEMPLATE </h4> 
					<br>
					
					
					 <div id="invoice_template">
					
						<div class="summernote"></div>

					 <a href="#" class="btn btn-primary rectborder summer_note_submit" id="invoice_template">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Template Saved Successfully.
						</div>
					
					</div> 
					
					<!-- <h4> RE-EVIDENCE TEMPLATE </h4> 
					<br>
					
					
					 <div id="reevidence_template">
					
						<div class="summernote"></div>

					 <a href="#" class="btn btn-primary rectborder summer_note_submit" id="reevidence_template">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Template Saved Successfully.
						</div>
					
					</div>  -->
				</div>
				</div>
			</div>
		</div>
	</div>
    
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>
    