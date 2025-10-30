// Jquery wrapper for drupal to avoid conflicts between libraries.
(function ($) {
  // Jquery onload function.
  $(document).ready(function(){
	  /** Hide on Load **/
	  $(".vw_templates_div").hide();
	  //ONCHNAGE Template Type to get template Names
	  $("#vw_template_type").change(function(){
		  var value = $(this).val();
		  if(value != "0"){
			  $.ajax({
				  type: "post",
				  url: "/visa/admin/gettemplates/bytype",
				  cache: false,
				  cache: false, 
				  data:{"template_type":value},
				  success: function(response){
					  console.log(response);
					  $("#vw_template_name").empty().append("<option value='0' > Select Template Name </option>");
					  $.each(response, function(index, key) {
						  $('#vw_template_name').append($('<option>', { 
						        value: key.template_name,
						        text : key.template_name 
						    }));
						  //$("#vw_template_type").append("<option value='"+ key.template_name +"' >"+ key.template_name +"</option>");
						  //console.log(key.template_name);
					  })
					 
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
			
		  }
	  })
	  //Show Templates on Templates Page
	  $("#show_template").click(function(e){
		  e.preventDefault();
		  var template_type = $("#vw_template_type").val();
		  var template_name = $("#vw_template_name").val()
		  if(template_type != 0 && template_name != 0){
			  $.ajax({
				  type: "post",
				  url: "/visa/admin/gettemplates/bytype/byname",
				  cache: false,
				  cache: false, 
				  data:{"template_type":template_type,"template_name":template_name},
				  success: function(response){
					  console.log(response);
					  $('.summernote').summernote('code', response.template);
					  $(".vw_templates_div").show();
					  $(".vw_templates_div").attr('id', response.template_name);
				  },
				  error: function(){      
					  // alert('Error while request..');
				  }
			})
			  
		  }
	  });
	  
	  $(".summer_note_submit").click(function(e){
			//  alert("called");
			  e.preventDefault();
			  var template_type = $("#vw_template_type").val();
			  var template_name = $("#vw_template_name").val()
			  var markupStr = $('.summernote').summernote('code');
			  
			  //console.log(markupStr);
			  
			  $.ajax({
				  type: "post",
				  url: "/visa/admin/template/saveorupdate",
				  cache: false,
				  async: false,  
				  data:{"type":template_type,"template_name":template_name,"template":markupStr},
				  success: function(response){
					  console.log("Response is working");
					  //$('.templ_save').show().delay(5000).fadeOut();
					  swal({
						  title: "SUCCESS!",
						  text: "Template updated successfully!",
						  timer: 2000,
						  showConfirmButton: false
						});
					  
					 
					  },
					  error: function(){      
					 //  alert('Error while request on BlackListed');
					  }
			})
		  })
		  
		  
		  $("#previewButton").click(function(e){
			  console.log("Button Clicked");
			  e.preventDefault();
			  
			  var markupStr = $('.summernote').summernote('code');
			  console.log(markupStr);
			  $("#preview_model_body").empty().prepend(markupStr);
			  return;
			  
		  })
		  
		  $(".templ_save").hide();
		 $(".create_template").click(function(e){
			 e.preventDefault();
			 var template_type = $("#tmpl_visa_type").val();
			 var template_name = $("#tmpl_visa_classification").val();
			 var markupStr = $('.summernote').summernote('code');
			 //console.log(markupStr);
			 console.log(template_name);
			 if( template_name != "" && markupStr != "" && template_type != ""){
				 $.ajax({
					  type: "post",
					  url: "/visa/admin/template/saveorupdate",
					  cache: false,
					  async: false,  
					  data:{"type":template_type,"template_name":template_name,"template":markupStr},
					  success: function(response){
						  console.log("Response is working");
						  swal({
							  title: "SUCCESS!",
							  text: "Template created successfully!",
							  timer: 2000,
							  showConfirmButton: false
							});
						 // $('.templ_save').show().delay(5000).fadeOut();
						 
						  },
						  error: function(){      
						 //  alert('Error while request on BlackListed');
						  }
				})
				 
			 }
		 });
	  
  });
})(jQuery); 