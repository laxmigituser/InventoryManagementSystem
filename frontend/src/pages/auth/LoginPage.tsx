import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Helmet } from "react-helmet-async";

import {
    Box,
    Paper,
    Typography,
    TextField,
    Button,
    Stack,
    CircularProgress
} from "@mui/material";

import AuthService from "../../services/auth/AuthService";
import { AUTH_TOKEN } from "../../constants/auth";

function LoginPage() {

    const navigate = useNavigate();

    const [username, setUsername] = useState("");

    const [password, setPassword] = useState("");

    const [loading, setLoading] = useState(false);

    const handleLogin = async () => {

        if (!username.trim() || !password.trim()) {
            alert("Username and Password are required.");
            return;
        }

        try {

            setLoading(true);

            const response = await AuthService.login({
                username,
                password
            });

            localStorage.setItem(
                AUTH_TOKEN,
                response.data.token
            );

            navigate("/");

        } catch (error) {

            console.error(error);

            alert("Invalid username or password.");

        } finally {

            setLoading(false);

        }

    };

    return (

        <>

            <Helmet>
                <title>Login | Inventory Management</title>
            </Helmet>

            <Box
                sx={{
                    height: "100vh",
                    display: "flex",
                    justifyContent: "center",
                    alignItems: "center",
                    bgcolor: "#f5f5f5"
                }}
            >

                <Paper
                    elevation={6}
                    sx={{
                        width: 420,
                        p: 4,
                        borderRadius: 2
                    }}
                >

                    <Typography
                        variant="h4"
                        align="center"
                        gutterBottom
                    >
                        Inventory Management
                    </Typography>

                    <Typography
                        variant="body1"
                        align="center"
                        sx={{ mb: 4 }}
                    >
                        Welcome Back
                    </Typography>

                    <Stack spacing={3}>

                        <TextField
                            label="Username"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)}
                            fullWidth
                        />

                        <TextField
                            label="Password"
                            type="password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            fullWidth
                        />

                        <Button
                            variant="contained"
                            fullWidth
                            size="large"
                            disabled={loading}
                            onClick={handleLogin}
                        >
                            {
                                loading
                                    ? <CircularProgress size={24} color="inherit" />
                                    : "Login"
                            }
                        </Button>

                    </Stack>

                </Paper>

            </Box>

        </>

    );

}

export default LoginPage;