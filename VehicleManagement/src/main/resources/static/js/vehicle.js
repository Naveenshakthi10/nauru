  var x1 = 0;
jQuery("document").ready(function($){

	$("#editplate").click(function(e){
		$(".platenoo").prop('readonly',false);
	});
	
	$("#editregfee").click(function(e){
		$("#registration_fees").prop('readonly',false);
	});
	
	$("#editinsfee").click(function(e){
		$("#insurance_fees").prop('readonly',false);
	});
	
	$('#valid_date').datepicker({ defaultDate: new Date(),
//        minViewMode: 'years',
	       autoclose: true,
	       format: 'dd-M-yyyy',
	      startdate:new Date(), });
	
	$('#regDateee').datepicker({ 
		defaultDate: new Date(),
//        minViewMode: 'years',
       autoclose: true,
       format: 'dd-M-yyyy',
      startdate:new Date(),
	});
	
	$("#editdate").click(function(e){
		$("#datevalid").prop('readonly',false);
		$('#datevalid').datepicker({
			defaultDate: new Date(),
//	        minViewMode: 'years',
	       autoclose: true,
	       format: 'dd-M-yyyy',
	      startdate:new Date(),
	        //endDate: "+0d",
	  
	    }); 
//		 $( "#datevalid").datepicker({ 
//			 defaultDate: new Date(year)
//		 });
	})
	
	/*  comment before add remark poppop --jeen
	$(".cancellapp").click(function(e){
		//e.preventDefault();
		
		
		var apppid=$(this).attr('id');
		var plateno=$(this).attr('plateno');
		
		
		
		if($(this).attr('type')=='transfer'){
			plateno=$(this).attr('prevplate');
			
		}
		
		swal({
			  title: "Are you sure?",
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "red",
			  confirmButtonText: "Yes",
			  cancelButtonText: "No",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm) {
			  if (isConfirm) {
				  $.ajax({
						type : "get",
						url  : "/application/setinactive",
						cache : false,
						async : false,
						data  :{appid:apppid,plateno:plateno},
						success:function(data){
						
								 swal({
									 title:	data.message,
									// text:	data.message, 
									 type:	data.status ,
									 closeOnConfirm: false
										},
								 function(isConfirm){
									if(isConfirm){
									//	window.location.href="/application/list/applications";
										location.reload();
									} 
								 });
						
						}
					})
				  
			   
			  } else {
			    swal("Application is Active","", "success");
			  }
			});
		
		
});
	
	*/
	$("#closeItReister").click(function(e){
		$("#closeListRegister").hide();
//		document.getElementById('closeInvoice').style.display='block'
		location.reload();
	});
	
	$(".registerCancel,.cancellapp").click(function(e){
		//e.preventDefault();
		
		$(".errorlabel").empty();
		var error=0;
		
		if($(this).attr('id')=="registerCancel"){
			var apppid=$(this).attr('appId');
			var plateno=$(this).attr('plateno');
			
			 $("#cancelId").val(apppid);
			 $("#platenumber").val(plateno);
			 $("#closeListRegister").show();
		}
		else{
			var cancelIdGet=$("#cancelId").val();
			var platenumber=$("#platenumber").val();
		var registerRemoveRemark=$("#registerRemoveRemark").val();
		if(registerRemoveRemark=='')
			{
			$("#registerRemoveRemarkError").append("Please fill this field");
			error=1;
			}
		if(error==0)
			{
			var apppid=$(this).attr('id');
			var plateno=$(this).attr('plateno');
			
			if($(this).attr('type')=='transfer'){
				plateno=$(this).attr('prevplate');
			}
			swal({
				  title: "Are you sure?",
				  type: "warning",
				  showCancelButton: true,
				  confirmButtonColor: "red",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm) {
				  if (isConfirm) {
					  $.ajax({
							type : "get",
							url  : "/application/setinactive",
							cache : false,
							async : false,
							data  :{registerRemoveRemark:registerRemoveRemark,appid:cancelIdGet,plateno:platenumber},
							success:function(data){
							
									 swal({
										 title:	data.message,
										// text:	data.message, 
										 type:	data.status ,
										 closeOnConfirm: false
											},
									 function(isConfirm){
										if(isConfirm){
										//	window.location.href="/application/list/applications";
											location.reload();
										} 
									 });
							}
						})
				   
				  } else {
				    swal("Application is Active","", "success");
				  }
				});
			}
	}
});
	
	
	 $('[data-toggle="tooltip"]').tooltip();  
	/*for renewal of old applications*/
	$(".regerror").hide();
	$(".regwithengine").hide();
	$(".regwithframe").hide();
	$(".regwithchasis").hide();
	$(".regwithvin").hide();
	$("#chasisrenew").hide();
	$("#engNorenew").hide();
	$("#fameNorenew").hide();
	$("#vinrenew").hide();
	if( $(".engineNumber").val()=='' && $(".vinNumber").val()==''&& $(".chasisNumber").val()=='' && $(".frameNumber").val()==''){
		$("#Registerrenew").val("select");
	}else{
	 if($(".engineNumber").val()!='' && $(".vinNumber").val()==''&& $(".chasisNumber").val()=='' && $(".frameNumber").val()==''){
		$("#engNorenew").show();
		$("#Registerrenew").val("engineNumber");
	}
	 else if($(".chasisNumber").val()!='' && $(".vinNumber").val()==''&& $(".engineNumber").val()=='' && $(".frameNumber").val()==''){
		$("#chasisrenew").show();
		$("#Registerrenew").val("chasisNumber");
	}
	 else if($(".vinNumber").val()!='' && $(".chasisNumber").val()=='' && $(".engineNumber").val()=='' && $(".frameNumber").val()==''){
		$("#vinrenew").show();
		$("#Registerrenew").val("vinNumber");
	}
	 else if($(".frameNumber").val()!='' && $(".chasisNumber").val()=='' && $(".engineNumber").val()=='' && $(".vinNumber").val()==''){
			$("#fameNorenew").show();
			$("#Registerrenew").val("frameNumber");
		}
	 else{
		 $("#Registerrenew").val("select");
		 if($(".engineNumber").val()!=''){
			 $("#engNorenew").show();
		 }
		 if($(".chasisNumber").val()!=''){
			 $("#chasisrenew").show();
		 }
		 if($(".vinNumber").val()!=''){
			 $("#vinrenew").show();
		 }
		 if($(".frameNumber").val()!=''){
			 $("#fameNorenew").show();
		 }
	 }
	}
	$("#Registerrenew").change(function(event){
		event.preventDefault();
		var RegValue = $("#Registerrenew").val();
		var vin="vinNumber";
		var chasis="chasisNumber";
		var engNo="engineNumber";
		var frameNo="frameNumber";
		console.log("RegValue Value is :"+RegValue);
		if(RegValue==vin){
			$("#vinrenew").show();
			$("#chasisrenew").hide();
			//$(".chasisNumber").val("");
			$("#engNorenew").hide();
			$("#fameNorenew").hide();
			//$(".engineNumber").val("");
			
		}else if(RegValue==chasis){
			$("#chasisrenew").show();
			$("#vinrenew").hide();
			//$(".vinNumber").val("");
			$("#engNorenew").hide();
			$("#fameNorenew").hide();
			//$(".engineNumber").val("");
			
		}
		else if(RegValue==engNo){
			$("#engNorenew").show();
			$("#vinrenew").hide();
			//$(".vinNumber").val("");
			$("#chasisrenew").hide();
			$("#fameNorenew").hide();
			//$(".chasisNumber").val("");
		}
		else if(RegValue==frameNo){
			$("#fameNorenew").show();
			$("#engNorenew").hide();
			$("#vinrenew").hide();
			//$(".vinNumber").val("");
			$("#chasisrenew").hide();
			
			//$(".chasisNumber").val("");
		}
		else if(RegValue=="select"){
			$("#engNorenew").hide();
			//$(".vinNumber").val("");
			$("#vinrenew").hide();
			//$(".chasisNumber").val("");
			$("#chasisrenew").hide();
			$("#fameNorenew").hide();
			//$(".engineNumber").val("");
		}
		

	})
	//if($("#type").val()=="" || $("#classification").val()=="" || $("#itype").val()=="" ||
	//	$("#iclassification").val()=="" || $("#fuel").val()=="" || $("#gender").val()=="" ){
		$(".renewfield").prop('disabled',false); 
	//}else{
	//	  $(".renewfield").prop('disabled',true);
	//}
	
	  $("#renewsubmit").click(function(e){
		  $(".regerror").hide();
			$(".regwith").hide();
		  $(".er1").empty();
		
	
		  var typee=$("#type").val();
		  var classi=$("#classification").val();
		  var itypee=$("#itype").val();
		  var iclassi=$("#iclassification").val();
		  var fuel=$("#fuel").val();
		  var purpose=$("#purpose").val();
		  var gender=$("#gender").val();
		  var owwname=$("#owwname").val();
		  var pno=$("#phno").val();
		  var addres=$("#addres").val();
		  var date=$(".yom").val();
		  var vmake=$("#vmake").val();
		  var vmodel=$("#vmodel").val();
		  var vbody=$("#bodyType").val();
		  var vremark=$("#vremark").val();
		  var startdate=$(".currentDate").val();
		  var enddate=$("#datevalid").val();
		  var error=0;
		  
		  var inputVal = new Array(typee, classi, itypee, iclassi, fuel,purpose,gender,owwname,pno,addres,date,vmake,vmodel,vbody,vremark,startdate,enddate);
		  var inputMessage = new Array("Please select any option", "Please fill this field");
		  if(inputVal[0] == ""){
			  e.preventDefault();
			  error=1;
			  $("#typeelabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[1] == ""){
			  e.preventDefault();
			  error=1;
			  $("#classilabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[2] == ""){
			  e.preventDefault();
			  error=1;
			  $("#itypelabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[3] == ""){
			  e.preventDefault();
			  error=1;
			  $("#iclassilabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[4] == ""){
			  e.preventDefault();
			  error=1;
			  $("#fuellabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[5] == ""){
			  e.preventDefault();
			  error=1;
			  $("#purposelabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[6] == "no"){
			  e.preventDefault();
			  error=1;
			  $("#genderlabel").after('<span class="er1">' + inputMessage[0] + '</span>');
		  }
		  if(inputVal[7] == ""){
			  e.preventDefault();
			  error=1;
			  $("#onamelabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[8] == ""){
			  e.preventDefault();
			  $("#phnlabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[9] == ""){
			  e.preventDefault();
			  error=1;
			  $("#adrrlabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[10] == ""){
			  e.preventDefault();
			  error=1;
			  $("#datelabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[11] == ""){
			  e.preventDefault();
			  error=1;
			  $("#vmakellabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[12] == ""){
			  e.preventDefault();
			  error=1;
			  $("#vmodellabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[13] == ""){
			  e.preventDefault();
			  error=1;
			  $("#vbody2label").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[14] == ""){
			  e.preventDefault();
			  error=1;
			  $("#vremarklabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[15] == ""){
			  e.preventDefault();
			  error=1;
			  $("#startdatelabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  if(inputVal[16] == ""){
			  e.preventDefault();
			  error=1;
			  $("#validlabel").after('<span class="er1">' + inputMessage[1] + '</span>');
		  }
		  
		  if($("#Registerrenew").val()=='select' ){
			  e.preventDefault();
			  error=1;
			  $(".regerror").show();
			  
		  }
		  
		  if($("#Registerrenew").val()!='select' ){
			  $(".regerror").hide();
			  if($("#Registerrenew").val()=='vinNumber'){
				  if($(".vinNumber").val()==''){
					  e.preventDefault();
					  error=1;
					  $(".regwithvin").show();
				  }
				  if(error==0){
				  $(".chasisNumber").val("");
				  $(".engineNumber").val("");
				  $(".frameNumber").val('');
				  }
				  		  
			  }
	         if($("#Registerrenew").val()=='chasisNumber'){
	        	 if($(".chasisNumber").val()==''){
	        		  e.preventDefault();
	        		  error=1;
					  $(".regwithchasis").show();
				  }
	        	 if(error==0){
	        	  $(".engineNumber").val("");
	      		  $(".vinNumber").val("");
	      		  $(".frameNumber").val('');
	      		  
	        	 }
				  
			  }
	         if($("#Registerrenew").val()=='engineNumber'){
	        	 if($(".engineNumber").val()==''){
	        		  e.preventDefault();
	        		  error=1;
					  $(".regwithengine").show();
				  }
	        	 if(error==0){
	        	 $(".chasisNumber").val("");
	        	 $(".vinNumber").val("");
	        	 $(".frameNumber").val('');
	        	 }
		  
	           }
	         
	         if($("#Registerrenew").val()=='frameNumber'){
	        	 if($(".frameNumber").val()==''){
	        		  e.preventDefault();
	        		  error=1;
					  $(".regwithframe").show();
				  }
	        	 if(error==0){
	        	 $(".chasisNumber").val("");
	        	 $(".vinNumber").val("");
	        	 $(".engineNumber").val('');
	        	 }
		  
	           }
			/*  if($(".vinNumber").val()=='' && $(".chasisNumber").val()==''&& $(".engineNumber").val()=='')
			  {
				  e.preventDefault();
			  $(".regwith").show();
			  }*/
		  }
		  
		  if(error==0){
			  e.preventDefault();
			    var vinNumber = $(".vinNumber").val();
				var chasisNumber = $(".chasisNumber").val();
				var engineNumber = $(".engineNumber").val();
				var frameNumber=$(".frameNumber").val();
				var plateNumber=$(".platenoo").val();
				var prevNumber=$("#prevplate").val();
				if($("#typeid").val()=="transfer"){
		
		        plateNumber=prevNumber;
	                 }
				//var error2=0;
				
				$.ajax({
		            type: 'POST',
		            url: '/renewApplication/check/isvehicleexists',
		            data: {vinNumber:vinNumber,chasisNumber:chasisNumber,engineNumber:engineNumber,plateNumber:plateNumber,frameNumber:frameNumber},
		            dataType: 'json',
		            success: function (data) {
		            	console.log("Success Function");
		            	console.log(data);
		            	if(parseInt(data.size) > 0){
		            		//error2=1;
		            	//	$(".loader-image").hide();
		            		swal({
								title:data.message,
							    type: "info",
							    confirmButtonClass: "btn-danger",
							    closeOnConfirm: false
							}
							    
							);
							
		            	}
		            	else{
		            		$(".renewfield").prop('disabled',false); 
		            		$("#renewform").submit();
		            	}
		            }
		    });			  
		  }
		  
		
		  
	  })
  //	  *****end******
	  
	  
	  
	$(".loader-image").hide();
	
	$('#newapplication').submit(function( e ){
		e.preventDefault();
		$(".loader-image").show();
		var vinNumber = $(".vinNumber").val();
		var chasisNumber = $(".chasisNumber").val();
		var engineNumber = $(".engineNumber").val();
		var frameNumber=$(".frameNumber").val();
		
		$.ajax({
            type: 'POST',
            url: '/application/check/isvehicleexists',
            data: {vinNumber:vinNumber,chasisNumber:chasisNumber,engineNumber:engineNumber,frameNumber:frameNumber},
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
            	}else{
            		$(".loader-image").hide();
            		$("#newapplication").unbind('submit').submit();
					//$("#newapplication").submit();
            	}
            },
            complete: function (data) {
                    // Schedule the next
            	console.log
            	console.log("On Complete Function");
            	console.log(data.responseText.size);
                    //setTimeout(doAjax, interval);
            }
    });
		
		/*$.ajax({
			type : "post",
			url  : "/application/check/isvehicleexists",
			cache : false,
			data  :{vinNumber:vinNumber,chasisNumber:chasisNumber,engineNumber:engineNumber},
			success:function( data ){
				console.log(data);
				if(parseInt(data.size) > 0){
					
					
				}else{
					
				}
			}
		})*/
	})
	
	
	$("#submit_register").click(function(event){
		event.preventDefault();
		var policynum=$("#policyNumber").val()
		
		var type = "registration";
		var certificate = $("#registrationTemplate").html();
		
		var id = $("#app_id").val();
		var appid = $("#app_id").val();
		$.ajax({
			type: "post",					
			url: "/application/check/alreadygenerated",					
			cache: false,    					
			data:{appid:appid},          
			success: function( data ) {
				console.log("Status=="+data.status);
				if(parseInt(data.status)==1){
					swal({
						title:data.message,
					    type: "info",
					    confirmButtonClass: "btn-danger",
					    closeOnConfirm: false
					},
					    function(isConfirm) {
							
							  if (isConfirm) {
								  
						window.location.href = "/application/list/applications";
						
						
							  }
						}
					);
					

				}
				else if(parseInt(data.status)==2){
					var call = saveCertificates(type,certificate,id);
					if(call.status == "success"){
						$("#myModal").modal("hide");
						showInsuranceCertificate();
						$("#InsuranceCertificate").modal("show");
					}
				}
				else{
					$.ajax({
						type: "post",					
						url: "/application/check/policynumExists",					
						cache: false,    					
						data:{policynum:policynum},          
						success: function( data ) {
							if(parseInt(data.size) > 0){
							
								swal({
									  title: data.message,
									  type: "info",
									  showCancelButton: false,
									  confirmButtonColor: "#DD6B55",
									  confirmButtonText: "Ok",
									  cancelButtonText: "No, cancel!",
									  closeOnConfirm: false,
									  closeOnCancel: false
								},
								 function(isConfirm) {
									
									  if (isConfirm) {
										  location.reload();										  }
								}
								)
									 
						
								
							}
							else{
		var call = saveCertificates(type,certificate,id);
		if(call.status == "success"){
			$("#myModal").modal("hide");
			showInsuranceCertificate();
			$("#InsuranceCertificate").modal("show");
			$("#InsuranceCertificate2").modal("show");
			
		}
				}
			}
		})
				}
			}
	});
		});
//	----------------------------------Above--------------------------------------
	$("#submit_insurance").click(function(event){
		event.preventDefault();
		var policynum=$("#policyNumber").val()
		var appid=$("#app_id").val()
		console.log("uihihhhh"+appid);
		/*var data1=CheckGenerated(app_id);
		console.log("data is "+parseInt(data1.status));
		if(parseInt(data1.status==1)){
		}
		else{*/
			$.ajax({
				type: "post",					
				url: "/application/check/alreadygenerated",					
				cache: false,    					
				data:{appid:appid},          
				success: function( data ) {
					if(parseInt(data.status)==1){
						swal({
							title:data.message,
							 confirmButtonClass: "btn-danger",
							    closeOnConfirm: false
							},
							    function(isConfirm) {
									
									  if (isConfirm) {
										  
								window.location.href = "/application/list/applications";
									  }
								}
							);
							

						}
					else if(parseInt(data.status)==2){
						var type = "insurance";
						var certificate = $("#insuranceTemplate").html();
						var id = $("#app_id").val();
						var call = saveCertificates(type,certificate,id);
						if(call.status == "success"){
							$("#certificateId").val(call.certificate_id);
							
							$("form").submit();
							
						}
					}
					else{
						
						$.ajax({
							type: "post",					
							url: "/application/check/policynumExists",					
							cache: false,    					
							data:{policynum:policynum},          
							success: function( data ) {
								if(parseInt(data.size) > 0){
								
									swal({
										  title: data.message,
										  type: "info",
										  showCancelButton: false,
										  confirmButtonColor: "#DD6B55",
										  confirmButtonText: "Ok",
										  cancelButtonText: "No, cancel!",
										  closeOnConfirm: false,
										  closeOnCancel: false
									},
									 function(isConfirm) {
										
										  if (isConfirm) {
											  location.reload();										  }
									}
									)
									
										 
							
									
								}
								else{
									var type = "insurance";
									var certificate = $("#insuranceTemplate").html();
									console.log("certficate log--"+certificate);
									var id = $("#app_id").val();
									var call = saveCertificates(type,certificate,id);
									if(call.status == "success"){
										  $("#certificateId").val(call.certificate_id);
										  $("form").submit();
										//+++++++++++++++NK++++++++++++++//
										/*$.ajax({
											type: "GET",
											url: "/send/msg",
											data:{appid:appid},  
											success: function(data) {
												// handle the response from the server
												console.log("Message sent successfully");
												$("form").submit(); // submit the form after sending the message
											}
										});*/
									}
								}
							}
						});
					}
					
					//response=data;			
				}
				
			});
		
		
		
		
	});
	
	
	
	function CheckGenerated(appid){
		console.log("checking application...")
		var response="";

		$.ajax({
			type: "post",					
			url: "/check/alreadygenerated",					
			cache: false,    					
			data:{appid:appid},          
			success: function( data ) {
				response=data;			
			}
			
		});
		return response;
	}


	
	$('.yom').datepicker({
		defaultDate: new Date(year),
        minViewMode: 'years',
        autoclose: true,
        format: 'yyyy',
        endDate: "+0d",
    });  
	
// Default 
	var totalAmount = 0;
	
	var result = prepareotherFeeSelect();
	console.log(result);
//*************************************/
//**	Date Picker Module         ****/
//*************************************/
$('.currentDate').datepicker({ format: 'dd-M-yyyy', showOn: 'none' });
$('#cDate').datepicker('setDate', new Date());

$('#cDate').datepicker('remove');





//$( "#cDate" ).datepicker( "option", "disabled", true );

/****************Valid up to date *****************/

$( ".futureDate" ).datepicker({
	autoclose: true,
    //minDate: new Date(),
    format: 'dd-M-yyyy',
    clickInput:false,
    changeYear: false,
    autoclose: true
});

console.log($('.currentDate').val());
var d = new Date();
var year = d.getFullYear();
var month = d.getMonth();
var day = d.getDate();
var c = new Date(year + 1, month, day)
c.setDate(c.getDate())
console.log("value of c:"+c);

//$( "#endDate" ).datepicker({
//	   format: 'dd-M-yyyy',
//	   autoclose: true
//})
//$('#endDate').datepicker('setDate', c);
//
//$('#endDate').datepicker()
//.on('changeDate', function(ev){                 
//    $('.datepicker').hide();
//});
//
//$('#endDate').datepicker('remove');
/*;
$('.futureDate').datepicker('setDate', c);
//$('.futureDate').removeAttr('id');
$('#endDate').datepicker().on('changeDate', function(){
    $(this).blur();
  }); 
*/


/********Year picker********/
/*$(".yearPicker").datepicker({
		//changeMonth: false,
		changeYear: true,
		yearRange: "-100:+10",
		//dateFormat: 'yy'
	
            //minViewMode: 'years',
            autoclose: true,
             format: 'yyyy'
		
	});*/

/*var y =new Date();
var year = y.getFullYear();
console.log("year:"+year);*/

/************YEAR OF MANUFACTURE************/

for (i = new Date().getFullYear(); i > 1990; i--)
{
    $('#mYear').append($('<option />').val(i).html(i));
}
 
/*for (i = new Date().getFullYear(); i > 1900; i--)
{
 if(userselection == i){
 $('#mYear').append($('<option />').val(i).attr("selected","selected").html(i));
 } else {    
 $('#mYear').append($('<option />').val(i).html(i));
 }
}*/

/***********YEAR OF MANUFACTURE end*************/
  

//****************************************/
//*****  Registration Classification *****/
//****************************************/
/*$.ajax({
	type : "get",
	url  : "/utilities/get/vehicle/classification/all",
	cache: false,
	data :{},
	success: function(data){
		console.log(data);
		$.each(data, function (index, value) {
			$("#type").append("<option value='"+ value +"' >"+ value +"</option>");
	    });
		
	}
});*/

/*******REGISTER wITH**********/

$("#Register").change(function(event){
	event.preventDefault();
	var RegValue = $("#Register").val();
	var vin="vinNumber";
	var chasis="chasisNumber";
	var engNo="engineNumber";
	var frameNo="frameNumber";
	
	console.log("RegValue Value is :"+RegValue);
	if(RegValue==vin){
		$("#vin").show();
		$("#chasis").hide();
		$("#frameNo").hide();
		$("#engNo").hide();
		$(".chasisNumber").val("");
		
		$(".engineNumber").val("");
		$(".frameNo").val("");
		
	}else if(RegValue==chasis){
		$("#chasis").show();
		$("#vin").hide();
		$("#frameNo").hide();
		$("#engNo").hide();
		$(".vinNumber").val("");
		$(".frameNo").val("");
		$(".engineNumber").val("");
		
	}
	else if(RegValue==engNo){
		$("#engNo").show();
		$("#vin").hide();
		$("#frameNo").hide();
		$("#chasis").hide();
		$(".vinNumber").val("");
		
		$(".chasisNumber").val("");
		$(".frameNo").val("");
	}
	else if(RegValue==frameNo){
		$("#frameNo").show();
		$("#vin").hide();
		$("#engNo").hide();
		$("#chasis").hide();
		$(".vinNumber").val("");
		
		$(".chasisNumber").val("");
		$(".engineNumber").val("");
	}
	else if(RegValue=="select"){
		$("#engNo").hide();
		$("#frameNo").hide();
		$("#chasis").hide();
		$("#vin").hide();
		$(".vinNumber").val("");

		$(".chasisNumber").val("");
		
		$(".engineNumber").val("");
		$(".frameNo").val("");
	}
	

}).change()

/*$('#send').on('click', function() {
    valid = true;   

    if (valid && $('#Register').val() == 'no') {
        valid = false;
    }
    return valid;
});*/

/*************************/

$("#type").change(function(event){
	event.preventDefault();
	var typeValue = $("#type").val();
	console.log("Type Value is :"+typeValue);
	var typename=$("#type").val();
	var fid = $(this).attr("name");
	var appType;
	if(fid  == 'appmaster.vehicleId.reg_vehicleType'){
		appType = "registration";
	}else{
		appType  = "insurance";
	}
	console.log("Type name is:"+typename)//,typeName:typename
	console.log("App Type is :"+appType);
	if(typeValue.length > 1){
		$.ajax({
			type : "post",
			url : "/utilities/get/vehicle/classification/type",
			cache : false,
			data:{type:typeValue,appType:appType},
			success : function(data){
				console.log(data);
				 $('#classification').find('option').remove()
				 $("#classification ").append("<option value='' >select</option> ");
				$.each(data, function(index, value){
					console.log(value);
					$("#classification").append("<option value='"+ value['id'] +"' >"+ value['classification'] +"</option>");
					
				})
			}
		})
	}
	
})
//insurance classification
$("#itype").change(function(event){
	event.preventDefault();
	var typeValue = $("#itype").val();
	console.log("Type Value is :"+typeValue);
	var typename=$("#type").val();
	var fid = $(this).attr("name");
	var appType;
	if(fid  == 'appmaster.vehicleId.reg_vehicleType'){
		appType = "registration";
	}else{
		appType  = "insurance";
	}
	console.log("Type name is:"+typename)//,typeName:typename
	console.log("App Type is :"+appType);
	if(typeValue.length > 1){
		$.ajax({
			type : "post",
			url : "/utilities/get/vehicle/classification/type",
			cache : false,
			data:{type:typeValue,appType:appType},
			success : function(data){
				console.log(data);
				 $('#iclassification').find('option').remove()
				 $("#iclassification ").append("<option value='' >select</option> ");
				$.each(data, function(index, value){
					console.log(value);
					$("#iclassification").append("<option value='"+ value['id'] +"' >"+ value['classification'] +"</option>");
					
				})
			}
		})
	}
	
})

/*var type = $("#type").val();
$.ajax({
	type  : "post",
	url   : "/utilities/get/vehicle/classification/id",
	cache : false,
	data  : {Id : type},
	success : function(data){
		//Append Fee
		console.log(data);
		$("#registration_fees").val(data['fees']);
		
	}
})
*/


$("#classification").change(function(event){
	event.preventDefault();
	var classificationId = $("#classification").val();
	if(classification.Id != 'no'){
		$.ajax({
			type  : "post",
			url   : "/utilities/get/vehicle/classification/id",
			cache : false,
			data  : {Id : classificationId},
			success : function(data){
				//Append Fee
				console.log(data);
				$("#registration_fees").val(data['fees']);
				
			}
		})
	}
	
})

//INSURANCE FEE

$("#iclassification").change(function(event){
	event.preventDefault();
	var classificationId = $("#iclassification").val();
	if(classification.Id != 'no'){
		$.ajax({
			type  : "post",
			url   : "/utilities/get/vehicle/classification/id",
			cache : false,
			data  : {Id : classificationId},
			success : function(data){
				//Append Fee
				console.log(data);
				$("#insurance_fees").val(data['fees']);
				
			}
		})
	}
	
})

//#####################################FEES ADDD IN CUSTOM INVOICE
//
//	var max_fields      = 10; //maximum input boxes allowed
//    var add_button1      = $(".add_field_button_fees"); //Add button ID
//    var appendDiv1 		= $("#appendFeesFields");
//     
//   
//    var tempp= [99,9,8,7,6,5,4,3,2,1];
//    
//    $(add_button1).click(function(e){ //on add input button click
//        e.preventDefault();
//        
//       
//         //initlal text box count
//        if(x1 < max_fields){ //max input box allowed        	
//            x1++; //text box increment   
//            var idx1=tempp.pop();
//            if(idx1==99){
//            	idx1=10;
//            }
//        
//            var indx1 = x1-1;
//            var inputField ='<div class="form-group" id="other_fee_'+idx1+'">'+  
//						    '<label class="col-sm-4 col-xs-12" for="Fee Name" id="xid"> Fee Name '+ idx1 +' <span class="required"> *</span></label>'+  
//						    '<div class="col-sm-5 col-xs-10">'+
//						    '<div class="col-sm-9 col-xs-9 nation_name">'+
//						    	'<input type="text" placeholder="Fee Name" id="otherFee_'+idx1+'" class="form-control"  >'+
//						    '</div>'+
//						    '<div class="col-sm-3 col-xs-3 nation_code">'+
//						    	'<input id="miscFee_'+idx1+'" name="paymentId.feeTypes['+ indx1 +'].OtherFee" type="number" min="0" class="form-control other_fee_input" >'+
//						    '</div>'+
//			
//						    '</div>'+
//						    '<div class="col-sm-2 col-xs-1" id="remove_div_'+idx1+'">'+
//						    		'<input type="text" placeholder="" id="qndity_'+idx1+'" class="form-control"  >'+
//					       '</div>'+    
//						    '<div class="col-sm-1 col-xs-1" id="remove_div_'+idx1+'">'+
//					             '<a class="remove_field" href="#" id="'+idx1+'">'+ 
//				          			 '<img id="'+idx1+'" src="/images/remove.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
//					       		   '</a>'+
//					       '</div>'+    
//						  '</div>';
//            $(appendDiv1).append(inputField);
//                       
//        }      
//        var main = document.getElementById( 'appendFeesFields' );
//        [].map.call( main.children, Object ).sort( function ( a, b ) {
//        	//console.log("qwerf");
//            return +a.id.match( /\d+/ ) - +b.id.match( /\d+/ );
//        }).forEach( function ( elem ) {
//            main.appendChild( elem );
//        });
//
//        
//        
//    });
//
//    
//    $(appendDiv1).on("click",".remove_field", function(e){ //user click on remove text
//    	e.preventDefault();
//        var id_value =$(this).attr('id'); 
//        console.log($(this).attr('id'));
//        console.log();
//        var selected = $("#otherFee_"+id_value).val();
//        if(id_value==10){
//        	$("#other_fee_"+id_value).remove();
//        	id_value=99;
//        }
//        
//        
//        tempp.push(id_value);
//        tempp.sort();
//        tempp.reverse();
//        var fee = $("#miscFee_"+id_value).val();//selected.attr('data-fee');
//        var totall= $('#total_fees').val();
//        $('#total_fees').val(parseInt(totall)-parseInt(fee));
//        $("#other_fee_"+id_value).remove();
//        $(this).parent('div').remove(); x1--;
//       
//    });
//    
//    
//    
//    $(document).on('change','.other_fee_input',function(event){
//    	event.preventDefault();
//    	var total =0;
//        var selected = $(this).val();
//        var id = $(this).attr('id');
//        var fee = $(this).val();
//       
//        var res = id.split('_');
//        $('#miscFee_'+res[1]).val(fee);
//        if(fee==0){
//        	$('#miscFee_'+res[1]).prop('readonly',false);
//        	$('#miscFee_'+res[1]).change(function(e){
//        		
//        		var value = $(this).val();
//        		if(value==''){
//        			$('#miscFee_'+res[1]).val(0);
//        			value=0;
//        		}
//        		selected.attr('data-fee',value);
//        		total=parseInt(value)+parseInt(total);
//        		 $('#total_fees').val(total);
//        	});
//        
//        }
//      
//        
//        
//        $('.other_fee_input').each(function(){
//            var value = $(this).val();
//            total =  parseInt(total) + parseInt(value);
//        });
//        totalAmount = total;
//        $('#total_fees').val(totalAmount);
//        
//        
//    });
//    
//    
//    
//
//    
//END  ####################################################################################FEES ADDD IN CUSTOM INVOICE END



	var max_fields      = 10; //maximum input boxes allowed
    var wrapper         = $(".input_fields_wrap"); //Fields wrapper
    var add_button      = $(".add_field_button"); //Add button ID
    var appendDiv 		= $("#appendOtherFields");
     
    var x = 0;
    var temp= [99,9,8,7,6,5,4,3,2,1];
    $(add_button).click(function(e){ //on add input button click
        e.preventDefault();
        
       
         //initlal text box count
        if(x < max_fields){ //max input box allowed        	
            x++; //text box increment            
            var idx=temp.pop();
            if(idx==99){
            	idx=10;
            }
        
            var indx = x-1;
            var inputField ='<div class="form-group" id="other_fee_'+idx+'">'+  
						    '<label class="col-sm-4 col-xs-12" for="Other Fees" id="xid"> Other Fees '+ idx +' <span class="required"> *</span></label>'+  
						    '<div class="col-sm-5 col-xs-10">'+
						    	'<div class="col-sm-8 col-xs-8 nation_name">'+
   								'<select id="otherFee_'+idx+'" class="otherFeeSelect form-control" name="paymentId.feeTypes['+ indx +'].OtherFeeType">'+
   								'<option value="0"> Select </option>'+
							    	result
								+'</select>'+
						    	'</div>'+
						    	'<div class="col-sm-4 col-xs-4 nation_code">'+
						             '<input id="miscFee_'+idx+'" name="paymentId.feeTypes['+ indx +'].OtherFee" value="0" type="number" min="0" class="form-control other_fee_input" readonly="readonly">'+
						    	'</div>'+
			
						    	'</div>'+
						    '<div class="col-sm-2 col-xs-2" id="remove_div_'+idx+'">'+
					             '<a class="remove_field" href="#" id="'+idx+'">'+ 
				          			 '<img id="'+idx+'" src="/images/remove.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
					       		   '</a>'+
					       '</div>'+    
						  '</div>';
            //$(wrapper).append('<div><input type="text" name="mytext[]"/><a href="#" class="remove_field">Remove</a></div>'); //add input box
            //$("#remove_div_"+indx+" a" ).remove();
            $(appendDiv).append(inputField);
                       
        }      
        var main = document.getElementById( 'appendOtherFields' );
        [].map.call( main.children, Object ).sort( function ( a, b ) {
        	//console.log("qwerf");
            return +a.id.match( /\d+/ ) - +b.id.match( /\d+/ );
        }).forEach( function ( elem ) {
            main.appendChild( elem );
        });

        
        
    });
    $(appendDiv).on("click",".remove_field", function(e){ //user click on remove text
    	e.preventDefault();
        var id_value =$(this).attr('id'); 
        console.log($(this).attr('id'));
        var selected = $("#otherFee_"+id_value).find('option:selected')
        
        var total =0;
        var totalamount;
        
        if(id_value==10){
        	$("#other_fee_"+id_value).remove();
            //$(this).parent('div').remove(); x--;*/
        	id_value=99;
        }
       
        temp.push(id_value);
        temp.sort();
        temp.reverse();
        var fee = selected.attr('data-fee');
        $("#other_fee_"+id_value).remove();
        $(this).parent('div').remove(); x--;
        $('.other_fee_input').each(function(){
            var value = $(this).val();
            
            total =  parseInt(total) + parseInt(value);
        });
        totalamount=total;
        
        var totall= $('#total_fees').val();
        $('#total_fees').val(totalamount);
        
        
        
        
//      var totall= $('#total_fees').val();
//      $('#total_fees').val(parseInt(totall)-parseInt(fee));
      
      
       
        
      
    });
    
    
    $(document).on('change','.otherFeeSelect',function(event){
    	event.preventDefault();
    	var total =0;
        var selected = $(this).find('option:selected');
        var id = $(this).attr('id');
        var fee = selected.data('fee');
       
        var res = id.split('_');
        $('#miscFee_'+res[1]).val(fee);
        if(fee==0){
        	$('#miscFee_'+res[1]).prop('readonly',false);
        	$('#miscFee_'+res[1]).change(function(e){
        		
        		var value = $(this).val();
        		if(value==''){
        			$('#miscFee_'+res[1]).val(0);
        			value=0;
        		}
        		selected.attr('data-fee',value);
        		total=parseInt(value)+parseInt(total);
        		 $('#total_fees').val(total);
        	});
        
        }
      
        
        
        $('.other_fee_input').each(function(){
            var value = $(this).val();
            
            total =  parseInt(total) + parseInt(value);
        });
        totalAmount = total;
        $('#total_fees').val(totalAmount);
        
        
    });
    
   
    
   
  
  /*********************************************************************/  
    //*************************************//
    var add_buttonnew      = $(".add_field_buttonnew"); //Add button ID  
    var appendField = $("#appendOtherFields");
    $(add_buttonnew).click(function(e){ //on add input button click
        e.preventDefault();
        if(x < max_fields){ //max input box allowed
            x++; //text box increment
            var indx = x-1;
            var inputField = '<div class="form-group" id="other_fee_'+x+'">'+  
						    '<label class="col-sm-4 col-xs-12" for="Other Fees"> Transfer Fee '+ x +' <span class="required"> *</span></label>'+  
						    '<div class="col-sm-5 col-xs-10">'+
						    	'<div class="col-sm-8 col-xs-8 nation_name">'+
   								'<select id="otherFee_'+x+'" class="otherFeeSelect form-control" name="insuranceMeta[0].paymentId.feeTypes['+ indx +'].OtherFeeType">'+
   								'<option value="0"> Select </option>'+
							    	result
								+'</select>'+
						    	'</div>'+
						    	'<div class="col-sm-4 col-xs-4 nation_code">'+
						             '<input id="miscFee_'+x+'" name="insuranceMeta[0].paymentId.feeTypes['+ indx +'].OtherFee" type="number" class="form-control other_fee_input" readonly="readonly">'+
						    	'</div>'+
			
						    	'</div>'+
						    '<div class="col-sm-2 col-xs-2" id="remove_div_'+x+'">'+
					              '<a class="remove_field" href="#" id="'+x+'">'+ 
					          			 '<img id="'+x+'" src="/images/remove.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
					       		   '</a>'+
					       '</div>'+    
						  '</div>';
            //$(wrapper).append('<div><input type="text" name="mytext[]"/><a href="#" class="remove_field">Remove</a></div>'); //add input box
            $(appendField).append(inputField);
        }
    });
    
    
    
//*********************************************/
//*****  Registration Classification -END *****/
//*********************************************/
    
 
 //*********************************************/
 //*****  Submit Generated Invoice     *********/
 //*********************************************/
 
$("#submit_invoice_pop").click(function(event){
	
	event.preventDefault();
	console.log($('input[name="vehicle"]:checked').serialize());
	var searchIDs = $('input:checked').map(function(){
		return $(this).val();
	});
	console.log(searchIDs.get());
	console.log("Length is :"+searchIDs.get().length);
	
	var invoiceNum = $("#invno").html();
	console.log("Invoice Number is :"+invoiceNum);
	
	var grandTotal = $("#grandTotal").html();
	console.log("Grand Total is :"+grandTotal);
	
	var invoiceLetter = $(".invoice_template_append").html();
	
	$.ajax({
		type : "post",
		url  : "/application/invoice/submit",
		cache : false,
		data  : {ids:searchIDs.get(),invoiceNum:invoiceNum,grandTotal:grandTotal,invoiceLetter:invoiceLetter},
		success:function(data){
			if(data.status == 'error'){
			swal({
				title:data.message
			
			}),
			
			$("#myModal").modal("hide");
			}
			else{
				window.location.href = '/application/invoice/list';
				//if(searchIDs.get().length > 0){
//					$.ajax({
//						type : "post",
//						url  : "/application/invoice/submit",
//						cache : false,
//						data  : {ids:searchIDs.get(),invoiceNum:invoiceNum,grandTotal:grandTotal,invoiceLetter:invoiceLetter},
//						success : function( data ){
//							/*
//							swal({
//								  title: "Prepared Invoice Successfully!",
//								  text: "",
//								  
//								});
//							
//							swal("Invoiced!", "Prepared Invoice Successfully!", "success");*/
//							window.location.href = '/application/invoice/list';
//						}
//					})
					
				//}	
			}
			
		}
		
	})
	
	

})


/*$("#genCertificate").click(function(event){
	
	
})
*/



	temp1=[];
$(".messageCheckbox").click(function(event) {
	
	var oname= $(this).attr('id');	
	
	if(document.getElementById(oname).checked == true){
		if(temp1.length==0){
			temp1.push(oname);
		}
		else{
			if(!temp1.includes(oname)){
				swal({
					  title: "Invoice for different owners cannot be generated..",
					  type: "warning",
					  showCancelButton: false,
					  confirmButtonColor: "#DD6B55",
					  confirmButtonText: "Ok",
					  cancelButtonText: "No, cancel!",
					  closeOnConfirm: false,
					  closeOnCancel: false
					})
				document.getElementById(oname).checked = false;
			}
		}
	}
	
	var first = temp1[0];
	
	if(document.getElementById(first).checked != true){
		temp1.pop();
	}
});
$("#gen_invoice").click(function(event){
	 $(".overlay").show();
	event.preventDefault();

	console.log($('input[name="vehicle"]:checked').serialize());
	var searchIDs = $('input:checked').map(function(){
		return $(this).val();
	});
	
	if(searchIDs.get().length > 0){
								$.ajax({
										type: "post",					
										url: "/application/prepare/invoice",					
										cache: false,    					
										data:{app_id: searchIDs.get()},          
										success: function( data ) {  
											 $(".overlay").hide();
											//console.log(data["invoice_table"]);
											$(".invoice_template_append").html(data["invoice_table"]);
											$("#ownerName").html(data['ownerName']);
											$("#myModal").modal("show");
											//console.log(data);          
											}
										});
		
									}else{
											$(".overlay").hide();
											event.preventDefault();
											swal({
												title : "Please Select an Application to continue",
												type : "info",
												showCancelButton : false,
												confirmButtonColor : "#DD6B55",
												confirmButtonText : "Ok",
												cancelButtonText : "No, cancel!",
												closeOnConfirm : false,
												closeOnCancel : false
											})
	}
})


$("#genCertificate").click(function(event) {
	
						event.preventDefault();
						showRegisterCertificate();
						/*
						 * var policynum=$("#policyNumber").val()
						 * 
						 * $.ajax({ type: "post", url:
						 * "/application/check/policynumExists", cache: false,
						 * data:{policynum:policynum}, success: function( data ) {
						 * if(parseInt(data.size) > 0){ swal({ title:
						 * data.message, type: "info", showCancelButton: false,
						 * confirmButtonColor: "#DD6B55", confirmButtonText:
						 * "Ok", cancelButtonText: "No, cancel!",
						 * closeOnConfirm:false, closeOnCancel:false })
						 * location.reload(); } else{
						 */
						/*	    		
						}
						}
						});*/

					})

/*$("#genPolicy").click(function(event){
	showInsuranceCertificate();						
});*/
			  

    
/******************INsurance Invoice Generation***********************/    
    $("#gen_insu_invoice").click(function(event){
    	event.preventDefault();
    	console.log($('input[name="vehicle"]:checked').serialize());
    	
    	var searchIDs = $('input:checked').map(function(){
    		return $(this).val();
    	});
    	console.log(searchIDs.get());
    	if(searchIDs.get().length > 0){
    		$.ajax({
        		type: "post",					
        		url: "/application/prepare/insuranceinvoice",					
        		cache: false,    					
        		data:{app_id: searchIDs.get()},          
        		success: function( data ) {  
        			//console.maxDate: searchMaxDate,log(data["invoice_table"]);
        			$(".invoice_template_append").html(data["invoice_table"]);
        			$("#ownerName").html(data['ownerName']);
        			//console.log(data);          
        		}
        	});
    	}else{
    		swal({
  			  title: "Please Select an Application to continue",
  			  type: "info",
  			  showCancelButton: false,
  			  confirmButtonColor: "#DD6B55",
  			  confirmButtonText: "Ok",
  			  cancelButtonText: "No, cancel!",
  			  closeOnConfirm: false,
  			  closeOnCancel: false
  			})
    		
    	}
    	
    })

    
    //invoice popup
    $("#submit_insu_invoice_pop").click(function(event){
	
	event.preventDefault();
	console.log($('input[name="vehicle"]:checked').serialize());
	
	var searchIDs = $('input:checked').map(function(){
		return $(this).val();
	});
	console.log(searchIDs.get());
	console.log("Length is :"+searchIDs.get().length);
	
	var invoiceNum = $("#invno").html();
	console.log("Invoice Number is :"+invoiceNum);
	
	var grandTotal = $("#grandTotal").html();
	console.log("Grand Total is :"+grandTotal);
	
	var invoiceLetter = $(".invoice_template_append").html();
	
	if(searchIDs.get().length > 0){
		$.ajax({
			type : "post",
			url  : "/application/insuranceinvoice/submit",
			cache : false,
			data  : {ids:searchIDs.get(),invoiceNum:invoiceNum,grandTotal:grandTotal,invoiceLetter:invoiceLetter},
			success : function( data ){
				swal("Invoiced!", "Prepared Invoice Successfully!", "success");
				window.location.href = '/application/invoice/list';
			}
		})
		
	}	
})



/************************************Close button in popup*******************************************************/

	$("#cancelp").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = '/application/generate/invoice';
		}else{
			var hostName = "";
		}
		window.location.href = hostName;
		})

/**********Need further detail***********/

$('#div1').hide();

/*clearing reason duplicate submitting */
   


$('#verify').on('change', function() {
  var changevalue=this.value ;
  if(changevalue==1 || changevalue==2){
	  $('#div1').show();
	 // $('#clrreason').val('');
  }
  else{
	  $('#div1').hide();
  }
})

/*********Reason field in view page**********/

var reason=$('#reasonview').val();
console.log("reason:"+reason);
//reason = reasonn.replace( /,/g, " " );//replacing comma
if(reason==null || reason == undefined || reason == ''|| reason == ',' || reason == ' ' || reason == '  '){
	$('#viewreason').hide();
	}
else{
	$('#viewreason').show();
}

/***reason field clearing****/
$('#ssubmit').click(function(e){
	//e.preventDefault();
	var approval=$('#verify').val();
	if(approval==0){
		$('#clrreason').val('');
		//document.getElementById('clrreason').value = '';
	}
})



$( "#" ).autocomplete({
    source: function( request, response ) {
  	  console.log("search"+request);
  	 console.log(request.term);
      $.ajax({
      	type: "post",
    		  url: "",
    		  cache: false,    
    		  data:'search_val=' + request.term,
        success: function( data ) {
      	  console.log("emty");
      	  console.log("dataas"+data);
          response( data );
        }
      });
    },
   
  });

/*****************************SEARCH VALIDATION*********************************/

$("#search").click(function(e){
	//e.preventDefault()
	var inn=$("#in").val();
//	var r2=document.getElementById('r2').checked;
//	var r3=document.getElementById('r3').checked;
	
	if(inn=='')
		{
		 e.preventDefault();
		 swal({
			  title: "Please Enter Owner/Organisation Name",
			  type: "info",
			  showCancelButton: false,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
			  if (isConfirm) {
				  swal.close();
				  e.preventDefault();
				  //location.reload();
			  }
			});
		}
	
});

//clearing reason field agin
/*$("clr").load(function(){
});*/


/***VALIDATION MESSAGES***/
/*$('#newapply').click(function(e){
	var engineno=$('#engineNumber').val();
	alert(engineno);
	
})*/


/********************User Deletion****************************/
/*$(".delete_user").click(function(e){
	 
		var u_id = $(this).attr('data-el_id');
		alert("spnsr id:"+u_id);
		 swal({
			  title: "Delete User",
			  type: "info",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes",
			  cancelButtonText: "No",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
				  if (isConfirm) {
					  $.ajax({
							type:"GET",
							url:"/admin/users/delete",
							data: {id:u_id},
							success: function(data)
							{
								console.log("activated"+data);
								//alert("activated"+data);
							}
						})
						// swal("Deleted!", "", "success");
					  location.reload();
					 // swal.close();
				  //}
				 // else {
					 // swal.close();
					   location.reload();
						//window.location.href = "/visa/admin/list/deactivated";
				 // }
	 //})

})
*/

//Year picker
/*$(function() {
	   $( "#mYear" ).datepicker({dateFormat: 'yy',  changeYear: true,  changeMonth: false});
	});
*/

/*$(function(){$('.datepicker').datepicker({changeMonth: false,changeYear: true,dateFormat: 'yy',onClose: function(dateText, inst) {var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
$(this).datepicker('setDate', new Date(year));}});});*/

/*function init() {
    // Clear forms here
    document.getElementById("clrreason").value = "";
}
window.onload = init;	  	  */


//*************************************/
//**	Receipt Upload Check         ****/
//*************************************/
$("#editInvoiceSubmit").click(function(e){
	
	var vidFileLength = $("#receipt_upload")[0].files.length;
	if(vidFileLength === 0){
		//e.preventDefault();
	    /*swal({
	    	  title: "Are you sure?",
	    	  text: "Submit without Receipt?",
	    	  type: "warning",
	    	  showCancelButton: true,
	    	  confirmButtonClass: "btn-danger",
	    	  confirmButtonText: "Yes, Submit it!",
	    	  closeOnConfirm: false
	    	},
	    	function(){
	    	  //swal("Deleted!", "Your imaginary file has been deleted.", "success");
	    	});*/
	}
	
})

function prepareotherFeeSelect(){
	var results = "";
	$.ajax({
		type : "get",
		url : "/utilities/get/misc/fees",
		cache : false,
		async: false,
		success : function(data){
			console.log(data);
			$.each(data, function(index, value){
				results = results + '<option value="'+value['id']+'" data-fee="'+value['extra_fee']+'">'+ value['name']+'</option>';
			})
		}
	})
	return results;
}

$("#ownerSubmit").click(function(e){
	  document.getElementById('errowner').innerHTML="";
	  document.getElementById('errorremark').innerHTML="";
	var x = document.forms["ownerChange"]["ownerName"].value;
	var y = document.forms["ownerChange"]["remarks"].value;
	  if (x == "") {
		  e.preventDefault();
		  document.getElementById('errowner').innerHTML="Please fill this field";
	    return false;
	  		}
	  if(document.forms["ownerChange"]["startDate"].value==""){
		  e.preventDefault();
		  document.getElementById('erroregi').innerHTML="Please fill this field";
	  }
	  if(document.forms["ownerChange"]["enddate"].value==""){
		  e.preventDefault();
		  document.getElementById('errorValid').innerHTML="Please fill this field";
	  }
	  if(y == ""){
		  e.preventDefault();
		  document.getElementById('errorremark').innerHTML="Please fill this field";
	    return false; 
	  }
})


});


function saveCertificates(type, certificate, app_id){
	var response = "";
	$.ajax({
		type : "post",
		data  : {id: app_id,type:type,certificate:certificate},
		url  : "/application/save/certificates",
		cache : false,
		async : false,
		success : function(data){
			
			response = data;
		}
	})
	return response;
}

function showRegisterCertificate(){
	
	var id = $("#app_id").val();
	var register_number = $("#registerNumber").val();
	$.ajax({
		type: "post",					
		url: "/application/prepare/certificate",					
		cache: false,    					
		data:{app_id: id,registerNumber:register_number},          
		success: function( data ) { 
			$(".table_append").html(data['table']);
			///console.log(data);          
		}
	});
}

function showInsuranceCertificate(){
	var id = $("#app_id").val();
	var policy_number = $("#policyNumber").val();
	var classification=$("#iclassification").val();
	console.log("id---------->"+id)
	console.log("policy_number---------->>"+policy_number);
	console.log("classification----->>"+classification);
	$.ajax({
		type: "post",					
		url: "/application/insurance/prepare/certificate",					
		cache: false,    					
		data:{app_id: id,policyNumber:policy_number,classiId:classification},          
		success: function( data ) { 
			//console.log(data['table']);
			$(".table_append").html(data['table']);
			//console.log(data);          
		}
	});			
}

function checkvehicleExists(){
	response =""
	var vinNumber = $(".vinNumber").val();
	var chasisNumber = $(".chasisNumber").val();
	var engineNumber = $(".engineNumber").val();
	$.ajax({
		type : "post",
		url  : "/application/check/isvehicleexists",
		cache : false,
		async : false,
		data  :{vinNumber:vinNumber,chasisNumber:chasisNumber,engineNumber:engineNumber},
		success:function( data ){
			response = data;
		}
	})
	return response;
}

function report(){
		
}

function arun(){
	$.ajax({
	    type: "GET",
	    url: "/application/getChangeOwner",
	    data: { 'appid': "2",'ownerName':"ARUNRAJ"},
	    cache: false,
	    success: function(data) {
	        var responseData = "data : " + data;
	    }
	});
}

// search auto complete
function viewInvoice(){
	alert(x1);
}


