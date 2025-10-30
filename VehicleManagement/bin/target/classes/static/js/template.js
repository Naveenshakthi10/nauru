jQuery("document").ready(function($){ 
	
	$("#search_error").hide();
	$("#first").hide();
	$("#last").hide();
	$("#emailerr").hide();
	$("#roleerr").hide();
	$("#desigerr").hide();
	
	/*var pageURL = $(location).attr("pathname");
	//alert(pageURL);
	if(pageURL==='/application/list/applications?message=true'){
		swal({
			type:"success",
			title:"Registered Succesfully"
		})
		
	}*/
	
	
	var passs=$("#passSuccess").text().length;
	if(passs >5){
		swal({
			type:"success",
			title:"Password Successfully Changed"
		},
		 function(isConfirm) {
			
			  if (isConfirm) {
		window.location.href = "passwordChange";
			  }
		}
		
		);
	}
	
	var ownerChange =$("#changeSuccess").text().length;
	if(ownerChange >5){	
		swal({
			type:"success",
			title:"Owner Successfully Changed "
		},
		 function(isConfirm) {	
			  if (isConfirm) {
		window.location.href = "/application/view/"+$("#appMetaIdd").val();
			  }
		});
	}
	
	
	var userSuccess=$("#userSuccess").text().length;
	if(userSuccess >5){	
		swal({
			type:"success",
			title:"User Successfully Created"
		},
		 function(isConfirm) {	
			  if (isConfirm) {
		window.location.href = "registration";
			  }
		});
	}
	
	var classSucces=$("#classSuccess").text().length;
	if(classSucces >5){
		swal({
			type:"success",
			title:$("#classSuccess").text()
		},
		 function(isConfirm) {
			
			  if (isConfirm) {
		window.location.href = "/admin/vehicle/classification/lists";
			  }
		}
		
		);
	}
	
	var miscSuccess=$("#miscSucess").text().length;
	if(miscSuccess >5){
		swal({
			type:"success",
			title:$("#miscSucess").text()
		},
		 function(isConfirm) {
			
			  if (isConfirm) {
		window.location.href = "/admin/vehicle/miscellaneous/fee/list";
			  }
		}
		
		);
	}
	/*var RegiterSuccess=$("#registerSuccess").text().length;
	if(RegiterSuccess>5){
		swal({
			type:"success",
			title:$("#registerSuccess").text()
		},
		 function(isConfirm) {
			
			  if (isConfirm) {
				  $("#registerSuccess").remove();
		window.location.href = "/application/list/applications";
		
			  }
		}
		
		);
		
	}*/
	

	
	
	
	
	$("#searchBtn").click(function(event){
	
		//Get two values 
		//event.preventDefault();
		var searchValue = $("#table_filter").val();
	//alert("search value:"+searchValue);
		var filterBy  = $("#filterBy").val();
	//alert("filter value:"+filterBy);
		console.log("Search Value is :"+searchValue);
		console.log("Filter By is :"+filterBy);
		if(searchValue == '' || searchValue == null){
			//alert("search value cannot be Empty");
			//$("#search_error").show();
			swal({
				type:"warning",
				title:"Fields Cannot be Empty"
			}),
			event.preventDefault();
		}
		if(filterBy == 'no'){
			//alert("Please choose any value for Filter")
			//$("#search_error").show();
			//$("#search_error").show();
			swal({
				type:"warning",
				title:"Fields Cannot be Empty"
			}),
			event.preventDefault();
		}
		
	})


$("#quantity").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57))
		{        //display error message            
			return false;    
		} 
		});

	
	//alert("ready");
	/* $('.summernote').summernote({
		  height: 300,                 // set editor height
		  minHeight: null,             // set minimum height of editor
		  maxHeight: null,             // set maximum height of editor
		  focus: true                  // set focus to editable area after initializing summernote
		});
		  
	 $(".templates_first_div").show();
	 

		  $(".templ_save").hide();
		  
		  $('.summer_note_submit').click(function(e){
				//  alert("called");
				  e.preventDefault();
				  //var template_name = $(this).attr('id');
				  var template_namee=$('#vw_template_name').val();
				 // alert("inside"+template_name);
				  var markupStr = $('#'+template_namee+' .summernote').summernote('code');
				  alert(markupStr);
				  //console.log(markupStr);
				  $.ajax({
					  type: "post",
					  url: "/admin/templates/saveorupdate",
					  cache: false,
					  async: false,  
					  data:{template_name:template_namee, template:markupStr},
					  success: function(response){
						  console.log("Response is working");
						  $('#'+template_name+' .templ_save').show().delay(5000).fadeOut();
						 
						  },
						  error: function(){      
						 //  alert('Error while request on BlackListed');
						  }
				})
			  })*/
		  
	/*$("#genInsCertificate").click(function(event){
	event.preventDefault();
	})	  
		  
			  $("#genInsCertificate").click(function(event){
					
					
					var id = $("#app_id").val();
					var policy_number = $("#policyNumber").val();
					var classification=$("#classification").val();
					$.ajax({
						type: "post",					
						url: "/insurance/prepare/certificate",					
						cache: false,    					
						data:{app_id: id,policyNumber:policy_number,classiId:classification},          
						success: function( data ) { 
							$(".table_append").html(data['table']);
							console.log(data);          
						}
					});
					
				});*/
			  
    /**Search***/
	$('#tab').hide();
	$('#tab2').hide();
