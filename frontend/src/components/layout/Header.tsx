import {
    AppBar,
    Toolbar,
    Typography,
    Box,
    Avatar
} from "@mui/material";

function Header() {

    return (

        <AppBar position="static">

            <Toolbar>

                <Typography
                    variant="h6"
                    sx={{ flexGrow: 1 }}
                >
                    Inventory Management System
                </Typography>

                <Box>

                    <Avatar>

                        A

                    </Avatar>

                </Box>

            </Toolbar>

        </AppBar>

    );

}

export default Header;