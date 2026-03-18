const API_BASE = 'http://localhost:8080/api';

document.getElementById('loginForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch(`${API_BASE}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        const data = await response.json();

        if (data.error) {
            document.getElementById('errorMsg').innerText = data.error;
        } else {
            // Store user info
            localStorage.setItem('user', JSON.stringify(data));
            localStorage.setItem('id', data.id);
            localStorage.setItem('username', data.username);
            localStorage.setItem('fullName', data.fullName);
            localStorage.setItem('role', data.role);

            if (data.role === 'ADMIN') {
                window.location.href = 'admin/dashboard.html';
            } else {
                window.location.href = 'client/dashboard.html';
            }
        }
    } catch (error) {
        console.error('Login failed:', error);
        document.getElementById('errorMsg').innerText = 'Server error. Is the backend running?';
    }
});

function checkAuth(role) {
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) {
        window.location.href = '../index.html';
    }
    if (role && user.role !== role) {
        window.location.href = '../index.html';
    }
    return user;
}

function logout() {
    localStorage.removeItem('user');
    window.location.href = '../index.html';
}