$("#search_new").click(function(e){
	$("#searchappend").hide();
	var no=$('#inn').val();
	var type=$("#reType").val(); //=="rental"? $("#selecttype").val()+"_rental": $("#selecttype").val()
	//alert(no);
	console.log(no);
	e.preventDefault();
	if($("#reType").val()!="rental"){
	$.ajax({
		type:"POST",
		url:"/search",
		cache: false, 
		data:{searchkey: no,searchType:type},
		success:function(data){
			//alert("called");
			if(data.length > 0)
				{
				search(data);
				}
			else{
				$('#tab2').hide();
				$("#tab").show();
				$('#search_results').empty().append("<tr><td></td><td></td><td style='text-align:center;color:red;'>No Records Found</td><td></td><td></td></tr>");
				 
				// $('#tab2').empty();
				// alert("No Record found");
			}
			
			console.log(data.length);
			
		}
	})
	}
	else{
		// for rental serch need to do it
		$.ajax({
			type:"POST",
			url:"/search",
			cache: false, 
			data:{searchkey: no,searchType:type},
			success:function(data){
				//alert("called");
				if(data.length > 0)
					{
					searchRental(data);
					}
				else{
					$('#tab').hide();
					$("#tab2").show();
					$('#search_results2').empty().append("<tr><td></td><td></td><td style='text-align:center;color:red;'>No Records Found</td><td></td><td></td></tr>");
					 
				}
				
				console.log(data.length);
				
			}
		})
	}
})

function search(data){
	//alert("ok");
	$('#tab').show();
	$('#tab2').hide();
	$('#search_results').empty();
	$.each(data, function (index, value) {
		var status;
		switch(value[7]){
		case 0: status="New Application";
		  break;
		case 1: status="Supervisor Verification";
		  break;
		case 2: status="Manager Approval";
		  break;
		case 3: status="Generate Invoice";
		  break;
		case 4: status="Invoiced";
		  break;
		case 5: status="Generate Certificate";
		  break;
		case 6: status="Issued";
		  break;
		}
		if(value[10]==1 && value[11]==0){
			status="Cancelled";
		}
		if(value[11]==1 && value[10]==1){
			status="Cancelled";
		}
		if(value[11]==1 && value[10]==0){
			status="Expired";
		}
       // console.log(value[1]);
        //var edit = '/renewInsurance/renewApplication/'+value[2];
        
        console.log(view);
        
        	var view='/application/view/'+value[0]+'/?search=search';
        	var edit = '/renewApplication/renewal/renewApplication/'+value[0];
        	var exchange='/renewApplication/exchange/renewApplication/'+value[0];
        	var transfer='/application/transfer/application/'+value[0];
        	var ownerChange='/application/changeOwner/'+value[0];
        	
        	var expiry_date = moment(new Date(value[9])).format('DD-MMM-YYYY');
        	//alert(expiry_date);
        if(value[7]==6 && value[8]==1){//&& value[12]=='inewapplication' && value[6]=='renewal'
        	//alert("inside inew");
        	$('#search_results').append("<tr><td>"+value[2]+"</td><td>"+value[1]+"</td><td>"+value[3]+
				"</td><td>"+value[5]+"</td><td>"+value[4]+"</td>" +"<td>"+value[6]+"</td>"+"<td>"+expiry_date+"</td>"+
				"<td>"+status+"</td>" +
				"<td><a href='"+exchange+"'><img id='logo' src='/images/exchange.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
				"<td><a href='"+transfer+"'><img id='logo' src='/images/transfer.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
				"<td><a href='"+ownerChange+"'><img id='logo' src='/images/owner.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +

				"<td><a href='"+edit+"'><img id='logo' src='/images/edit.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
				"<td><a href='"+view+"'><img id='logo' src='/images/view.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td></tr>"
				
				
						
				
					 
				);
        }
        
        else {
        	$('#search_results').append("<tr><td>"+value[2]+"</td><td>"+value[1]+"</td><td>"+value[3]+
    				"</td><td>"+value[5]+"</td><td>"+value[4]+"</td>" +"<td>"+value[6]+"</td>"+"<td>"+expiry_date+"</td>"+
    				"<td>"+status+"</td>"+
    				"<td><a href='#'><img id='logo' src='/images/exchange_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
    				"<td><a href='#'><img id='logo' src='/images/transfer_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>"+
    				"<td><a href='#'><img id='logo' src='/images/owner_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +

    				"<td><a href='#'><img id='logo' src='/images/disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
    				"<td><a href='"+view+"'><img id='logo' src='/images/view.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td></tr>"   					 
    					
    					);
          
        }
    });
	
	
	
	
}

