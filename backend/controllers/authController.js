const login = (req, res) => {
    const { username, password } = req.body;

    if (!username || !password) {
        return res.status(400).json({
            success: false,
            message: 'Username dan password harus diisi'
        });
    }

    const ADMIN_USERNAME = 'admin';
    const ADMIN_PASSWORD = 'admin123';

    if (username === ADMIN_USERNAME && password === ADMIN_PASSWORD) {
        return res.json({
            success: true,
            message: 'Login berhasil',
            data: {
                username: 'admin',
                role: 'administrator'
            }
        });
    } else {
        return res.status(401).json({
            success: false,
            message: 'Username atau password salah'
        });
    }
};

module.exports = { login };
