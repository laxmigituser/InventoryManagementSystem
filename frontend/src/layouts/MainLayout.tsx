import { Box } from "@mui/material";
import { Outlet } from "react-router-dom";

import Header from "../components/layout/Header";
import Sidebar from "../components/layout/Sidebar";
import Footer from "../components/layout/Footer";

function MainLayout() {
    return (
        <Box>
            <Header />
            {/* Main Content Area */}
            <Box
                sx={{
                    display: "flex",
                    minHeight: "calc(100vh - 64px)"
                }}
            >
                <Sidebar />
                <Box
                    sx={{
                        flex: 1,
                        p: 3,
                        bgcolor: "#fafafa"
                    }}
                >
                    <Outlet />
                </Box>

            </Box>
            <Footer />
        </Box>
    );
}

export default MainLayout;