function searchRental(data){
	$('#tab').hide();
	$('#tab2').show();
	$('#search_results2').empty();
	$.each(data, function (index, value) {
		var status;
		switch(value[7]){
		case 0: status="New Application";
		  break;
		case 1: status="Supervisor Verification";
		  break;
		case 2: status="Manager Approval";
		  break;
		case 3: status="Generate Invoice";
		  break;
		case 4: status="Invoiced";
		  break;
		case 5: status="Generate Certificate";
		  break;
		case 6: status="Issued";
		  break;
		}
		if(value[10]==1 && value[11]==0){
			status="Cancelled";
		}
		if(value[11]==1 && value[10]==1){
			status="Cancelled";
		}
		if(value[11]==1 && value[10]==0){
			status="Expired";
		}
		// console.log(value[1]);
        //var edit = '/renewInsurance/renewApplication/'+value[2];
        
        console.log(view);
        
        	var view='application/view/rental/'+value[0] // +'/?search=search';
        	var edit = '/renewApplication/renew/renewRentals/'+value[0];
        	var exchange='#' //'/renewApplication/exchange/renewApplication/'+value[0];
        	var transfer='/renewApplication/transfer/renewRentals/'+value[0];;
        	var ownerChange='#' //'/application/changeOwner/'+value[0];
        	
        	var expiry_date = moment(new Date(value[9])).format('DD-MMM-YYYY');
        	//alert(expiry_date);
        if(value[7]==6 && value[8]==1){//&& value[12]=='inewapplication' && value[6]=='renewal'
        	//alert("inside inew");
        	$('#search_results2').append("<tr><td>"+value[1]+"</td><td>"+value[3]+
				"</td><td>"+value[5]+"</td><td>"+value[4]+"</td>" +"<td>"+value[6]+"</td>"+"<td>"+expiry_date+"</td>"+
				"<td>"+status+"</td>" +
//				"<td><a href='"+exchange+"'><img id='logo' src='/images/exchange.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
				"<td><a href='"+transfer+"'><img id='logo' src='/images/transfer.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
//				"<td><a href='"+ownerChange+"'><img id='logo' src='/images/owner.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +

				"<td><a href='"+edit+"'><img id='logo' src='/images/edit.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
				"<td><a href='"+view+"'><img id='logo' src='/images/view.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td></tr>"
				
				
						
				
					 
				);
        }
        
        else {
        	$('#search_results2').append("<tr><td>"+value[1]+"</td><td>"+value[3]+
    				"</td><td>"+value[5]+"</td><td>"+value[4]+"</td>" +"<td>"+value[6]+"</td>"+"<td>"+expiry_date+"</td>"+
    				"<td>"+status+"</td>"+
//    				"<td><a href='#'><img id='logo' src='/images/exchange_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
    				"<td><a href='#'><img id='logo' src='/images/transfer_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>"+
//    				"<td><a href='#'><img id='logo' src='/images/owner_disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +

    				"<td><a href='#'><img id='logo' src='/images/disabled.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td>" +
    				"<td><a href='"+view+"'><img id='logo' src='/images/view.png' class='img-thumbnail' alt='abc' width='30' height='30'></a></td></tr>"   					 
    					
    					);
          
        }
    });
	
}


