$("document").ready(function(){
	
	$(".print").click(function(e){
		e.preventDefault();
		var this_id = $(this).attr("id");
		var id = $("#app_meta_id").val();
		var templateName = "";
		if(this_id == "registration"){
			var certificate = $(".headform2").html();
			templateName = "registrationTemplate";
		}
		if(this_id == "insurance"){
			var certificate = $("#InsuranceCertificate .maindiv-preview").html();
			templateName = "insuranceTemplate";
		}
		
		if(this_id == "invoice"){
			var certificate = $("#myModal .maindiv-preview").html();
			templateName = "invoiceTemplate";
		}
		if(this_id=="rental_print"){
			var certificate=$("#main_pdf").html();
			id=$("#rental_id").val();
		    templateName = "rentalPermitTemplate";
		}
		
		
		var data ={
				id:id,
				content : certificate,
				templateName : templateName 
		}
		preparepdf(data);
	})


var preparepdf = function(data){
	console.log("Before preparepdf Ajax call");
	//console.log(data);
	$.ajax({
		 type: 'POST',
           url: '/application/pdf/generation',
           data: data,
           dataType: 'json',
           success: function (data) {
//        	   alert("data--"+JSON.stringify(data));
	           	if(data.status == "success"){
	           		//window.open("http://206.189.137.102/"+data.fileName, '_blank'); 
	           	 window.open(data.location+data.fileName, '_blank');
	           	}else{
	           		swal("Error", "Error parsing Template while preparing pdf ");
	           	}
           }
	})
}
});

//var convertBase64 = function(){
//	var c = document.createElement('canvas');
//	var img = document.getElementByName('img');
//	c.height = img.naturalHeight;
//	c.width = img.naturalWidth;
//	var ctx = c.getContext('2d');
//
//	ctx.drawImage(img, 0, 0, c.width, c.height, 0, 0, c.width, c.height);
//	var base64String = c.toDataURL();
//}
//
//
// function getBase64Image(img) {
//	 		console.log(img);
//		  var canvas = document.createElement("canvas");
//		  canvas.width = img.width;
//		  canvas.height = img.height;
//		  var ctx = canvas.getContext("2d");
//		  ctx.drawImage(img, 0, 0);
//		  var dataURL = canvas.toDataURL("image/png");
//		  return dataURL.replace(/^data:image\/(png|jpg);base64,/, "");
//		}
