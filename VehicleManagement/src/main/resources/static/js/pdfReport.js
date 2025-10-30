$("document").ready(function(){
	
	var ress=function (request, response) {
        $.ajax({
            url: '/ownerNamePdf',
            type: "GET",
            data: {key: request.term},
            success: function (data) {
                response($.map(data, function (el) {
               	 
                    return {         	
                   		 label: el,
	                     value: el						 
                    };
                }));
            }
        });
   };
   
	$('.searchValue').autocomplete({
		source:ress,
    	minLength: 2,
	    select: function (event, ui) {
        this.value = ui.item.value;
//        completefield(ui.item.value,$(this).attr('id').split('_')[1]);
         event.preventDefault();
    }
		
	
	});
	

	
	
	
	
//	------------------------------------------------------------------------------
	
	
//	$("#ownerName").keyup(function() {
//		
//		var searchValue =$("#ownerName").val();
////		  alert( "Handler for .keyup() called.-----"+ searchValue.length);
////		  if(searchValue.length==2)
////			  {
//		if(searchValue.length>1){
//		var results = "";
//			  $.ajax({
//					url:'/ownerNamePdf',
//					type: "post",
//					cache: false,   
//					data:{searchValue:searchValue},
//					success: function (data) {
////						alert(data);
//						if(data){
////							$('#ownerName').find('option').remove()
//							 $("#ownerName ").append("<option value='' >select</option> ");
//							
//							$.each(data, function(index, value){
////								alert("----"+index);
//								results = results + '<option value="'+value+'">'+ value+'</option>';
//							
////								$('<option value="'+value+'">'+ value+'</option>').appendTo( "#ownerName" );
//
//								
//							})
//							$('#ui-id-1').parent().append(results);
////							$('<option value="'+value+'">'+ value+'</option>').appendTo( "#ownerName" );
//
//							
//							  var main = document.getElementById( 'ownerName' );
//						        [].map.call( main.children, Object ).sort( function ( a, b ) {
//						        	//console.log("qwerf");
//						            return +a - +b;
//						        }).forEach( function ( elem ) {
//						            main.appendChild( elem );
//						        });
//							
//							
//							
////							alert(results);
////					       swal("Success");
////			               window.location.href='/application/list/rentalapplications';
//
//						}
//						else{
//							swal("Failed");
//						}
//					}
//					
//				});
//				
//			  }
//		else{
//			$('#ownerName').parent().append("");
//			
//		}
//		  
//		  
//	});
	
//	-------------------------------------------------------------------------------------
	
	$("#close").click(function(e){
		
		document.getElementById('id01').style.display='none'
		location.reload();
	});
//	==========================================================================================
	
	
	
$("#searchPdfreport").click(function(e){
		var type=$("input[name='type']:checked").val();
		var searchData=$("#ownerName").val();
		if(searchData=='')
			{
			swal("Please Enter Owner Name");
			}
		else{
		
		$.ajax({
			url:'/invoicesearchWordReports',
			type: "get",
			cache: false,   
			data:{searchData:searchData,type:type},
			success: function (data) {
				if(data.status=="1"){
					swal("Doesn't Have Unpaid Invoice Data");
//	               window.location.href='/application/list/rentalapplications';
					} else if (data.status == "regError") {
						swal("THIS IS RENTAL INVOICE");
					} else if (data.status == "rentalError") {
						swal("THIS IS REGISTRATION INVOICE");
					} else if (data.status == "credit") {
						swal("THIS IS CREDIT INVOICE");
					} else if (data.status == "paid") {
						swal("THIS IS PAID INVOICE");
					} else if (data.status == "cancel") {
						swal("THIS IS CANCEL INVOICE");
					}
				else{
//					alert("-------------"+data.status);
					$.ajax({
						url:'/invoicesearchWordReportss',
						type: "post",
						cache: false,   
						data:{searchData:searchData,type:type},
						success: function (data) {
							$("#show").html(data);
						}
					});
					
					
//					$.each(data.letter, function(i, item) {
//					    alert(item.id);
//					    alert(item.invoiceLetter);
////					    $("#popupJee").append(data.letter);
////						$("#popupJee").show();
//					});
//					
//					  $("#popupJee").append(item.invoiceLetter);
//					$("#popupJee").show();
					
				}
			}
		});
		}
	});
//	============================================================for pdf report Poppop==========
//	$("#searchPdfreport").click(function(e){
//		
//		var type=$("input[name='type']:checked").val();
//		
//		var searchData=$("#ownerName").val();
//		if(searchData=='')
//			{
//			swal("Please Enter Owner Name");
//			}
//		else{
//		
//		$.ajax({
//			url:'/invoicesearchWordReport',
//			type: "post",
//			cache: false,   
//			data:{searchData:searchData,type:type},
//			success: function (data) {
////				alert(data.length);
//				if(data.length=="5129"){
//					swal("Doesn't Have Unpaid Invoice Data");
//					
////			       swal("Success");
////			       
////	               window.location.href='/application/list/rentalapplications';
//
//				}
//				else{
//					$("#show").html(data);
//					
//				}
//			}
//			
//		});
//		
//		}
//	});
	
//	===================================
	$(".download").click(function(e){
		e.preventDefault();
		var name= $("#app_meta_id").val();
		var this_id = $(this).attr("id");
		var id = $("#app_meta_id").val();
		var templateName = "";
//		if(this_id == "registration"){
//			var certificate = $(".headform2").html();
//			templateName = "registrationTemplate";
//		}
//		if(this_id == "insurance"){
//			var certificate = $("#InsuranceCertificate .maindiv-preview").html();
//			templateName = "insuranceTemplate";
//		}
//		
//		if(this_id == "invoice"){
			var certificate = $("#myModal .maindiv-preview").html();
			templateName = "invoiceTemplate";
//		}
//		if(this_id=="rental_print"){
//			var certificate=$("#main_pdf").html();
//			id=$("#rental_id").val();
//		    templateName = "rentalPermitTemplate";
//		}
		var data ={
				id:id,
				content : certificate,
				templateName : templateName 
		}
		preparepdf(data);
	})
})

