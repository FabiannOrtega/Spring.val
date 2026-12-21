/**
 * Gestión de alertas y auto-cerrado
 */
document.addEventListener('DOMContentLoaded', function () {
    //Selecciona todas las alertas de Bootstrap
    const alerts = document.querySelectorAll('.alert');

    alerts.forEach(function(alert) {
        // Esperar 3,5 segundos y luego cerrar la alerta suavemente
        setTimeout(function() {
            const bsAlert = new bootstrap.Alert(alert);
            if (bsAlert) {
                bsAlert.close();
            }
        }, 3500);
    });
});