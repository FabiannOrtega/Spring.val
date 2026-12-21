(function() {
    document.addEventListener('DOMContentLoaded', function () {
        const modalElement = document.getElementById('deleteModal');

        if (modalElement) {
            modalElement.addEventListener('show.bs.modal', function (event) {
                const button = event.relatedTarget;
                const url = button.getAttribute('data-url');
                const confirmBtn = document.getElementById('confirmDeleteBtn');

                if (confirmBtn) {
                    confirmBtn.setAttribute('href', url);
                }
            });
        }
    });
})();