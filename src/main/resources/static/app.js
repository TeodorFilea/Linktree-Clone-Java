const username = "Teodor";

async function loadData() {
    try {
        const response = await fetch(`/api/user/${username}`);
        const user = await response.json();

        document.getElementById('name').innerText = user.displayName;
        document.getElementById('bio').innerText = user.bio;
        const theme = user.theme.includes("dark") ? "dark" : "light";
        if(theme === 'dark') document.body.classList.add('dark-theme');
        else document.body.classList.remove('dark-theme');

        const container = document.getElementById('links-container');
        container.innerHTML = "";

        user.links.forEach(link => {
            const btn = document.createElement('button');
            btn.className = "link-btn";
            btn.innerHTML = `<strong>${link.title}</strong><br><small>${link.clicks} click-uri</small>`;
            btn.onclick = async () => {
                await fetch(`/api/click/${link.id}`, { method: 'POST' });
                window.open(link.url, '_blank');
                loadData();
            };
            container.appendChild(btn);
        });
    } catch (e) { console.error("Eroare la incarcare"); }
}

async function toggleTheme() {
    const isDark = document.body.classList.contains('dark-theme');
    const newTheme = isDark ? 'light' : 'dark';

    await fetch(`/api/user/${username}/theme`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ theme: newTheme })
    });
    loadData();
}

loadData();