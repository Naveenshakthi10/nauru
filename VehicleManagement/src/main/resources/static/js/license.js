jQuery("document").ready(function($){
	
	 $("input[name$='applicationLevel']").click(function() {
	        var test = $(this).val();

//	        alert("Alert()--"+test);
	        $("div.licence").hide();
	        $("licenceRegNo").val("");
	        
	        $("div.fee").hide();
	        $("learnFee").val("");
	        
	        $("#license" + test).show();
	        $("#fee" + test).show();
	        
	    });
	
	 
	 $(".downloadLink").click(function(){
		 
//		alert("alert"); 
		
		
		 
		 
	 });
	 
	 $("#licenseFee").val("");
	 $("#submit_license,#license_submit").click(function(){
		 
//		================================
		 
		 var invoiceletter='';
			var invoicenum="";
			var invoice;
			var license;
//			var url="/invoice/generates/custominvoice";
			
			var payment=[];
			var data;
			
//			=====================================
		 
		 $(".errorlabel").empty();
		 var applicationLevel=$("input[name='applicationLevel']:checked").val();
		 alert("applicationLevel--"+applicationLevel);
		 
		 var licenseRegNo=$("#licenseRegNo").val();
		 alert("licenseRegNo--"+licenseRegNo)
		 var licenseFee=$("#licenseFee").val();
		 var learnerRegNo=$("#learnerRegNo").val();
		 var learnerFee=$("#learnerFee").val();
		 var name=$("#name").val();
		 var age=$("#age").val();
		 var dateOfBirth=$("#dateOfBirth").val();
		 var email=$("#email").val();
		 var bloodGroup=$("#bloodGroup").val();
 		 var mobileNo=$("#mobileNo").val();
		 var address=$("#address").val();
		 var licenseLetter=$(".invoice_template_appends").html();
		 var error=0;
		 if(name==''){
				$("#nameError").append("Please fill this field");
				error=1;
			}
//		 if(licenseFee==''){
//				$("#licenseFeeError").append("Please fill this field");
//				error=1;
//			}
		 if(age==''){
				$("#ageError").append("Please fill this field");
				error=1;
			}
		 if(dateOfBirth==''){
				$("#dobError").append("Please fill this field");
				error=1;
			}
		 if(email==''){
				$("#emailError").append("Please fill this field");
				error=1;
			}
		 if(mobileNo==''){
				$("#mobileNoError").append("Please fill this field");
				error=1;
			}
		 if(address==''){
				$("#addressError").append("Please fill this field");
				error=1;
			}
		 

		 
		 if(error==0)
			 {
//				data=license;
			 
			 if($(this).attr('id')=="license_submit"){
				 alert("111111111");
					alert("licenseLog---"+licenseLetter);
				 
				 license = {
//						 	'licenseCert':licenseLetter,
							'applicationLevel' : applicationLevel,
							'licenseRegNo' : licenseRegNo,
							'licenseFee' : licenseFee,
							'learnerRegNo' : learnerRegNo,
							'learnerFee' : learnerFee,
							'name' : name,
							'age' : age,
							'dateOfBirth' : dateOfBirth,
							'email' : email,
							'bloodGroup' : bloodGroup,
							'mobileNo' : mobileNo,
							'address' : address
							};
				 
				 alert(JSON.stringify(license));
				 
				 var url="/license/application/new";
				
				
				swal("license_submit....***")
			 
				$.ajax({
				    url: "/license/application/new",
		            type: "post",
		            cache: false, 
		            contentType: 'application/json',
			        data:JSON.stringify(license),
		            success: function (data) {
		             if(data.status=="1"){
		            	swal({title:"Success",type: "success"}); 
		            	window.location.href='/application/list/rentalapplications';
		             }else if(data.status=="0"){
		            	 swal(data.message);
		             }
		             else{
		         	$(".invoice_template_appends").html(data["invoice_table"]);
					$("#rentalInvoice").modal("show");  
		             //alert(data[0][0])
		             }
		            }
		        });
			 
			 }else{
				 
				 var url="/invoice/license";

				 swal("elseee....***")
					$.ajax({
					    url: url,
			            type: "post",
			            cache: false, 
			            contentType: 'application/json',
				        data:JSON.stringify(license),
			            success: function (data) {
			             if(data.status=="1"){
			            	swal({title:"Success",type: "success"}); 
			            	window.location.href='/application/list/rentalapplications';
			             }else if(data.status=="0"){
			            	 swal(data.message);
			             }
			             else{
			         	$(".invoice_template_appends").html(data["invoice_table"]);
						$("#rentalInvoice").modal("show");  
			             //alert(data[0][0])
			             }
			            }
			        });
				 
			 }
			 
			 
			 }
		 else{
			 swal("failed....***")
		 }
		 
//		alert("license"); 
	 });
	
	 
	 
//	 function POST()
//	 {
//		 
//		 
//	 }
//	 
	 
	
});

