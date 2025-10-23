
function openForm() {
	
	document.getElementById("createForm").style.display = "block";
	closeFormud();
}

function oprnFormud(button){
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	var idtaikhoan = button.getAttribute("data-id");
	let row = button.closest("tr");
	let id = document.getElementById("ipidkhoa");
	let tenkhoa = document.getElementById("iptenkhoa");
	id.value =idtaikhoan
	tenkhoa.value=row.cells[2].innerText.trim();
	
	
}
document.addEventListener("DOMContentLoaded", function() {
	
        $('#khoaSelect').on('select2:select', function() {
			
            let idKhoa = this.value; 
			
            if (idKhoa) { 
               window.location.href = `/TaiKhoan/filters/${idKhoa}`;
            }
        });
    });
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
    document.getElementById("createForm").style.display = "none";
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
