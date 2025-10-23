
function openForm() {
	document.getElementById("createForm").style.display = "block";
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
function oprnFormud(button){
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	let row = button.closest("tr");
	let id = document.getElementById("ipidkhoa");
	let tenkhoa = document.getElementById("iptenkhoa");
	id.value = row.cells[0].innerText.trim();
	tenkhoa.value=row.cells[2].innerText.trim();
	
	
}

function closeAlert(){
	document.getElementById("notialert").style.display="none";
	
}
function closeForm() {
    document.getElementById("createForm").style.display = "none";
}
document.addEventListener('DOMContentLoaded', function() {
        document.getElementById('searchForm').addEventListener('submit', function(event) {
            var input = document.getElementById('searchinput');
            input.value = input.value.trim(); 
        });
    });