//------------------------------------------


$("#report_newIn").click(function(e){
	
	if (document.getElementById('r1').checked) {
		location.href = "/pdf/downloadExcel";
		e.preventDefault();
		}
	else if(document.getElementById('r2').checked){
		var	fromDate = $("#fromDate").val();
		var	toDate = $("#toDate").val();
		if(fromDate!=""&&toDate!=""){
		location.href = "/pdf/getMonthlyReport?fromDate="+fromDate+"&toDate="+toDate+"";
		e.preventDefault();
		}
		else{
			//$(".loader-image").hide();
			swal({
				  title: 'Please Select Date Range',
				  type: "info",
				  showCancelButton: false,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Ok",
				  cancelButtonText: "No, cancel!",
				  closeOnConfirm: false,
				  closeOnCancel: false
			})
		}
	}else{
		swal({
			  title: 'Please Select any option',
			  type: "info",
			  showCancelButton: false,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
		})
		
	}
		e.preventDefault();
		/*$("#fromDate").val("");
		$("#toDate").val("");*/
	})

	
	$("#toDate").prop('disabled', true);
	$("#fromDate").prop('disabled', true);
	 $("#r2").on("click", function () {
		 if($("#r2").is(":checked")){
			 $("#fromDate").prop('disabled', false);
			  $("#toDate").prop('disabled', false);
		    $("#fromDate").focus();
		}
	        });

	 $("#r1").on("click", function () {
		 if($("#r1").is(":checked")){
				$("#fromDate").val("");
				$("#toDate").val("");
			   $("#toDate").prop('disabled', true);
			   $("#fromDate").prop('disabled', true);
		 }

	        });
	 
	
////-----------------------------------------------------

	 
	 $("#report_new").click(function(e){
			//alert('haaai');
			if (document.getElementById('r12').checked) {
				
				location.href = "/pdf/downloadExcelWithoutInvoice";
				}
			else if(document.getElementById('r22').checked){
				var	fromDate = $("#fromDate2").val();
				var	toDate = $("#toDate2").val();
				if(fromDate!=""&&toDate!=""){
				location.href = "/pdf/getMonthlyReportWithotInvoice?fromDate="+fromDate+"&toDate="+toDate+"";
				}
				else{
					swal({
						  title: 'Please Select Date Range',
						  type: "info",
						  showCancelButton: false,
						  confirmButtonColor: "#DD6B55",
						  confirmButtonText: "Ok",
						  cancelButtonText: "No, cancel!",
						  closeOnConfirm: false,
						  closeOnCancel: false
					})
				}
			}
			else{
				swal({
					  title: 'Please Select any option',
					  type: "info",
					  showCancelButton: false,
					  confirmButtonColor: "#DD6B55",
					  confirmButtonText: "Ok",
					  cancelButtonText: "No, cancel!",
					  closeOnConfirm: false,
					  closeOnCancel: false
				})
				
			}
				e.preventDefault();
				/*$("#fromDate2").val("");
				$("#toDate2").val("");*/
			})
			
			$("#toDate2").prop('disabled', true);
			$("#fromDate2").prop('disabled', true);
			 $("#r22").on("click", function () {
				 if($("#r22").is(":checked")){
					 $("#fromDate2").prop('disabled', false);
					  $("#toDate2").prop('disabled', false);
				    $("#fromDate2").focus();
				}
			        });

			 $("#r12").on("click", function () {

				 if($("#r12").is(":checked")){
						$("#fromDate2").val("");
						$("#toDate2").val("");
					   $("#toDate2").prop('disabled', true);
					   $("#fromDate2").prop('disabled', true);
				 }

			        });
			 
			 
			 $("#report_expired").click(function(e){
					//alert('haaai');
					if (document.getElementById('re1').checked) {
						
						location.href = "/pdf/getexpiredreport";
						}
					else if(document.getElementById('re2').checked){
						var	fromDate = $("#fromDate3").val();
						var	toDate = $("#toDate3").val();
						if(fromDate!=""&&toDate!=""){
						location.href = "/pdf/getexpiredreport?fromDate="+fromDate+"&toDate="+toDate+"";
						}
						else{
							swal({
								  title: 'Please Select Date Range',
								  type: "info",
								  showCancelButton: false,
								  confirmButtonColor: "#DD6B55",
								  confirmButtonText: "Ok",
								  cancelButtonText: "No, cancel!",
								  closeOnConfirm: false,
								  closeOnCancel: false
							})
						}
					}else{
						swal({
							  title: 'Please Select any option',
							  type: "info",
							  showCancelButton: false,
							  confirmButtonColor: "#DD6B55",
							  confirmButtonText: "Ok",
							  cancelButtonText: "No, cancel!",
							  closeOnConfirm: false,
							  closeOnCancel: false
						})
						
					}
						e.preventDefault();
						/*$("#fromDate2").val("");
						$("#toDate2").val("");*/
					})
					
					$("#toDate3").prop('disabled', true);
			$("#fromDate3").prop('disabled', true);
			 $("#re2").on("click", function () {
				 if($("#re2").is(":checked")){
					 $("#fromDate3").prop('disabled', false);
					  $("#toDate3").prop('disabled', false);
				    $("#fromDate3").focus();
				}
			        });

			 $("#re1").on("click", function () {

				 if($("#re1").is(":checked")){
						$("#fromDate3").val("");
						$("#toDate3").val("");
					   $("#toDate3").prop('disabled', true);
					   $("#fromDate3").prop('disabled', true);
				 }

			        });
	 	 
	 	 //--------------------------------
	 
  //});

