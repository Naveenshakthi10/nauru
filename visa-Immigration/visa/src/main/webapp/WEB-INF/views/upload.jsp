<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      <div class="panel-body">
		      <form:form action="${pageContext.request.contextPath}/upload/processExcel" method="post" enctype="multipart/form-data">
		      	<fieldset>
    <legend> Upload Excel File </legend>
    <div class='row'>
        <div class='col-sm-4'>    
            <div class='form-group'>
                <label for="user_title"> Select Excel File </label>
                <input name="excelfile" type="file">
            </div>
        </div>
        <div class='col-sm-4'>
            <div class='form-group'>
                <label for="user_firstname"> Select Type </label>
                <select class="form-control" id="vw_template_name" name="type_visa" >
						<option value="new"> New Visa </option>
						<option value="renewal"> Renewal Visa  </option>
					</select>
            </div>
        </div>
        <div class='col-sm-4'>
            <div class='form-group'>
                <label for="user_lastname"></label>
                <button type="submit" class="btn btn-primary rectborder" id="upload">Preview</button>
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
    