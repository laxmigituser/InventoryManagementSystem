import { Box } from "@mui/material";

import Header from "../components/layout/Header";
import Sidebar from "../components/layout/Sidebar";
import Footer from "../components/layout/Footer";

import { Outlet } from "react-router-dom";

function MainLayout() {

    return (

        <Box>

            <Header />

            <Box sx={{ display: "flex" }}>

                <Sidebar />

                <Box sx={{ flex: 1, p: 3 }}>
                    <Outlet />
                </Box>

            </Box>

            <Footer />

        </Box>

    );
}

export default MainLayout;