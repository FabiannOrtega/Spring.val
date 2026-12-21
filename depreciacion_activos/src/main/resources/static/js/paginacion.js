console.log("Script de paginación detectado correctamente.");

document.addEventListener('DOMContentLoaded', function() {
    const tables = document.querySelectorAll('table'); // Todas las tablas del documento

    if (tables.length === 0) {
        console.warn("No se encontraron tablas en el documento");
        return;
    }

    tables.forEach((table) => {
        const rowsPerPage = 6;
        const tbody = table.querySelector('tbody') || table; // Si no hay tbody
        const rows = Array.from(tbody.querySelectorAll('tr'));

        if (rows.length <= rowsPerPage) return; // Saltar tablas pequeñas

        // Evitar duplicados
        const oldPager = table.parentElement.querySelector('.paginacion-container');
        if (oldPager) oldPager.remove();

        const container = document.createElement('div');
        container.className = 'paginacion-container d-flex justify-content-between align-items-center mt-3';
        container.innerHTML = `
            <small class="text-muted font-monospace">pág:</small>
            <nav><ul class="pagination pagination-sm mb-0"></ul></nav>
        `;
        table.after(container);
        const pager = container.querySelector('.pagination');

        function showPage(page) {
            const start = (page - 1) * rowsPerPage;
            const end = start + rowsPerPage;

            rows.forEach((row, idx) => {
                row.style.display = (idx >= start && idx < end) ? 'table-row' : 'none';
            });

            // Limpiar y crear botones
            pager.innerHTML = '';
            const totalPages = Math.ceil(rows.length / rowsPerPage);

            for (let i = 1; i <= totalPages; i++) {
                const li = document.createElement('li');
                li.className = `page-item ${i === page ? 'active' : ''}`;
                const a = document.createElement('a');
                a.className = 'page-link shadow-none';
                a.href = '#';
                a.textContent = i;
                a.addEventListener('click', (e) => {
                    e.preventDefault();
                    showPage(i);
                });
                li.appendChild(a);
                pager.appendChild(li);
            }
        }
        showPage(1);
    });
});