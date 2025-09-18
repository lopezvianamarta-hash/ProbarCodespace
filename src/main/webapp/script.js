function validarFechas() {
    const f1 = document.getElementById('fecha1').value;
    const f2 = document.getElementById('fecha2').value;
    const resultado = document.getElementById('resultado-fechas');
    if (!f1 || !f2) {
        resultado.textContent = 'Por favor, selecciona ambas fechas.';
        resultado.style.color = 'orange';
        return;
    }
    if (new Date(f2) > new Date(f1)) {
        resultado.textContent = '¡Correcto! La segunda fecha es mayor que la primera.';
        resultado.style.color = 'green';
    } else {
        resultado.textContent = 'Error: la segunda fecha debe ser mayor que la primera.';
        resultado.style.color = 'red';
    }
}
function saludar() {
    document.getElementById('mensaje').textContent = '¡Hola! Has hecho clic en el botón.';
}

// Mostrar fecha y hora actual
window.onload = function() {
    const fechaHora = new Date();
    document.getElementById('fecha-hora').textContent =
        'Fecha y hora actual: ' + fechaHora.toLocaleString();

    // Evento para el select que modifica fecha2
    const select = document.getElementById('selectSaludo');
    if (select) {
        select.addEventListener('change', function() {
            const valor = parseInt(this.value);
            const fecha2 = document.getElementById('fecha2');
            let fechaBase = fecha2.value ? new Date(fecha2.value) : new Date();
            fechaBase.setDate(fechaBase.getDate() + valor);
            // Formatear a yyyy-mm-dd
            const yyyy = fechaBase.getFullYear();
            const mm = String(fechaBase.getMonth() + 1).padStart(2, '0');
            const dd = String(fechaBase.getDate()).padStart(2, '0');
            fecha2.value = `${yyyy}-${mm}-${dd}`;
        });
    }
}
