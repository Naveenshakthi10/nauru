<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <div class="container">
    	<div class="row">
	    	<div class="maindiv" style="width:100%;">    
			    <div class="panel panel-default panel-style">  
			      
			      <div class="panel-body">
			    <!-- 
				    <div class="tbll">
						<h1> New Template </h1>  
						<br/><br/> -->
						
						<!-- <div class="row">
							<div class="col-md-4">
							<label for="visa_type"> Select Visa Type</label>
							<input type="text" name="visa_type" id="tmpl_visa_type">
							<select class="form-control" id="tmpl_visa_type" name="tmpl_visa_type" path="">
								<option value="0"> Select Template </option>
								<option value="visa_letter"> Visa Letter </option>
								<option value="invoice_template"> Invoice Template  </option>
							</select>
							</div>
							<div class="col-md-4">
							<label for="visa_type"> Select Classification</label>
							<input type="text" name="classification" id="tmpl_visa_classification">
							</div>
							<div class="col-md-4">
							<input type="submit" name="submit_visa_letter" id="selectvisasubmitt" value="Submit" class="btn btn-primary rectborder">
							</div>
						
						</div> -->
						
						
						<fieldset>
    <legend> New Template <span style="float:right;padding-bottom:5px"> <a href="${pageContext.request.contextPath}/admin/templates/new" class="btn btn-primary rectborder" style="margin-top:0px"> Add New </a> </span> </legend>
    <div class='row'>
        <div class='col-sm-4'>    
            <div class='form-group'>
                <label for="user_title"> Select Template Type </label>
               <!--  <div class="col-sm-5 col-xs-10"> -->
					<select class="form-control" id="tmpl_visa_type" name="tmpl_visa_type" path="">
						<option value="0"> Select Template </option>
						<option value="visa_letter"> Visa Letter </option>
						<option value="invoice_template"> Invoice Template  </option>
					<!-- 	<option  value="reevidence_template">Re-evidence Template</option> -->
					</select>
				<!-- </div>   -->
            </div>
        </div>
        <div class='col-sm-4'>
            <div class='form-group'>
                <label for="user_firstname"> Enter Template Name </label>
				<input class="form-control" type="text" name="classification" id="tmpl_visa_classification">
            </div>
        </div>
        <div class='col-sm-4'>
            <div class='form-group'>
               <!--  <label for="user_lastname"></label>
                <input class="form-control" id="user_lastname" name="user[lastname]" required="true" size="30" type="text" />
                <button type="button" class="btn btn-primary btn-lg btn-block" name="submit_visa_letter" id="selectvisasubmitt"> Submit </button> -->
            </div>
        </div>
    </div>
</fieldset>
						
						
						
						
						
					</div>
				</div>
			</div>
		</div>
		
		<div class="maindiv templates_div templates_first_div"  style="width:100%;"> 	   
		    <div class="panel panel-default panel-style certificate-panel">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<div class="summernote"></div>
					 <a href="#" class="btn btn-primary rectborder create_template" id="visa_letter">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Template Saved Successfully.
						</div>
				</div>
				</div>
			</div>
		</div>
				
    	
    	</div>
    </div>
    
   <!--  <div class="container">  
    	<div class="row">
        <div class="col-sm-3 col-md-3">
            <div class="panel-group" id="accordion">
                   <div class="panel panel-default">
                    <div class="panel-heading">
                        <h4 class="panel-title">
                            <a data-toggle="collapse" data-parent="#accordion" href="#collapseOne"><span class="glyphicon glyphicon-folder-close">
                            </span>Content</a>
                        </h4>
                    </div>
                    <div id="collapseOne" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <table class="table">
                                <tr>
                                    <td>
                                        <a href="#" class="accordion_templates" data-rel="visa_letter">Visa Letter</a>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                		<a href="#" class="accordion_templates" data-rel="invoice_template"> Invoice Template </a>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <a href="#" class="accordion_templates" data-rel="visa_number"> Visa Number </a>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <a href="#" class="accordion_templates" data-rel="invoice_number"> Invoice Number </a>
                                       
                                    </td>
                                </tr>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    	<div class="col-sm-9 col-md-9">
    	
    	Visa Letter
        <div class="maindiv templates_div templates_first_div" id="visa_letter" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style certificate-panel">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>  TEMPLATE </h1> 
					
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
				
				</div>
				</div>
			</div>
		</div>
		
		<br>
		<br>
		
		Invoice Template
		    <div class="maindiv templates_div" id="invoice_template" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style certificate-panel">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>  TEMPLATE </h1> 
	
					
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
				</div>
				</div>
			</div>
		</div>
		
				Visa number
		    <div class="maindiv templates_div" id="visa_number" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style certificate-panel">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>  TEMPLATES </h1> 
					 <div id="visa_number_format">
						<label for="basic-url"> VISA NUMBER FORMAT</label>
							<div class="input-group">
							  
							  <input type="text" class="form-control formats" id="formats_visa" aria-describedby="basic-addon3">
							</div>

					 <a href="#" class="btn btn-primary rectborder format_note_submit" id="visa_number_format">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Format Saved Successfully.
						</div>
					
					</div> 
				</div>
				</div>
			</div>
		</div>
		
		
		    <div class="maindiv templates_div" id="invoice_number" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style certificate-panel">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>  TEMPLATE </h1> 
	
					 <div id="invoice_number_format">
					
						
						<label for="basic-url">INVOICE FORMAT</label>
							<div class="input-group">
							  <input type="text" class="form-control formats" id="formats_invoice" aria-describedby="basic-addon3">
							</div>

					 <a href="#" class="btn btn-primary rectborder format_note_submit" id="invoice_number_format">Save</a>
						<div class="alert alert-success templ_save" style="width:300px;">
  							Format Saved Successfully.
						</div>
					
					</div> 
				</div>
				</div>
			</div>
		</div>
		</div>
		
		</div>
	</div>
     -->
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>
    