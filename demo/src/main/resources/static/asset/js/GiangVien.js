
function openForm() {
	document.getElementById("createForm").style.display = "block";
	closeFormud();
	setTimeout(function() {
	       $('.js-select2').select2();
	   }, 0);
}
function oprnFormud(button){
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	let row = button.closest("tr");
	let id = document.getElementById("ipidkhoa");
	let idchuyennganh = document.getElementById("ipchuyennganh");
	let tenchuyennganh = document.getElementById("iPTEN");
	let idKhoa = row.cells[1].innerText.trim(); 
	id.value = idKhoa;
	idchuyennganh.value=row.cells[0].innerText.trim();
	tenchuyennganh.value = row.cells[2].innerText.trim();
	setSelectedValue(idKhoa);
	
}
document.addEventListener("DOMContentLoaded", function() {
	
        $('#khoaSelect').on('select2:select', function() {
			
            let idKhoa = this.value; 
			
            if (idKhoa) { 
               window.location.href = `/GiangVien/filters/${idKhoa}`;
            }
        });
    });
function themanh(){
	document.getElementById("previewImage").click();
	document.getElementById('hinhAnhInput').addEventListener('change', function(event) {
	        var file = event.target.files[0]; // Lấy file đã chọn
	        if (file) {
	            var reader = new FileReader(); // Đọc file ảnh
	            reader.onload = function(e) {
	                document.getElementById('previewImage').src = e.target.result; // Hiển thị ảnh
	            }
	            reader.readAsDataURL(file); // Đọc file dưới dạng URL
	        }
	    });
}
function setSelectedValue(valueFromTable) {
  const selectElement = document.getElementById('seleted');
  for (let i = 0; i < selectElement.options.length; i++) {
    if (selectElement.options[i].value === valueFromTable) {
      selectElement.selectedIndex = i; 
      break;
    }
  }
}

function scrollToTop() {
    window.scrollTo({
        top: 0,
        left: 0,
        behavior: "smooth" // Cuộn mượt
    });
}
function Formsubmib(){
	
	document.getElementById("khoaForm").submit();
	
}
function FormsubmibUD(){
	
	document.getElementById("khoaFormud").submit();
	
}

function closeAlert(){
	document.getElementById("notialert").style.display="none";
	
}
function closeForm() {
	setTimeout(function () {
			        document.getElementById("createForm").style.display = "none";
			    },0);
	
	
}
function closeFormud() {
	setTimeout(function () {
		        document.getElementById("updateForm").style.display = "none";
		    },0);
}
document.addEventListener('DOMContentLoaded', function() {
        document.getElementById('searchForm').addEventListener('submit', function(event) {
            var input = document.getElementById('searchinput');
            input.value = input.value.trim(); 
        });
    });