var preparepdf = function(data){
	console.log("Before preparepdf Ajax call");
	
//	URL url2 = new URL("C:\Socius\PdfVehicleManagement\invoiceTemplate_7055.pdf");
//	var path = url2.getFile();
	
	
	//console.log(data);
	$.ajax({
		 type: 'POST',
           url: '/invoicePdf/generations',
           data: data,
           dataType: 'json',
           success: function (data) {
        	   
	           	if(data.status == "success"){
	           		
	           		var link = document.createElement('a');
	           		link.href = URL;
	           		link.download = data.location+data.fileName;
	           		link.dispatchEvent(new MouseEvent('click'));
//	           		var path=data.location+data.fileName,;
//	           		document.getElementById('download_iframe').src = data.location+data.fileName;	
	           		
	           		window.location.href = data.location+data.fileName, '_blank';
	           		
	           		//window.open("http://206.189.137.102/"+data.fileName, '_blank'); 
//	           	 windo	w.open(data.location+data.fileName, '_blank');
	           	}else{
	           		swal("Error", "Error parsing Template while preparing pdf ");
	           	}
           }
	})
}


//var file_path = 'host/path/file.ext';
//var a = document.createElement('A');
//a.href = file_path;
//a.download = file_path.substr(file_path.lastIndexOf('/') + 1);


//$(function () {
//    $(document).on("click", "a.fileDownloadCustomRichExperience", function () {
// 
//        var $preparingFileModal = $("#preparing-file-modal");
// 
//        $preparingFileModal.dialog({ modal: true });
// 
//        $.fileDownload($(this).prop('href'), {
//            successCallback: function (url) {
// 
//                $preparingFileModal.dialog('close');
//            },
//            failCallback: function (responseHtml, url) {
// 
//                $preparingFileModal.dialog('close');
//                $("#error-modal").dialog({ modal: true });
//            }
//        });
//        return false; //this is critical to stop the click event which will trigger a normal file download!
//    });
//});

var convertBase64 = function(){
	var c = document.createElement('canvas');
	var img = document.getElementByName('img');
	c.height = img.naturalHeight;
	c.width = img.naturalWidth;
	var ctx = c.getContext('2d');

	ctx.drawImage(img, 0, 0, c.width, c.height, 0, 0, c.width, c.height);
	var base64String = c.toDataURL();
}


 function getBase64Image(img) {
	 		console.log(img);
		  var canvas = document.createElement("canvas");
		  canvas.width = img.width;
		  canvas.height = img.height;
		  var ctx = canvas.getContext("2d");
		  ctx.drawImage(img, 0, 0);
		  var dataURL = canvas.toDataURL("image/png");
		  return dataURL.replace(/^data:image\/(png|jpg);base64,/, "");
		}
