(function() {
    document.addEventListener('DOMContentLoaded', function () {
        const logoutModalElement = document.getElementById('logoutModal');

        if (logoutModalElement) {
            logoutModalElement.addEventListener('show.bs.modal', function (event) {
                const button = event.relatedTarget;
                console.log('Preparando cierre de sesión...');
            });
        }
    });
})();