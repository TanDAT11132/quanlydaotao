function themanh(){
	document.getElementById("previewImage").click();
	document.getElementById('hinhAnhInput').addEventListener('change', function(event) {
	        var file = event.target.files[0]; 
	        if (file) {
	            var reader = new FileReader(); 
	            reader.onload = function(e) {
	                document.getElementById('previewImage').src = e.target.result; 
	            }
	            reader.readAsDataURL(file); 
	        }
	    });
}
document.getElementById("btnClose").addEventListener("click", function(event) {
    event.preventDefault(); 
    window.location.href = "/SinhVien"; 
});