/*for ( var i = 0, len = data.length; i < len; ++i) {
	console.log(data[i]);
	 var user = data[i];
	 console.log("iid:"+user.rid);
}*/


$(".plateNumber").on('change', function(e){
	var plateNumber = $(this).val();
	//alert(plateNumber);
	$.ajax({
        type: 'POST',
        url: '/application/check/plateNumberExist',
        data: {plateNumber:plateNumber},
        dataType: 'json',
        success: function (data) {
        	console.log("Success Function");
        	console.log(data);
        	if(parseInt(data.size) > 0){
        		$(".loader-image").hide();
				swal({
					  title: data.message,
					  type: "info",
					  showCancelButton: false,
					  confirmButtonColor: "#DD6B55",
					  confirmButtonText: "Ok",
					  cancelButtonText: "No, cancel!",
					  closeOnConfirm: false,
					  closeOnCancel: false
				})
				
				$(".plateNumber").val("");
        	}else{
        		$(".loader-image").hide();
        		//$("#newapplication").unbind('submit').submit();
				//$("#newapplication").submit();
        	}
        },
	});
	
})

function validateEmail(email) {
  var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
  return re.test(email);
}

$("#edituser").click(function(event){
	event.preventDefault();
			console.log("Validating Form");
			var firstname=$('#firstname').val();
			var lastname=$('#lastname').val();
			var email=$('#email').val();
			var role=$('#role').val();
			var designation=$('#designation').val();
			
			
			 if(firstname!="" && lastname!="" && email!="" && designation!="" && role!="no" && validateEmail(email)){
				$(".edituser").unbind('submit').submit();
				$(".edituser").submit();
			}
			 else{
			if(firstname==""){
				$("#first").show();
			}
			else{
				$("#first").hide();

				
			}
			if(lastname==""){
				$("#last").show();
	
			}
			else{
				$("#last").hide();

				
			}
			if(email==""){
				$("#emailerr").show();

			}
			else{
				$("#emailerr").hide();
			}
			if (!validateEmail(email)){
				 document.getElementById('emailerr').innerHTML = '* enter a valid mail !';	
				 $("#emailerr").show();
			}
			else{
				$("#emailerr").hide();
			}
			if(role=="no"){
				$("#roleerr").show();

			}
			else{
				$("#roleerr").hide();

				
			}
			if(designation==""){
				$("#desigerr").show();

			}
			else{
				$("#desigerr").hide();

				
			}
			 }
			/*
			*/
			/*var[] valid=[firstname,lastname,email,designation];
			for(var i=0 i>valid.length;i++){
				console.log(valid[i]);
			}*/
			//if(firstname=="" || lastname=="" || email=="" || designation==""){
				//$(".validation-message").append("Please fill this field");
				//alert ("Please fill the fields");
		//	}
			///}
		
		
})


