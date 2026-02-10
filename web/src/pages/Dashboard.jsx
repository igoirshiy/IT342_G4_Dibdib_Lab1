import React, { useContext } from 'react';
import { AuthContext } from '../context/AuthContext';
import { useNavigate } from 'react-router-dom';

const Dashboard = () => {
    const { user, logout } = useContext(AuthContext);
    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
        navigate('/login');
    };

    return (
        <div style={{ padding: '20px' }}>
            <h1>Pawsitive Care Dashboard</h1>
            <div style={{ border: '1px solid #ddd', padding: '20px', borderRadius: '5px', maxWidth: '600px' }}>
                <h2>Welcome to Pawsitive Care, {user?.firstName} {user?.lastName}!</h2>
                <p><strong>Email:</strong> {user?.email}</p>
                <p><strong>User ID:</strong> {user?.id}</p>

                <button
                    onClick={handleLogout}
                    style={{ marginTop: '20px', padding: '10px 20px', backgroundColor: '#dc3545', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer' }}
                >
                    Logout
                </button>
            </div>
        </div>
    );
};

export default Dashboard;
