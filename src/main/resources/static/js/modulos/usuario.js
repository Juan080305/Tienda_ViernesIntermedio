// Carga los datos del usuario en el modal Agregar o Editar (misma idea que categoria.js)
document.addEventListener('DOMContentLoaded', function () {
    const modal = document.getElementById('usuarioModal');
    if (!modal) {
        return;
    }
    const form = document.getElementById('usuarioForm');
    const header = document.getElementById('usuarioModalHeader');
    const titulo = document.getElementById('usuarioModalTitulo');
    const campos = {
        id: document.getElementById('usuarioId'),
        username: document.getElementById('usuarioUsername'),
        password: document.getElementById('usuarioPassword'),
        nombre: document.getElementById('usuarioNombre'),
        apellidos: document.getElementById('usuarioApellidos'),
        correo: document.getElementById('usuarioCorreo'),
        telefono: document.getElementById('usuarioTelefono'),
        activo: document.getElementById('usuarioActivo'),
        rutaImagen: document.getElementById('usuarioRutaImagen'),
        imagenFile: document.getElementById('usuarioImagenFile')
    };
    const preview = document.getElementById('usuarioPreview');

    function limpiarPreview() {
        preview.removeAttribute('src');
        preview.classList.add('d-none');
    }

    campos.imagenFile.addEventListener('change', function () {
        mostrarImagen(this, 'usuarioPreview');
    });

    modal.addEventListener('show.bs.modal', function (event) {
        const button = event.relatedTarget;
        if (!button) {
            return;
        }
        const modo = button.getAttribute('data-modo');
        form.reset();
        campos.id.value = '';
        campos.rutaImagen.value = '';
        limpiarPreview();
        titulo.textContent = button.getAttribute('data-titulo') || '';
        header.classList.remove('bg-info', 'bg-warning', 'text-white');
        if (modo === 'editar') {
            campos.id.value = button.getAttribute('data-id') || '';
            campos.username.value = button.getAttribute('data-username') || '';
            campos.nombre.value = button.getAttribute('data-nombre') || '';
            campos.apellidos.value = button.getAttribute('data-apellidos') || '';
            campos.correo.value = button.getAttribute('data-correo') || '';
            campos.telefono.value = button.getAttribute('data-telefono') || '';
            campos.activo.checked = button.getAttribute('data-activo') === 'true';
            campos.rutaImagen.value = button.getAttribute('data-imagen') || '';
            campos.password.required = false; // en blanco = conserva la contraseña
            if (campos.rutaImagen.value) {
                preview.src = campos.rutaImagen.value;
                preview.classList.remove('d-none');
            }
            header.classList.add('bg-warning');
        } else {
            campos.activo.checked = true;
            campos.password.required = true; // un usuario nuevo necesita contraseña
            header.classList.add('bg-info', 'text-white');
        }
    });
});