/*$(function() {
  // Initialize form validation on the registration form.
  // It has the name attribute "registration"
  $("form[name='edituser']").validate({
    // Specify validation rules
    rules: {
      // The key name on the left side is the name attribute
      // of an input field. Validation rules are defined
      // on the right side
      firstname: "required",
      lastname: "required",
      email: {
        required: true,
        // Specify that email should be validated
        // by the built-in "email" rule
        email: true
      },
      password: {
        required: true,
        minlength: 5
      }
    },
    // Specify validation error messages
    messages: {
      firstname: "Please enter your firstname",
      lastname: "Please enter your lastname",
      password: {
        required: "Please provide a password",
        minlength: "Your password must be at least 5 characters long"
      },
      email: "Please enter a valid email address"
    },
    // Make sure the form is submitted to the destination defined
    // in the "action" attribute of the form when valid
    submitHandler: function(form) {
      form.submit();
    }
  });
});*/
$("#editInvoiceSubmit").click(function(e){
	//e.preventDefault();
	var inn=$("#status").val();
	var r2=$("#receiptNum").val();
	//var r2=document.getElementById('receiptNum').value();
	
	
	//alert(inn);
	//var r3=document.getElementById('r3').checked;
	
	if(inn=='0' && r2!="")
		{
		 e.preventDefault();
		 swal({
			  title: "Unpaid Status Cannot have a Reciept Number",
			  type: "warning",
			  showCancelButton: false,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok"
			});
		}
	
});

var miscSuccess=$("#settings_update_success").text().length;
if(miscSuccess>5){
	swal({
		type:"success",
		title:"Settings Successfully Updated"
	},
	function(isConfirm) {
		
		  if (isConfirm) {
			  $("#settings_update_success").remove();
	//window.location.href = "/application/list/applications";
	
		  }
	}
	
	);
}



$(".TotalAmount").val("0.0");


//Custom Invoice Generation********//

var max_fields      = 10;
var x = 0;
var temp= [99,9,8,7,6,5,4,3,2,1];
$(".addcustomfee").click(function(e){
	$("#hint").show();
	e.preventDefault();

	 
	  if(x < max_fields){
		  x++; //text box increment            
          var idx=temp.pop();
          if(idx==99){
          	idx=10;
          }
      
          var indx = x-1;
          var inputField1 ='<div class="form-group customfield" id="custom_field_'+idx+'">'+  
		    '<label class="col-sm-4 col-xs-12" for="Fee Name" id="xid"> Fee Name '+ idx +' <span class="required"> *</span></label>'+  
		    '<div class="col-sm-5 col-xs-10">'+
		    '<div class="col-sm-9 col-xs-9 nation_name">'+
		    	'<input type="text" placeholder="Fee Name" id="customdesc_'+idx+'" class="customdescription form-control" required/ >'+
		    '</div>'+
		    '<div class="col-sm-3 col-xs-3 nation_code">'+
		    	'<input  id="custfee_'+idx+'" name="fees" value="0" type="number" min="0" class="form-control custom_fee_input" >'+
		    '</div>'+

		    '</div>'+
		    '<div class="col-sm-1 col-xs-1 nation_code" >'+
		    		'<select  id="quantity_'+idx+'" class="form-control cust_quantity"  >'
		    		+'<option value="1">1</option>'
		    		+'<option value="2">2</option>'
		    		+'<option value="3">3</option>'
		    		+'<option value="4">4</option>'
		    		+'<option value="5">5</option>'
		    		+'<option value="6">6</option>'
		    		+'<option value="7">7</option>'
		    		+'<option value="8">8</option>'
		    		+'<option value="9">9</option>'
		    		+'<option value="10">10</option>'
		    		+'</select>'+
	       '</div>'+ '<input type="hidden" value="0" id="subtotal_'+idx+'"class="sub_total" style="width: 10%;"/>'+   
		    '<div class="col-sm-1 col-xs-1" id="remove_div_'+idx+'">'+
	             '<a class="remove_item" href="#" id="'+idx+'">'+ 
        			 '<img id="'+idx+'" src="/images/remove.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
	       		   '</a>'+
	       '</div>'+    
		  '</div>';

	   
	   $("#appendFeesFields").append(inputField1);
	    var main = document.getElementById( 'appendFeesFields' );
        [].map.call( main.children, Object ).sort( function ( a, b ) {
        	//console.log("qwerf");
            return +a.id.match( /\d+/ ) - +b.id.match( /\d+/ );
        }).forEach( function ( elem ) {
            main.appendChild( elem );
        });
	  }
});
$("#appendFeesFields").on("click",".remove_item", function(e){ //user click on remove text
	e.preventDefault();
	
    var id_value =$(this).attr('id'); 
  
    console.log(id_value);
    var removefee = $("#subtotal_"+id_value).val();
    
    if(id_value==10){
    	$("#custom_field_"+id_value).remove();
     
    	id_value=99;
    }
    
    
    temp.push(id_value);
    temp.sort();
    temp.reverse();

    var totall= $('#total_fees').val();
    $('#total_fees').val(parseInt(totall)-parseInt(removefee));
    
    $("#custom_field_"+id_value).remove();
    $(this).parent('div').remove(); x--;
    if(x==0){
		$("#hint").hide();
	}
  
});
$(document).on('change','.custom_fee_input',function(event){
	
	event.preventDefault();
	var total =0;
	var fee = $(this).val();   
    var id = $(this).attr('id');
    
   
    var res = id.split('_')[1];

    $("#subtotal_"+res).val($(this).val()*$("#quantity_"+res).val());
    
    
    $('.sub_total').each(function(){
        var value = $(this).val();
        total =  parseInt(total) + parseInt(value);
      
    });
    totalAmount = total;
    $('#total_fees').val(totalAmount);
    
    
});

