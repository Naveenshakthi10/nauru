<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    <div class="container"> 
    <h1 align="center" style="color: grey">${message}</h1>  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      <div class="panel-body">
		      <form:form action="${pageContext.request.contextPath}/upload/directExcel" method="post" enctype="multipart/form-data">
		      	<fieldset>
    <legend> Upload Excel File </legend> 

    <!--   <a  target="_blank" href="/visa/resources/pdf/Direct_immigration - Format.xlsx">Download Excel Template</a> -->
       <div id="err" style="color: red;" align="left"></div>
    <div class='row'>
    
        <div class='col-sm-4' >    
       
            <div class='form-group'>
           
                <label for="user_title"> Select Excel File </label>
                <input name="excelfile" type="file" id="upld_value">
            </div>
        </div>
        
     
        <!-- <div class='col-sm-4'>
            <div class='form-group'>
                <label for="user_firstname"> Select Type </label>
                <select class="form-control" id="vw_template_name" name="entry_type" >
						<option value="incoming"> Incoming </option>
						<option value="outgoing"> Outgoing </option>
					</select>
            </div>
        </div> -->
        <div class='col-sm-4'>
            <div class='form-group'>
                <label for="user_lastname"></label>
                <button type="submit" class="btn btn-primary rectborder" id="upload">Upload</button>
            </div>
        </div>
         <div class='col-sm-4' style="height: 150px;">
       
          <div class='form-group'>
           <h4>HELP</h4> 
           	  * Download the template form <a  target="_blank" href="/visa/resources/pdf/Direct_immigration - Format.xlsx">Link</a></br>
              * Save the data in template format </br>
              * Select the excel file using file chooser </br>
              * Click the Upload button </br>
            </div>
        </div>
    </div>
   
</fieldset>
</form:form>

		      
		      
		      </div>
		    </div>
		 </div>
		 
		 
	</div>
</tiles:putAttribute>
</tiles:insertDefinition>
    