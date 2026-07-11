import { Box, Typography } from "@mui/material";

function Footer() {

    return (

        <Box
            sx={{
                py: 2,
                textAlign: "center",
                bgcolor: "#f5f5f5"
            }}
        >

            <Typography variant="body2">

                © 2026 Inventory Management System

            </Typography>

        </Box>

    );

}

export default Footer;