$(document).on('change','.cust_quantity',function(e){
	
	var id=$(this).attr('id').split('_')[1];
	var feee=$("#custfee_"+id).val();
	var total=0;
	$("#subtotal_"+id).val($(this).val()*feee);
	  $('.sub_total').each(function(){
	        var value = $(this).val();
	        total =  parseInt(total) + parseInt(value);
	       
	    });
	   $('#total_fees').val(total);
});

$("#cust_invoice,#submit_custom").click(function(e){
	e.preventDefault();
		
	$(".err").empty();
	$(".customdescription").css("border",'');
	
	var URL= "/invoice/generate/custominvoice";
	var owner=$("#cust_name").val();
	var gender=$("#gender").val();
	var address=$("#address").val();
	var blood=$("#blood").val();
	var invoiceletter="";
	var invoicenum="";
	var phone=$("#quantity").val();
	var total_fees=$("#total_fees").val();
	var custompayment=[];
	var error=0;
	
	if(owner==''){
		$("#ownn").append("Please fill this field");
		error=1;
	}
	if(gender==''){
		$("#gendd").append("Please select an option");
		error=1;
	}
	if(address==''){
		$("#addr").append("Please fill this field");
		error=1;
	}
	if(blood==''){
	$("#blode").append("Please select an option");
	error=1;
	}
	
	if(phone==''){
		$("#phnn").append("Please fill this field");
		error=1;
	}
	if(x==0){
		error=1;
	swal("Please add a Fees");	
	}
	$(".customdescription").each(function(j){
		if($(this).val()==''){
			$(this).css('border',"1px solid red");
			error=1;
		}
		
	});
	if(error==0){
	if($(this).attr('id')=='submit_custom'){
		invoiceletter=$(".invoice_template_append").html();
		invoicenum = $("#invno").html();
		URL="/invoice/save/custominvoice?invoicenum="+invoicenum;
	}
	
	$(".customfield").each(function(i){
		var single={};
		single['description']=$(this).find(".customdescription").val();
		single['fees']=$(this).find(".custom_fee_input").val();
		single['quantity']=$(this).find(".cust_quantity").val();
		single['subtotal']=$(this).find(".sub_total").val();

		custompayment.push(single);

});
	
    var ownerDetails={'name':owner,'phoneNumber':phone,'gender':gender,'address':address,'bloodGroup':blood};

	var data=JSON.stringify({totalAmount:total_fees,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,'customPaymentInfo':custompayment});  
	//console.log(data);
	$.ajax({
		type: "post",					
		url: URL,					
		cache: false, 
        contentType: 'application/json',
    	data:data,  
		success: function( data ) {  
			if(data.status=="1"){
				swal(data.message)
				window.location.href = '/application/invoice/list';
				
			}
			else if(data.status=="0"){
				swal(data.message),
				$("#customInvoice").modal("hide");
			}
			else{
			$(".invoice_template_append").html(data["invoice_table"]);
			$("#customInvoice").modal("show");  
			}
		}
	});
	}
});
    
});		  
