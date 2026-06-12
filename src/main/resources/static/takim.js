
function openModal() {
    document.getElementById('addModal').classList.add('open');
    document.body.style.overflow = 'hidden';
}
function closeModal() {
    document.getElementById('addModal').classList.remove('open');
    document.body.style.overflow = '';
}
function closeEditModal() {
    document.getElementById('editModal').classList.remove('open');
    document.body.style.overflow = '';
}
function closeOnOverlay(e, id) {
    if (e.target === document.getElementById(id)) {
        document.getElementById(id).classList.remove('open');
        document.body.style.overflow = '';
    }
}
 

function handleEditClick(btn) {
    document.getElementById('editId').value      = btn.dataset.id;
    document.getElementById('editName').value    = btn.dataset.adi   || '';
    document.getElementById('editPatron').value  = btn.dataset.patron || '';
    document.getElementById('editS1').value      = btn.dataset.s1    || '';
    document.getElementById('editS2').value      = btn.dataset.s2    || '';
    document.getElementById('editMotor').value   = btn.dataset.motor || '';
    document.getElementById('editPuan').value    = btn.dataset.puan  || '0';
    document.getElementById('editAracResmi').value = btn.dataset.resim || '';
 
    const renk = btn.dataset.renk || '#e8002d';
    const koyu = btn.dataset.koyu || '#9b0020';
    document.getElementById('editColorPicker').value    = renk;
    document.getElementById('editColorText').value      = renk;
    document.getElementById('editColorPickerDark').value = koyu;
    document.getElementById('editColorTextDark').value  = koyu;
 
    document.getElementById('editModal').classList.add('open');
    document.body.style.overflow = 'hidden';
}
 

function syncColorFromText()     { document.getElementById('colorPicker').value      = document.getElementById('colorText').value; }
function syncColorDarkFromText() { document.getElementById('colorPickerDark').value  = document.getElementById('colorTextDark').value; }
function syncEditColorFromText()     { document.getElementById('editColorPicker').value     = document.getElementById('editColorText').value; }
function syncEditColorDarkFromText() { document.getElementById('editColorPickerDark').value = document.getElementById('editColorTextDark').value; }
 
document.addEventListener('keydown', e => {
    if (e.key === 'Escape') { closeModal(); closeEditModal(); }
});