jQuery("document").ready(function($){
	$("#changeownerform").click(function(e){
		e.preventDefault();
		var ownername = $("#ownerName").val()
		var ownerContact = $("#ownerphone").val();
		var ownergender  = $("#ownerGender").val();
		var ownerAddress = $("#ownerAddress").val();
		var ownerIsOrganisation = $("#ownerIsOrganisation").val();
		
		
		$("#ownerIdhidden").val("");
		$("#ownerIdhidden").remove();
		$(".oname").val(ownername);
		$(".ogender").val(ownergender);
		$(".oaddress").val(ownerAddress);
		$(".ophonenumber").val(ownerContact);
		$(".oisOrganisation").val(ownerIsOrganisation);
		$("#ownerForm").modal("hide");
		$('#ownerForm-popup').find("input[type=text], textarea").val("");
		
		data = {
				name : ownername,
				gender : ownergender,
				phoneNumber : ownerContact,
				isOrganisation : ownerIsOrganisation,
				Address : ownerAddress,
		};
	})
	
	
	$("#get_report").click(function(e){
		
		var checkIds = $('.report:checked').map(function(){
			return $(this).val();
		});
		if(checkIds.length<1){
			swal("Please select any one")
			e.preventDefault();
		}
		
		
	});
	$("#checkall").click(function(e){
		
		if($(this).prop('checked')==true){
			$(".report").prop('checked',true);
		}
		else{
			$(".report").prop('checked',false);
		}
	});
		/*$.ajax({
			type: 'POST',
            url: '/application/change/owner',
            data: data,
            dataType: 'json',
            success: function (data) {
            	console.log(data);
            	if(data.id){
            		$("#ownerIdhidden").val(data.id);
            		$(".oname").val(data.name);
            		$(".ogender").val(data.gender);
            		$(".oaddress").val(data.Address);
            		$(".ophonenumber").val(data.phoneNumber);
            		$(".oisOrganisation").val(data.isOrganisation);
            		$("#ownerForm").modal("hide");
            		$('#ownerForm-popup').find("input[type=text], textarea").val("");
            	}
            	console.log(data.Id);
            }
		})*/
		
	
	
	
})