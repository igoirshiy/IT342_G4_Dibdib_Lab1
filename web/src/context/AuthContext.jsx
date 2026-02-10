import React, { createContext, useState, useEffect } from 'react';
import api from '../services/api';

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const checkAuth = async () => {
            const token = localStorage.getItem('token');
            if (token) {
                try {
                    const response = await api.get('/user/me');
                    setUser(response.data);
                } catch (error) {
                    console.error("Auth check failed", error);
                    localStorage.removeItem('token');
                }
            }
            setLoading(false);
        };
        checkAuth();
    }, []);

    const login = async (email, password) => {
        const response = await api.post('/auth/login', { email, password });
        const { token } = response.data; // JwtResponse contains token
        localStorage.setItem('token', token);
        // Login response also contains user info (id, email, firstName, lastName)
        // We can just use that instead of fetching /me immediately
        // But to be consistent with checkAuth, we can use the response data directly
        // The JwtResponse fields match what we need roughly, but /me returns a Map.
        // Let's rely on /me or just use the response data.
        // JwtResponse: token, id, email, firstName, lastName.
        // /me response: id, email, firstName, lastName, fullName.
        // Let's Set user from response data for now.
        setUser({
            id: response.data.id,
            email: response.data.email,
            firstName: response.data.firstName,
            lastName: response.data.lastName
        });
        return true;
    };

    const register = async (userData) => {
        await api.post('/auth/register', userData);
        return true;
    };

    const logout = () => {
        localStorage.removeItem('token');
        setUser(null);
    };

    return (
        <AuthContext.Provider value={{ user, login, register, logout, loading }}>
            {children}
        </AuthContext.Provider>
    );
};
